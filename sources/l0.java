// default package

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UsersSelectActivity;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements hb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ l0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(int i, View view) {
        Paint.FontMetricsInt fontMetricsInt;
        String str;
        g57 g57Var = (g57) this.b;
        d57 d57Var = (d57) this.c;
        if (i == 0) {
            g57Var.getClass();
            return;
        }
        w47 adapter = g57Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = g57Var.getAdapter().J(i2);
            int i3 = g57Var.getAdapter().Y;
            int i4 = g57Var.getAdapter().Z;
            if (g57Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = g57Var.getAdapter().m0;
                if (chat == null && g57Var.getAdapter().H0 != null) {
                    chat = g57Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(g57Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ae2.K(chat, false);
                } else {
                    str = "";
                }
                d57Var.z0(i3, i4, m00.k(sb, str, " "), false);
                return;
            }
            if (g57Var.getAdapter().G != null && i2 == 0) {
                d57Var.z0(i3, i4, m00.k(new StringBuilder(), g57Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof u7b) {
                    ((u7b) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                d57Var.l0(tL_document, a87.U(tL_document), g57Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = ae2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    d57Var.z0(i3, i4, sw6.o("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (ogc.p(user) != null) {
                    d57Var.z0(i3, i4, "@" + ogc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(of4.p(ogc.k(user, false), " "));
                    spannableString.setSpan(new mdc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    d57Var.z0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                d57Var.z0(i3, i4, J + " ", false);
            } else if (J instanceof kv6) {
                String str2 = ((kv6) J).a;
                d57Var.E0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        d57Var.z0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = d57Var.X();
                        } catch (Exception e) {
                            ae4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = vl.e(bgc.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(a87.U(e2));
                        spannableString2.setSpan(e2 != null ? new gm(e2, fontMetricsInt) : new gm(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        d57Var.z0(i3, i4, spannableString2, false);
                        g57Var.o(false);
                    }
                }
                d57Var.z0(i3, i4, str2, true);
                g57Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    d57Var.z(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(g57Var.getAdapter().S);
                g57Var.R = arrayList;
                PhotoViewer.r0().T1(null, g57Var.h, g57Var.a);
                PhotoViewer.r0().o1(arrayList, g57Var.getAdapter().M(i2), 3, false, g57Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        ln8 ln8Var = (ln8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = ln8Var.q1;
        hn8 hn8Var = ln8Var.i1;
        if (gl.D1(context)) {
            ArrayList arrayList = ln8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof vpb) {
                    int S = hn8Var.S(i) - 1;
                    int Q = hn8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    kn8 kn8Var = (kn8) ln8Var.s1.get(S);
                    if (Q != kn8Var.b() || hashSet.contains(kn8Var)) {
                        return;
                    }
                    if (kn8Var.e && kn8Var.f < kn8Var.b.size()) {
                        int min = Math.min(kn8Var.f + 50, kn8Var.b.size());
                        kn8Var.f = min;
                        if (min == kn8Var.b.size()) {
                            kn8Var.e = false;
                        }
                        ln8Var.y0(null);
                        hn8Var.X(true);
                        return;
                    }
                    hashSet.add(kn8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = ln8Var.p1;
                    tL_messages_getPollVotes.id = ln8Var.n1.e1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = kn8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = kn8Var.c;
                    ConnectionsManager.getInstance(ln8Var.a).sendRequest(tL_messages_getPollVotes, new bp7(ln8Var, kn8Var, (byte) 8));
                    return;
                }
                if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h == null && pollVotesAlert$UserCell.n == null) {
                        return;
                    }
                    Bundle bundle = new Bundle();
                    TLRPC.User user = pollVotesAlert$UserCell.h;
                    if (user != null) {
                        bundle.putLong("user_id", user.id);
                    } else {
                        bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                    }
                    ln8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof ov1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i4 = ((ov1) S2).i();
                                ln8Var.h1.getChildAt(0);
                                if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.x3(i2);
                            } else {
                                TLRPC.Chat chat = ((ov1) S2).e;
                                if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.x3(i2);
                            }
                        }
                        S2.presentFragment(profileActivity);
                    }
                }
            }
        }
    }

    private final void d(int i, View view) {
        TLRPC.Message message;
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        u8a u8aVar = (u8a) this.b;
        nhb nhbVar = (nhb) this.c;
        e eVar = nhbVar.f;
        q8a q8aVar = u8aVar.x;
        d8a d8aVar = u8aVar.r;
        if (i < 0 || i >= q8aVar.c.size()) {
            return;
        }
        n8a n8aVar = (n8a) q8aVar.c.get(i);
        TL_stories.StoryView storyView = n8aVar.b;
        TL_stories.StoryReaction storyReaction = n8aVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            nhbVar.L(ProfileActivity.P2(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(u8aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) n8aVar.b).story, lbb.a(d8aVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            nhbVar.L(ProfileActivity.P2(bh3.n(storyReaction.peer_id)));
            return;
        }
        if (!(storyReaction instanceof TL_stories.TL_storyReactionPublicRepost)) {
            if (storyReaction instanceof TL_stories.TL_storyReactionPublicForward) {
                message = storyReaction.message;
            } else if (!(storyView instanceof TL_stories.TL_storyViewPublicForward)) {
                return;
            } else {
                message = storyView.message;
            }
            Bundle bundle = new Bundle();
            long n = bh3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            nhbVar.L(new ov1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        t8a t8aVar = u8aVar.F;
        int i2 = 0;
        int i3 = -1;
        if (t8aVar != null) {
            int size = t8aVar.i.size();
            while (i2 < u8aVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) u8aVar.F.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = bh3.n(tL_storyReactionPublicRepost.peer_id);
                    if (storyReaction2 == storyReaction) {
                        i3 = arrayList.size();
                    }
                    arrayList.add(storyItem);
                }
                i2++;
            }
            i2 = size;
        }
        if (i3 < 0 || arrayList.size() <= 1) {
            u8aVar.H = null;
            eVar.createOverlayStoryViewer().J(u8aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, lbb.a(d8aVar));
            return;
        }
        u8aVar.H = new yab(u8aVar.w, arrayList);
        u8aVar.I = i2;
        t8a t8aVar2 = u8aVar.F;
        nhb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = u8aVar.getContext();
        yab yabVar = u8aVar.H;
        lbb a = lbb.a(d8aVar);
        a.e = new fg9(t8aVar2, (byte) 27);
        createOverlayStoryViewer.G(context, i3, yabVar, a);
    }

    private final void e(int i, View view) {
        q5c q5cVar = (q5c) this.b;
        ps1 ps1Var = (ps1) this.c;
        EditText editText = q5cVar.w;
        long a = ((m5c) q5cVar.s.c.get(i)).a();
        ov1 ov1Var = ps1Var.a;
        if (ov1Var.b8()) {
            ov1Var.xa(a);
        } else {
            o6c o6cVar = ov1Var.g2;
            if (o6cVar != null) {
                o6cVar.k(a, false);
            }
        }
        boolean h = q5cVar.h();
        q5cVar.V = 0L;
        q5cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            q5cVar.l(false);
            q5cVar.n();
        }
        editText.clearFocus();
        q5cVar.d();
    }

    private final void f(int i, View view) {
        e9c e9cVar = (e9c) this.b;
        ysb ysbVar = (ysb) this.c;
        fdc G = e9cVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = e9cVar.T1;
                if (charSequence == null || e9cVar.S1) {
                    return;
                }
                gl.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (bgc.h(e9cVar.a).p()) {
                    fg7.s1(e9cVar.a).j4.K(0L, !r4.A(0L));
                    e9cVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new np8(13, ysbVar, e9cVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07ee  */
    @Override // hb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        u07 u07Var;
        fdc G;
        int i2;
        Object O;
        mw2 mw2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        pf2 pf2Var;
        ubb ubbVar;
        byte b = 15;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                ysb ysbVar = (ysb) this.c;
                fdc G2 = s0Var.e2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ysbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = ve6.M0(2131754995, null);
                    alertDialog$Builder.a.U = ve6.M0(2131754994, null);
                    alertDialog$Builder.g(ve6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ve6.M0(2131751555, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                lo0 lo0Var = (lo0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = lo0Var.U1;
                if (view instanceof qlb) {
                    qlb qlbVar = (qlb) view;
                    int type = qlbVar.getType();
                    boolean z = qlbVar.e.h;
                    boolean z2 = !z;
                    qlbVar.setChecked(z2);
                    int i5 = qlb.M;
                    if (type == 0) {
                        lo0Var.o2 = z2;
                        lo0Var.a1(false, false);
                    } else if (type == 1) {
                        qlbVar.setDivider(z2);
                        lo0Var.n2 = z2;
                        lo0Var.a1(false, false);
                        vm0 vm0Var = lo0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < vm0Var.e.size()) {
                                um0 um0Var = (um0) vm0Var.e.get(i6);
                                if (um0Var.a == 15) {
                                    byte b2 = um0Var.l;
                                    int i7 = qlb.M;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            vm0Var.s(i8);
                                        } else {
                                            vm0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        lo0Var.X1.G();
                        boolean z3 = lo0Var.n2;
                        co0 co0Var = lo0Var.p2;
                        if (z3) {
                            gl.r(co0Var);
                        } else {
                            gl.e3(co0Var, 250L);
                        }
                    }
                }
                if (view instanceof sf0) {
                    if (view instanceof ao0) {
                        int selectedType = ((ao0) view).getSelectedType();
                        int i9 = ao0.w;
                        if (selectedType == 2) {
                            if (lo0Var.Y1 == selectedType) {
                                u07 u07Var2 = lo0Var.i2;
                                if (u07Var2 != null) {
                                    ((o7a) u07Var2.b).X0(1, arrayList);
                                    ((on0) u07Var2.c).h1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                u07 u07Var3 = lo0Var.i2;
                                if (u07Var3 != null) {
                                    ((o7a) u07Var3.b).X0(1, arrayList);
                                    ((on0) u07Var3.c).h1.E(1);
                                }
                            } else {
                                lo0Var.Z1 = selectedType;
                                lo0Var.a1(true, true);
                                lo0Var.Z0(true);
                                lo0Var.R0();
                            }
                        }
                        lo0Var.Y1 = selectedType;
                        lo0Var.a1(true, true);
                        lo0Var.Z0(true);
                        lo0Var.R0();
                    } else {
                        sf0 sf0Var = (sf0) view;
                        tb9 tb9Var = lo0Var.j1;
                        if (sf0Var.b()) {
                            for (int i10 = 0; i10 < tb9Var.getChildCount(); i10++) {
                                View childAt = tb9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(sf0Var)) {
                                    ((sf0) childAt).c(childAt == sf0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof s28) {
                    int selectedType2 = ((s28) view).getSelectedType();
                    if (lo0Var.a2 == selectedType2 && (u07Var = lo0Var.i2) != null) {
                        ((o7a) u07Var.b).X0(3, lo0Var.V1);
                        ((on0) u07Var.c).h1.E(1);
                    }
                    lo0Var.a2 = selectedType2;
                    lo0Var.a1(false, false);
                    break;
                } else if (view instanceof lt3) {
                    lo0Var.c2 = ((TLRPC.TL_premiumGiftCodeOption) ((lt3) view).getGifCode()).months;
                    lo0Var.a1(false, false);
                    lo0Var.X1.G();
                    break;
                } else if (view instanceof ka3) {
                    Context context = eVar.getContext();
                    long j = lo0Var.d2;
                    do0 do0Var = new do0(lo0Var);
                    ysb ysbVar2 = lo0Var.H0;
                    fj fjVar = new fj(ysbVar2);
                    int i11 = fjVar.b;
                    red redVar = new red(context, ysbVar2);
                    ((yx0) redVar.a).u0 = false;
                    ou7 ou7Var = new ou7(context, ysbVar2);
                    int i12 = fjVar.a;
                    ou7Var.setTextColor(i12);
                    ou7Var.setTextOffset(gl.M(10.0f));
                    ou7Var.setItemCount(5);
                    hn0 hn0Var = new hn0(context, ysbVar2);
                    hn0Var.setWrapSelectorWheel(true);
                    hn0Var.setAllItemsCount(24);
                    hn0Var.setItemCount(5);
                    hn0Var.setTextColor(i12);
                    hn0Var.setTextOffset(-gl.M(10.0f));
                    hn0Var.setTag("HOUR");
                    in0 in0Var = new in0(context, ysbVar2);
                    in0Var.setWrapSelectorWheel(true);
                    in0Var.setAllItemsCount(60);
                    in0Var.setItemCount(5);
                    in0Var.setTextColor(i12);
                    in0Var.setTextOffset(-gl.M(34.0f));
                    ji jiVar = new ji(context, fjVar, ou7Var, hn0Var, in0Var);
                    jiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    jiVar.addView(frameLayout, uxe.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(ve6.M0(2131753272, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    et2.s(textView, 1, 20.0f);
                    frameLayout.addView(textView, uxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    jiVar.addView(linearLayout, uxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    wb wbVar = new wb(context, (byte) 12);
                    long f = fg7.s1(bgc.t0).l4.H0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(ou7Var, uxe.l(0.5f, 0, nr7.s4));
                    ou7Var.setMinValue(0);
                    ou7Var.setMaxValue(i14 - 1);
                    ou7Var.setWrapSelectorWheel(false);
                    ou7Var.setTag("DAY");
                    ou7Var.setFormatter(new an0(currentTimeMillis, calendar, i13, (byte) 0));
                    bn0 bn0Var = new bn0(jiVar, hn0Var, in0Var, i15, i16, ou7Var);
                    ou7Var.setOnValueChangedListener(bn0Var);
                    hn0Var.setMinValue(0);
                    hn0Var.setMaxValue(23);
                    linearLayout.addView(hn0Var, uxe.l(0.2f, 0, nr7.s4));
                    hn0Var.setFormatter(new i00((byte) 29));
                    hn0Var.setOnValueChangedListener(bn0Var);
                    in0Var.setMinValue(0);
                    in0Var.setMaxValue(11);
                    in0Var.setValue(0);
                    in0Var.setFormatter(new cn0((byte) 0));
                    linearLayout.addView(in0Var, uxe.l(0.3f, 0, nr7.s4));
                    in0Var.setOnValueChangedListener(bn0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        in0Var.setValue(calendar.get(12) / 5);
                        hn0Var.setValue(calendar.get(11));
                        ou7Var.setValue(timeInMillis);
                        ou7Var.getValue();
                        bn0Var.e(ou7Var, ou7Var.getValue());
                        hn0Var.getValue();
                        bn0Var.e(hn0Var, hn0Var.getValue());
                    }
                    wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    wbVar.setGravity(17);
                    wbVar.setTextColor(fjVar.g);
                    wbVar.setTextSize(1, 14.0f);
                    wbVar.setTypeface(gl.o());
                    wbVar.setBackground(usb.e(fjVar.h, 8.0f));
                    wbVar.setText(ve6.M0(2131753528, "BoostingConfirm"));
                    jiVar.addView(wbVar, uxe.t(-1, 48, 83, 16, 15, 16, 16));
                    wbVar.setOnClickListener(new wf(calendar, ou7Var, hn0Var, in0Var, do0Var, redVar));
                    yx0 yx0Var = (yx0) redVar.a;
                    yx0Var.N = jiVar;
                    yx0Var.show();
                    yx0Var.o0(i11);
                    yx0Var.H(i11);
                    gl.m3(yx0Var, yn2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof na) {
                    u07 u07Var4 = lo0Var.i2;
                    if (u07Var4 != null) {
                        ((o7a) u07Var4.b).X0(2, lo0Var.T1);
                        ((on0) u07Var4.c).h1.E(1);
                        break;
                    }
                } else if (view instanceof a0b) {
                    TL_stars.TL_starsGiveawayOption option = ((a0b) view).getOption();
                    if (option != null) {
                        lo0Var.g2 = option.stars;
                        lo0Var.a1(true, true);
                        lo0Var.Z0(true);
                        lo0Var.R0();
                        break;
                    }
                } else if (view instanceof v3b) {
                    lo0Var.b2 = true;
                    lo0Var.a1(true, true);
                    break;
                }
                break;
            case 2:
                ((wo0) this.b).D0((Context) this.c, view, i);
                break;
            case 3:
                ur0 ur0Var = (ur0) this.b;
                wf2 wf2Var = (wf2) this.c;
                oec oecVar = ur0Var.Q1;
                if (oecVar != null && (G = oecVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof w9c) {
                        wf2Var.a(((w9c) obj).a);
                        ur0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((bh1) this.b).D0((Context) this.c, i);
                break;
            case 5:
                ((ki1) this.b).V0((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                xh1 xh1Var = (xh1) this.b;
                bi1 bi1Var = (bi1) this.c;
                ki1 ki1Var = xh1Var.c;
                int i17 = bi1Var.d;
                stb stbVar = bi1Var.b;
                wf7 wf7Var = fg7.s1(i17).F3;
                if (wf7Var != null) {
                    ArrayList arrayList2 = wf7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((vf7) arrayList2.get(i)).c;
                        ki1Var.f = i2;
                        ki1Var.d1(true);
                        ki1Var.g1(true);
                        ki1Var.h1();
                        if (view.getLeft() >= gl.M(24.0f) + stbVar.getPaddingLeft()) {
                            stbVar.A0(-((gl.M(48.0f) + stbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (stbVar.getMeasuredWidth() - stbVar.getPaddingRight()) - gl.M(24.0f)) {
                            stbVar.A0(mm9.f(48.0f, stbVar.getMeasuredWidth() - stbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                ki1Var.f = i2;
                ki1Var.d1(true);
                ki1Var.g1(true);
                ki1Var.h1();
                if (view.getLeft() >= gl.M(24.0f) + stbVar.getPaddingLeft()) {
                }
                break;
            case 7:
                ov1 ov1Var = (ov1) this.b;
                TLObject tLObject = (TLObject) ((k97) this.c).c.get(i);
                if (tLObject != null) {
                    ov1Var.L5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    ov1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                j22 j22Var = (j22) this.b;
                ysb ysbVar3 = (ysb) this.c;
                e12 e12Var = j22Var.C2;
                x12[] x12VarArr = j22Var.F1;
                e eVar2 = j22Var.k1;
                e Q = eVar2 == null ? LaunchActivity.Q() : eVar2;
                if (Q != null && Q.getParentActivity() != null) {
                    if (view instanceof z12) {
                        Activity parentActivity = Q.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (j22Var.P2 || j22Var.Q2 || !j22Var.L()) {
                                if (!j22Var.P2 && !j22Var.Q2) {
                                    x82 x82Var = new x82(1, j22Var, ysbVar3, j22Var.getContext());
                                    j22Var.U0 = x82Var;
                                    j22Var.d1(x82Var);
                                }
                                j22Var.d1(j22Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (j22Var.C1 == null && (eVar2 instanceof ov1)) {
                                TLRPC.User i18 = ((ov1) eVar2).i();
                                if (j22.z0(i18)) {
                                    c52 c52Var = new c52(j22Var, j22Var.getContext(), j22Var.N2, i18, ysbVar3);
                                    j22Var.C1 = c52Var;
                                    x12VarArr[11] = c52Var;
                                }
                            }
                            x12 x12Var = j22Var.C1;
                            if (x12Var != null) {
                                j22Var.d1(x12Var);
                            }
                        } else if (intValue == 3) {
                            if (j22Var.R2 || !j22Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    gl.X(j22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                j22Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (j22Var.O2 || !j22Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    gl.X(j22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                j22Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (j22Var.U2 || !j22Var.L()) {
                                if (j22Var.U2 && j22Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    gl.X(j22Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    j22Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((j22Var.U2 || !j22Var.L()) && gl.I1(eVar2)) {
                                if (j22Var.U2) {
                                    if (j22Var.u1 == null) {
                                        p52 p52Var = new p52(j22Var, j22Var.getContext(), ysbVar3, (j22Var.I0 || j22Var.V2) ? false : true);
                                        j22Var.u1 = p52Var;
                                        x12VarArr[5] = p52Var;
                                        n52 n52Var = j22Var.v4;
                                        if (n52Var != null) {
                                            p52Var.setDelegate(n52Var);
                                        } else {
                                            p52Var.setDelegate(new l02(j22Var, b));
                                        }
                                    }
                                    j22Var.d1(j22Var.u1);
                                } else {
                                    x82 x82Var2 = new x82(6, j22Var, ysbVar3, j22Var.getContext());
                                    j22Var.U0 = x82Var2;
                                    j22Var.d1(x82Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (j22Var.S2 || !j22Var.L()) {
                                if (j22Var.S2) {
                                    j22Var.f1(true, null);
                                } else {
                                    x82 x82Var3 = new x82(9, j22Var, ysbVar3, j22Var.getContext());
                                    j22Var.U0 = x82Var3;
                                    j22Var.d1(x82Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (j22Var.y1 == null) {
                                g82 g82Var = new g82(j22Var, j22Var.a, j22Var.getContext());
                                j22Var.y1 = g82Var;
                                x12VarArr[7] = g82Var;
                                g82Var.setupBlurredSearchField(j22Var.K4);
                            }
                            j22Var.d1(j22Var.y1);
                        } else {
                            byte b3 = 16;
                            if (intValue == 12) {
                                if (j22Var.T2 || !j22Var.L()) {
                                    if (j22Var.T2) {
                                        if (j22Var.t1 == null) {
                                            b82 b82Var = new b82(j22Var, j22Var.getContext(), true, ysbVar3, null);
                                            j22Var.t1 = b82Var;
                                            x12VarArr[12] = b82Var;
                                            b82Var.setDelegate(new l02(j22Var, b3));
                                        }
                                        j22Var.d1(j22Var.t1);
                                    } else {
                                        x82 x82Var4 = new x82(9, j22Var, ysbVar3, j22Var.getContext());
                                        j22Var.U0 = x82Var4;
                                        j22Var.d1(x82Var4);
                                    }
                                }
                            } else if (intValue == 13) {
                                if (j22Var.A1 == null) {
                                    q42 q42Var = new q42(j22Var, j22Var.getContext(), ysbVar3, true);
                                    j22Var.A1 = q42Var;
                                    x12VarArr[8] = q42Var;
                                    q42Var.setDelegate(j22Var.e3);
                                }
                                j22Var.d1(j22Var.A1);
                            } else if (intValue == 14) {
                                if (j22Var.z1 == null) {
                                    q42 q42Var2 = new q42(j22Var, j22Var.getContext(), ysbVar3, false);
                                    j22Var.z1 = q42Var2;
                                    x12VarArr[9] = q42Var2;
                                    q42Var2.setDelegate(j22Var.e3);
                                }
                                j22Var.d1(j22Var.z1);
                            } else if (intValue == 16) {
                                w82 w82Var = j22Var.B1;
                                if (w82Var == null) {
                                    w82Var = new w82(j22Var.N2, j22Var, ysbVar3, j22Var.getContext());
                                    j22Var.B1 = w82Var;
                                    x12VarArr[10] = w82Var;
                                }
                                j22Var.d1(w82Var);
                            } else if (view.getTag() instanceof Integer) {
                                j22Var.d3.z0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, j22Var.w0(), false, 0L);
                            }
                        }
                    } else if (view instanceof y12) {
                        y12 y12Var = (y12) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = y12Var.c;
                        if (tL_attachMenuBot == null) {
                            j22Var.d3.q0(y12Var.b);
                            j22Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            w2d.a(j22Var.getContext(), new gy1((Object) j22Var, (Object) y12Var, (byte) (c == true ? 1 : 0)), null);
                        } else {
                            j22Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = gl.M(70.0f);
                    int i19 = left - M;
                    if (i19 < 0) {
                        e12Var.A0(i19, 0, null);
                        break;
                    } else {
                        int i20 = right + M;
                        if (i20 > e12Var.getMeasuredWidth()) {
                            e12Var.A0(i20 - e12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                w32 w32Var = (w32) this.b;
                ysb ysbVar4 = (ysb) this.c;
                q32 q32Var = w32Var.Q;
                bc9 adapter = w32Var.L.getAdapter();
                s32 s32Var = w32Var.R;
                if (adapter == s32Var) {
                    O = s32Var.E(i);
                } else {
                    int S = q32Var.S(i);
                    int Q2 = q32Var.Q(i);
                    if (Q2 >= 0 && S >= 0) {
                        O = q32Var.O(S, Q2);
                    }
                }
                if (O != null) {
                    if (w32Var.N.isEmpty()) {
                        if (O instanceof mw2) {
                            mw2 mw2Var2 = (mw2) O;
                            TLRPC.User user = mw2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = mw2Var2.i;
                                str4 = mw2Var2.j;
                            }
                            mw2Var = mw2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            mw2 mw2Var3 = new mw2();
                            String str7 = user2.first_name;
                            mw2Var3.i = str7;
                            String str8 = user2.last_name;
                            mw2Var3.j = str8;
                            mw2Var3.e.add(user2.phone);
                            mw2Var3.m = user2;
                            mw2Var = mw2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        ac8 ac8Var = new ac8(w32Var.d.k1, mw2Var, null, null, null, null, str, str2, ysbVar4);
                        ac8Var.A1 = new i32(w32Var);
                        ac8Var.show();
                        break;
                    } else {
                        w32Var.d0((v32) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((te2) this.b).i0((Context) this.c, view, i);
                break;
            case 11:
                ge3 ge3Var = (ge3) this.b;
                e eVar3 = (e) this.c;
                qf2 qf2Var = (qf2) ge3Var.c.d.get(i);
                btb i21 = qf2Var.a.i(ge3Var.r);
                fub fubVar = qf2Var.a.c;
                if (fubVar == null) {
                    str5 = null;
                } else {
                    str5 = fubVar.b;
                    if (str5 == null) {
                        str5 = fubVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    fub fubVar2 = qf2Var.a.c;
                    if (fubVar2 != null && (str6 = fubVar2.b) == null) {
                        str6 = fubVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i21 == null) {
                            TLRPC.TL_theme tL_theme = ((m04) qf2Var.a.f.get(ge3Var.r)).b;
                            btb O0 = ctb.O0(ctb.q0(tL_theme.settings.get(((m04) qf2Var.a.f.get(ge3Var.r)).d)));
                            if (O0 != null) {
                                atb atbVar = (atb) O0.d0.get(tL_theme.id);
                                if (atbVar == null) {
                                    atbVar = O0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = atbVar.a;
                                O0.u(i3);
                            }
                            i21 = O0;
                        }
                        ctb.I1(i21, false, i3, view);
                        ge3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = ge3Var.c.d.size();
                            pf2Var = ge3Var.c;
                            if (i4 < size) {
                                pf2Var.E(ge3Var.h);
                                for (int i22 = 0; i22 < ge3Var.a.getChildCount(); i22++) {
                                    cwb cwbVar = (cwb) ge3Var.a.getChildAt(i22);
                                    if (cwbVar != view && (ubbVar = cwbVar.K) != null) {
                                        gl.r(ubbVar);
                                        cwbVar.K.run();
                                    }
                                }
                                ((cwb) view).e();
                                if (i21 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((ge3Var.n == 1 || i21.o()) ? "lastDarkTheme" : "lastDayTheme", i21.k());
                                    edit.commit();
                                }
                                ctb.K1(eVar3);
                                break;
                            } else {
                                ((qf2) pf2Var.d.get(i4)).d = i4 == ge3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((m04) qf2Var.a.f.get(ge3Var.r)).e;
                if (i21 == null) {
                }
                ctb.I1(i21, false, i3, view);
                ge3Var.h = i;
                i4 = 0;
                while (true) {
                    size = ge3Var.c.d.size();
                    pf2Var = ge3Var.c;
                    if (i4 < size) {
                    }
                    ((qf2) pf2Var.d.get(i4)).d = i4 == ge3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((cw3) this.b).c0((Context) this.c, i);
                break;
            case 13:
                ((sf5) this.b).o0((Context) this.c, view, i);
                break;
            case 14:
                ez5 ez5Var = (ez5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                az5 az5Var = ez5Var.l1;
                ArrayList arrayList3 = ez5Var.o1;
                if (!ez5Var.w1 && arrayList3.get(i) != ez5Var.s1) {
                    ez5Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof bg5;
                    if (z4) {
                        ((bg5) view).c(true, true);
                    } else if (view instanceof lja) {
                        ((lja) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = az5Var.getChildCount();
                    for (int i23 = 0; i23 < childCount; i23++) {
                        View childAt2 = az5Var.getChildAt(i23);
                        if (childAt2 != view) {
                            if (z4) {
                                ((bg5) childAt2).c(false, true);
                            } else if (view instanceof lja) {
                                ((lja) childAt2).b(false, true);
                            }
                        }
                    }
                    if (ez5Var.r1 != 0) {
                        ez5Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                jn6 jn6Var = (jn6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = jn6Var.l0;
                if (i == jn6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(jn6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        fg7.s1(bgc.t0).i4(user3, false, false);
                        jn6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == jn6Var.y) {
                    z86 z86Var = new z86(0, jn6Var.n);
                    z86Var.T = jn6Var.t0;
                    jn6Var.presentFragment(z86Var);
                    break;
                } else {
                    int i24 = jn6Var.E;
                    if (i < i24 || i >= jn6Var.F) {
                        int i25 = jn6Var.I;
                        if (i < i25 || i >= jn6Var.J) {
                            if (i == jn6Var.O) {
                                if (!jn6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(jn6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = ve6.M0(2131751532, null);
                                    alertDialog$Builder2.a.U = ve6.M0(2131751533, null);
                                    alertDialog$Builder2.j(ve6.M0(2131751555, null), new xm6(jn6Var));
                                    alertDialog$Builder2.g(ve6.M0(2131752562, null), null);
                                    jn6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i26 = jn6Var.V;
                                if (i >= i26 && i < jn6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) jn6Var.n0.get(i - i26);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        jn6Var.getMessagesController().i4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    jn6 jn6Var2 = new jn6(jn6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    jn6Var2.l0(jn6Var.d, null);
                                    jn6Var.presentFragment(jn6Var2);
                                    break;
                                }
                            }
                        } else {
                            dw5 dw5Var = new dw5(context2, (TLRPC.TL_chatInviteExported) jn6Var.k0.get(i - i25), jn6Var.d, hashMap, jn6Var, jn6Var.n, false, jn6Var.h);
                            jn6Var.m0 = dw5Var;
                            dw5Var.show();
                            break;
                        }
                    } else {
                        dw5 dw5Var2 = new dw5(context2, (TLRPC.TL_chatInviteExported) jn6Var.j0.get(i - i24), jn6Var.d, hashMap, jn6Var, jn6Var.n, false, jn6Var.h);
                        jn6Var.m0 = dw5Var2;
                        dw5Var2.a2 = jn6Var.q0;
                        dw5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((hu7) this.b).d0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).B0((Context) this.c, view, i);
                break;
            case 20:
                z99 z99Var = (z99) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = z99Var.O1;
                if (view instanceof z7a) {
                    z7a z7aVar = (z7a) view;
                    if (z7aVar.getBoost().cooldown_until_date > 0) {
                        new p31(z99Var.c, z99Var.H0).G(R.raw.chats_infotip, 5, gl.T2(ve6.G(zn0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(z7aVar.getBoost())) {
                            arrayList4.remove(z7aVar.getBoost());
                        } else {
                            arrayList4.add(z7aVar.getBoost());
                        }
                        z7aVar.c(arrayList4.contains(z7aVar.getBoost()), true);
                        z99Var.T0(true);
                        z99Var.S1.a(arrayList4, chat2);
                        break;
                    }
                }
                break;
            case 21:
                d(i, view);
                break;
            case 22:
                e(i, view);
                break;
            case 23:
                f(i, view);
                break;
            default:
                ((UsersSelectActivity) this.b).a0((Context) this.c, view, i);
                break;
        }
    }
}
