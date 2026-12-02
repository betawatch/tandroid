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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements ib9 {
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
        f57 f57Var = (f57) this.b;
        c57 c57Var = (c57) this.c;
        if (i == 0) {
            f57Var.getClass();
            return;
        }
        v47 adapter = f57Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = f57Var.getAdapter().J(i2);
            int i3 = f57Var.getAdapter().Y;
            int i4 = f57Var.getAdapter().Z;
            if (f57Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = f57Var.getAdapter().m0;
                if (chat == null && f57Var.getAdapter().H0 != null) {
                    chat = f57Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(f57Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ae2.K(chat, false);
                } else {
                    str = "";
                }
                c57Var.z0(i3, i4, m00.k(sb, str, " "), false);
                return;
            }
            if (f57Var.getAdapter().G != null && i2 == 0) {
                c57Var.z0(i3, i4, m00.k(new StringBuilder(), f57Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof v7b) {
                    ((v7b) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                c57Var.l0(tL_document, z77.U(tL_document), f57Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = ae2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    c57Var.z0(i3, i4, rw6.o("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (rgc.p(user) != null) {
                    c57Var.z0(i3, i4, "@" + rgc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(nf4.p(rgc.k(user, false), " "));
                    spannableString.setSpan(new odc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    c57Var.z0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                c57Var.z0(i3, i4, J + " ", false);
            } else if (J instanceof jv6) {
                String str2 = ((jv6) J).a;
                c57Var.E0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        c57Var.z0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = c57Var.X();
                        } catch (Exception e) {
                            zd4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = vl.e(dgc.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(z77.U(e2));
                        spannableString2.setSpan(e2 != null ? new gm(e2, fontMetricsInt) : new gm(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        c57Var.z0(i3, i4, spannableString2, false);
                        f57Var.o(false);
                    }
                }
                c57Var.z0(i3, i4, str2, true);
                f57Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    c57Var.z(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(f57Var.getAdapter().S);
                f57Var.R = arrayList;
                PhotoViewer.r0().T1(null, f57Var.h, f57Var.a);
                PhotoViewer.r0().o1(arrayList, f57Var.getAdapter().M(i2), 3, false, f57Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        mn8 mn8Var = (mn8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = mn8Var.q1;
        in8 in8Var = mn8Var.i1;
        if (gl.D1(context)) {
            ArrayList arrayList = mn8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof xpb) {
                    int S = in8Var.S(i) - 1;
                    int Q = in8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    ln8 ln8Var = (ln8) mn8Var.s1.get(S);
                    if (Q != ln8Var.b() || hashSet.contains(ln8Var)) {
                        return;
                    }
                    if (ln8Var.e && ln8Var.f < ln8Var.b.size()) {
                        int min = Math.min(ln8Var.f + 50, ln8Var.b.size());
                        ln8Var.f = min;
                        if (min == ln8Var.b.size()) {
                            ln8Var.e = false;
                        }
                        mn8Var.y0(null);
                        in8Var.X(true);
                        return;
                    }
                    hashSet.add(ln8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = mn8Var.p1;
                    tL_messages_getPollVotes.id = mn8Var.n1.e1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = ln8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = ln8Var.c;
                    ConnectionsManager.getInstance(mn8Var.a).sendRequest(tL_messages_getPollVotes, new bp7(mn8Var, ln8Var, (byte) 8));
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
                    mn8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof ov1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i4 = ((ov1) S2).i();
                                mn8Var.h1.getChildAt(0);
                                if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.y3(i2);
                            } else {
                                TLRPC.Chat chat = ((ov1) S2).e;
                                if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.y3(i2);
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
        v8a v8aVar = (v8a) this.b;
        ohb ohbVar = (ohb) this.c;
        e eVar = ohbVar.f;
        r8a r8aVar = v8aVar.x;
        e8a e8aVar = v8aVar.r;
        if (i < 0 || i >= r8aVar.c.size()) {
            return;
        }
        o8a o8aVar = (o8a) r8aVar.c.get(i);
        TL_stories.StoryView storyView = o8aVar.b;
        TL_stories.StoryReaction storyReaction = o8aVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            ohbVar.L(ProfileActivity.Q2(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(v8aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) o8aVar.b).story, mbb.a(e8aVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            ohbVar.L(ProfileActivity.Q2(bh3.n(storyReaction.peer_id)));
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
            ohbVar.L(new ov1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        u8a u8aVar = v8aVar.F;
        int i2 = 0;
        int i3 = -1;
        if (u8aVar != null) {
            int size = u8aVar.i.size();
            while (i2 < v8aVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) v8aVar.F.i.get(i2);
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
            v8aVar.H = null;
            eVar.createOverlayStoryViewer().J(v8aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, mbb.a(e8aVar));
            return;
        }
        v8aVar.H = new zab(v8aVar.w, arrayList);
        v8aVar.I = i2;
        u8a u8aVar2 = v8aVar.F;
        ohb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = v8aVar.getContext();
        zab zabVar = v8aVar.H;
        mbb a = mbb.a(e8aVar);
        a.e = new tj9(u8aVar2, (byte) 26);
        createOverlayStoryViewer.G(context, i3, zabVar, a);
    }

    private final void e(int i, View view) {
        s5c s5cVar = (s5c) this.b;
        ps1 ps1Var = (ps1) this.c;
        EditText editText = s5cVar.w;
        long a = ((o5c) s5cVar.s.c.get(i)).a();
        ov1 ov1Var = ps1Var.a;
        if (ov1Var.c8()) {
            ov1Var.ya(a);
        } else {
            q6c q6cVar = ov1Var.g2;
            if (q6cVar != null) {
                q6cVar.k(a, false);
            }
        }
        boolean h = s5cVar.h();
        s5cVar.V = 0L;
        s5cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            s5cVar.l(false);
            s5cVar.n();
        }
        editText.clearFocus();
        s5cVar.d();
    }

    private final void f(int i, View view) {
        g9c g9cVar = (g9c) this.b;
        atb atbVar = (atb) this.c;
        hdc G = g9cVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = g9cVar.T1;
                if (charSequence == null || g9cVar.S1) {
                    return;
                }
                gl.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (dgc.h(g9cVar.a).p()) {
                    fg7.s1(g9cVar.a).j4.K(0L, !r4.A(0L));
                    g9cVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new op8(13, atbVar, g9cVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07ee  */
    @Override // ib9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        t07 t07Var;
        hdc G;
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
        pbb pbbVar;
        byte b = 15;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                atb atbVar = (atb) this.c;
                hdc G2 = s0Var.e2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, atbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = ue6.M0(2131754995, null);
                    alertDialog$Builder.a.U = ue6.M0(2131754994, null);
                    alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                    alertDialog$Builder.j(ue6.M0(2131751555, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                lo0 lo0Var = (lo0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = lo0Var.U1;
                if (view instanceof rlb) {
                    rlb rlbVar = (rlb) view;
                    int type = rlbVar.getType();
                    boolean z = rlbVar.e.h;
                    boolean z2 = !z;
                    rlbVar.setChecked(z2);
                    int i5 = rlb.M;
                    if (type == 0) {
                        lo0Var.o2 = z2;
                        lo0Var.a1(false, false);
                    } else if (type == 1) {
                        rlbVar.setDivider(z2);
                        lo0Var.n2 = z2;
                        lo0Var.a1(false, false);
                        vm0 vm0Var = lo0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < vm0Var.e.size()) {
                                um0 um0Var = (um0) vm0Var.e.get(i6);
                                if (um0Var.a == 15) {
                                    byte b2 = um0Var.l;
                                    int i7 = rlb.M;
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
                                t07 t07Var2 = lo0Var.i2;
                                if (t07Var2 != null) {
                                    ((p7a) t07Var2.b).X0(1, arrayList);
                                    ((on0) t07Var2.c).h1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                t07 t07Var3 = lo0Var.i2;
                                if (t07Var3 != null) {
                                    ((p7a) t07Var3.b).X0(1, arrayList);
                                    ((on0) t07Var3.c).h1.E(1);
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
                        ub9 ub9Var = lo0Var.j1;
                        if (sf0Var.b()) {
                            for (int i10 = 0; i10 < ub9Var.getChildCount(); i10++) {
                                View childAt = ub9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(sf0Var)) {
                                    ((sf0) childAt).c(childAt == sf0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof t28) {
                    int selectedType2 = ((t28) view).getSelectedType();
                    if (lo0Var.a2 == selectedType2 && (t07Var = lo0Var.i2) != null) {
                        ((p7a) t07Var.b).X0(3, lo0Var.V1);
                        ((on0) t07Var.c).h1.E(1);
                    }
                    lo0Var.a2 = selectedType2;
                    lo0Var.a1(false, false);
                    break;
                } else if (view instanceof kt3) {
                    lo0Var.c2 = ((TLRPC.TL_premiumGiftCodeOption) ((kt3) view).getGifCode()).months;
                    lo0Var.a1(false, false);
                    lo0Var.X1.G();
                    break;
                } else if (view instanceof ka3) {
                    Context context = eVar.getContext();
                    long j = lo0Var.d2;
                    do0 do0Var = new do0(lo0Var);
                    atb atbVar2 = lo0Var.H0;
                    fj fjVar = new fj(atbVar2);
                    int i11 = fjVar.b;
                    sed sedVar = new sed(context, atbVar2);
                    ((yx0) sedVar.a).u0 = false;
                    pu7 pu7Var = new pu7(context, atbVar2);
                    int i12 = fjVar.a;
                    pu7Var.setTextColor(i12);
                    pu7Var.setTextOffset(gl.M(10.0f));
                    pu7Var.setItemCount(5);
                    hn0 hn0Var = new hn0(context, atbVar2);
                    hn0Var.setWrapSelectorWheel(true);
                    hn0Var.setAllItemsCount(24);
                    hn0Var.setItemCount(5);
                    hn0Var.setTextColor(i12);
                    hn0Var.setTextOffset(-gl.M(10.0f));
                    hn0Var.setTag("HOUR");
                    in0 in0Var = new in0(context, atbVar2);
                    in0Var.setWrapSelectorWheel(true);
                    in0Var.setAllItemsCount(60);
                    in0Var.setItemCount(5);
                    in0Var.setTextColor(i12);
                    in0Var.setTextOffset(-gl.M(34.0f));
                    ji jiVar = new ji(context, fjVar, pu7Var, hn0Var, in0Var);
                    jiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    jiVar.addView(frameLayout, vxe.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(ue6.M0(2131753272, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    et2.s(textView, 1, 20.0f);
                    frameLayout.addView(textView, vxe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    jiVar.addView(linearLayout, vxe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    wb wbVar = new wb(context, (byte) 12);
                    long f = fg7.s1(dgc.t0).l4.H0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(pu7Var, vxe.l(0.5f, 0, or7.s4));
                    pu7Var.setMinValue(0);
                    pu7Var.setMaxValue(i14 - 1);
                    pu7Var.setWrapSelectorWheel(false);
                    pu7Var.setTag("DAY");
                    pu7Var.setFormatter(new an0(currentTimeMillis, calendar, i13, (byte) 0));
                    bn0 bn0Var = new bn0(jiVar, hn0Var, in0Var, i15, i16, pu7Var);
                    pu7Var.setOnValueChangedListener(bn0Var);
                    hn0Var.setMinValue(0);
                    hn0Var.setMaxValue(23);
                    linearLayout.addView(hn0Var, vxe.l(0.2f, 0, or7.s4));
                    hn0Var.setFormatter(new i00((byte) 29));
                    hn0Var.setOnValueChangedListener(bn0Var);
                    in0Var.setMinValue(0);
                    in0Var.setMaxValue(11);
                    in0Var.setValue(0);
                    in0Var.setFormatter(new cn0((byte) 0));
                    linearLayout.addView(in0Var, vxe.l(0.3f, 0, or7.s4));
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
                        pu7Var.setValue(timeInMillis);
                        pu7Var.getValue();
                        bn0Var.e(pu7Var, pu7Var.getValue());
                        hn0Var.getValue();
                        bn0Var.e(hn0Var, hn0Var.getValue());
                    }
                    wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    wbVar.setGravity(17);
                    wbVar.setTextColor(fjVar.g);
                    wbVar.setTextSize(1, 14.0f);
                    wbVar.setTypeface(gl.o());
                    wbVar.setBackground(wsb.e(fjVar.h, 8.0f));
                    wbVar.setText(ue6.M0(2131753528, "BoostingConfirm"));
                    jiVar.addView(wbVar, vxe.t(-1, 48, 83, 16, 15, 16, 16));
                    wbVar.setOnClickListener(new wf(calendar, pu7Var, hn0Var, in0Var, do0Var, sedVar));
                    yx0 yx0Var = (yx0) sedVar.a;
                    yx0Var.N = jiVar;
                    yx0Var.show();
                    yx0Var.o0(i11);
                    yx0Var.H(i11);
                    gl.m3(yx0Var, yn2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof na) {
                    t07 t07Var4 = lo0Var.i2;
                    if (t07Var4 != null) {
                        ((p7a) t07Var4.b).X0(2, lo0Var.T1);
                        ((on0) t07Var4.c).h1.E(1);
                        break;
                    }
                } else if (view instanceof b0b) {
                    TL_stars.TL_starsGiveawayOption option = ((b0b) view).getOption();
                    if (option != null) {
                        lo0Var.g2 = option.stars;
                        lo0Var.a1(true, true);
                        lo0Var.Z0(true);
                        lo0Var.R0();
                        break;
                    }
                } else if (view instanceof w3b) {
                    lo0Var.b2 = true;
                    lo0Var.a1(true, true);
                    break;
                }
                break;
            case 2:
                ((wo0) this.b).E0((Context) this.c, view, i);
                break;
            case 3:
                ur0 ur0Var = (ur0) this.b;
                wf2 wf2Var = (wf2) this.c;
                qec qecVar = ur0Var.Q1;
                if (qecVar != null && (G = qecVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof z9c) {
                        wf2Var.a(((z9c) obj).a);
                        ur0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((bh1) this.b).E0((Context) this.c, i);
                break;
            case 5:
                ((ki1) this.b).W0((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                xh1 xh1Var = (xh1) this.b;
                bi1 bi1Var = (bi1) this.c;
                ki1 ki1Var = xh1Var.c;
                int i17 = bi1Var.d;
                utb utbVar = bi1Var.b;
                wf7 wf7Var = fg7.s1(i17).F3;
                if (wf7Var != null) {
                    ArrayList arrayList2 = wf7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((vf7) arrayList2.get(i)).c;
                        ki1Var.f = i2;
                        ki1Var.e1(true);
                        ki1Var.h1(true);
                        ki1Var.i1();
                        if (view.getLeft() >= gl.M(24.0f) + utbVar.getPaddingLeft()) {
                            utbVar.A0(-((gl.M(48.0f) + utbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (utbVar.getMeasuredWidth() - utbVar.getPaddingRight()) - gl.M(24.0f)) {
                            utbVar.A0(nm9.f(48.0f, utbVar.getMeasuredWidth() - utbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                ki1Var.f = i2;
                ki1Var.e1(true);
                ki1Var.h1(true);
                ki1Var.i1();
                if (view.getLeft() >= gl.M(24.0f) + utbVar.getPaddingLeft()) {
                }
                break;
            case 7:
                ov1 ov1Var = (ov1) this.b;
                TLObject tLObject = (TLObject) ((j97) this.c).c.get(i);
                if (tLObject != null) {
                    ov1Var.M5(true);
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
                atb atbVar3 = (atb) this.c;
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
                                    x82 x82Var = new x82(1, j22Var, atbVar3, j22Var.getContext());
                                    j22Var.U0 = x82Var;
                                    j22Var.d1(x82Var);
                                }
                                j22Var.d1(j22Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (j22Var.C1 == null && (eVar2 instanceof ov1)) {
                                TLRPC.User i18 = ((ov1) eVar2).i();
                                if (j22.z0(i18)) {
                                    c52 c52Var = new c52(j22Var, j22Var.getContext(), j22Var.N2, i18, atbVar3);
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
                                        p52 p52Var = new p52(j22Var, j22Var.getContext(), atbVar3, (j22Var.I0 || j22Var.V2) ? false : true);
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
                                    x82 x82Var2 = new x82(6, j22Var, atbVar3, j22Var.getContext());
                                    j22Var.U0 = x82Var2;
                                    j22Var.d1(x82Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (j22Var.S2 || !j22Var.L()) {
                                if (j22Var.S2) {
                                    j22Var.f1(true, null);
                                } else {
                                    x82 x82Var3 = new x82(9, j22Var, atbVar3, j22Var.getContext());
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
                                            b82 b82Var = new b82(j22Var, j22Var.getContext(), true, atbVar3, null);
                                            j22Var.t1 = b82Var;
                                            x12VarArr[12] = b82Var;
                                            b82Var.setDelegate(new l02(j22Var, b3));
                                        }
                                        j22Var.d1(j22Var.t1);
                                    } else {
                                        x82 x82Var4 = new x82(9, j22Var, atbVar3, j22Var.getContext());
                                        j22Var.U0 = x82Var4;
                                        j22Var.d1(x82Var4);
                                    }
                                }
                            } else if (intValue == 13) {
                                if (j22Var.A1 == null) {
                                    q42 q42Var = new q42(j22Var, j22Var.getContext(), atbVar3, true);
                                    j22Var.A1 = q42Var;
                                    x12VarArr[8] = q42Var;
                                    q42Var.setDelegate(j22Var.e3);
                                }
                                j22Var.d1(j22Var.A1);
                            } else if (intValue == 14) {
                                if (j22Var.z1 == null) {
                                    q42 q42Var2 = new q42(j22Var, j22Var.getContext(), atbVar3, false);
                                    j22Var.z1 = q42Var2;
                                    x12VarArr[9] = q42Var2;
                                    q42Var2.setDelegate(j22Var.e3);
                                }
                                j22Var.d1(j22Var.z1);
                            } else if (intValue == 16) {
                                w82 w82Var = j22Var.B1;
                                if (w82Var == null) {
                                    w82Var = new w82(j22Var.N2, j22Var, atbVar3, j22Var.getContext());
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
                            x2d.a(j22Var.getContext(), new gy1((Object) j22Var, (Object) y12Var, (byte) (c == true ? 1 : 0)), null);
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
                atb atbVar4 = (atb) this.c;
                q32 q32Var = w32Var.Q;
                cc9 adapter = w32Var.L.getAdapter();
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
                        bc8 bc8Var = new bc8(w32Var.d.k1, mw2Var, null, null, null, null, str, str2, atbVar4);
                        bc8Var.A1 = new i32(w32Var);
                        bc8Var.show();
                        break;
                    } else {
                        w32Var.d0((v32) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((te2) this.b).j0((Context) this.c, view, i);
                break;
            case 11:
                ge3 ge3Var = (ge3) this.b;
                e eVar3 = (e) this.c;
                qf2 qf2Var = (qf2) ge3Var.c.d.get(i);
                dtb i21 = qf2Var.a.i(ge3Var.r);
                hub hubVar = qf2Var.a.c;
                if (hubVar == null) {
                    str5 = null;
                } else {
                    str5 = hubVar.b;
                    if (str5 == null) {
                        str5 = hubVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    hub hubVar2 = qf2Var.a.c;
                    if (hubVar2 != null && (str6 = hubVar2.b) == null) {
                        str6 = hubVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i21 == null) {
                            TLRPC.TL_theme tL_theme = ((l04) qf2Var.a.f.get(ge3Var.r)).b;
                            dtb O0 = etb.O0(etb.q0(tL_theme.settings.get(((l04) qf2Var.a.f.get(ge3Var.r)).d)));
                            if (O0 != null) {
                                ctb ctbVar = (ctb) O0.d0.get(tL_theme.id);
                                if (ctbVar == null) {
                                    ctbVar = O0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = ctbVar.a;
                                O0.u(i3);
                            }
                            i21 = O0;
                        }
                        etb.I1(i21, false, i3, view);
                        ge3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = ge3Var.c.d.size();
                            pf2Var = ge3Var.c;
                            if (i4 < size) {
                                pf2Var.E(ge3Var.h);
                                for (int i22 = 0; i22 < ge3Var.a.getChildCount(); i22++) {
                                    ewb ewbVar = (ewb) ge3Var.a.getChildAt(i22);
                                    if (ewbVar != view && (pbbVar = ewbVar.K) != null) {
                                        gl.r(pbbVar);
                                        ewbVar.K.run();
                                    }
                                }
                                ((ewb) view).e();
                                if (i21 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((ge3Var.n == 1 || i21.o()) ? "lastDarkTheme" : "lastDayTheme", i21.k());
                                    edit.commit();
                                }
                                etb.K1(eVar3);
                                break;
                            } else {
                                ((qf2) pf2Var.d.get(i4)).d = i4 == ge3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((l04) qf2Var.a.f.get(ge3Var.r)).e;
                if (i21 == null) {
                }
                etb.I1(i21, false, i3, view);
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
                ((bw3) this.b).d0((Context) this.c, i);
                break;
            case 13:
                ((rf5) this.b).p0((Context) this.c, view, i);
                break;
            case 14:
                dz5 dz5Var = (dz5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                zy5 zy5Var = dz5Var.l1;
                ArrayList arrayList3 = dz5Var.o1;
                if (!dz5Var.w1 && arrayList3.get(i) != dz5Var.s1) {
                    dz5Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof ag5;
                    if (z4) {
                        ((ag5) view).c(true, true);
                    } else if (view instanceof mja) {
                        ((mja) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = zy5Var.getChildCount();
                    for (int i23 = 0; i23 < childCount; i23++) {
                        View childAt2 = zy5Var.getChildAt(i23);
                        if (childAt2 != view) {
                            if (z4) {
                                ((ag5) childAt2).c(false, true);
                            } else if (view instanceof mja) {
                                ((mja) childAt2).b(false, true);
                            }
                        }
                    }
                    if (dz5Var.r1 != 0) {
                        dz5Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                in6 in6Var = (in6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = in6Var.l0;
                if (i == in6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(in6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        fg7.s1(dgc.t0).i4(user3, false, false);
                        in6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == in6Var.y) {
                    y86 y86Var = new y86(0, in6Var.n);
                    y86Var.T = in6Var.t0;
                    in6Var.presentFragment(y86Var);
                    break;
                } else {
                    int i24 = in6Var.E;
                    if (i < i24 || i >= in6Var.F) {
                        int i25 = in6Var.I;
                        if (i < i25 || i >= in6Var.J) {
                            if (i == in6Var.O) {
                                if (!in6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(in6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = ue6.M0(2131751532, null);
                                    alertDialog$Builder2.a.U = ue6.M0(2131751533, null);
                                    alertDialog$Builder2.j(ue6.M0(2131751555, null), new wm6(in6Var));
                                    alertDialog$Builder2.g(ue6.M0(2131752562, null), null);
                                    in6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i26 = in6Var.V;
                                if (i >= i26 && i < in6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) in6Var.n0.get(i - i26);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        in6Var.getMessagesController().i4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    in6 in6Var2 = new in6(in6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    in6Var2.m0(in6Var.d, null);
                                    in6Var.presentFragment(in6Var2);
                                    break;
                                }
                            }
                        } else {
                            cw5 cw5Var = new cw5(context2, (TLRPC.TL_chatInviteExported) in6Var.k0.get(i - i25), in6Var.d, hashMap, in6Var, in6Var.n, false, in6Var.h);
                            in6Var.m0 = cw5Var;
                            cw5Var.show();
                            break;
                        }
                    } else {
                        cw5 cw5Var2 = new cw5(context2, (TLRPC.TL_chatInviteExported) in6Var.j0.get(i - i24), in6Var.d, hashMap, in6Var, in6Var.n, false, in6Var.h);
                        in6Var.m0 = cw5Var2;
                        cw5Var2.a2 = in6Var.q0;
                        cw5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((iu7) this.b).e0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).C0((Context) this.c, view, i);
                break;
            case 20:
                ba9 ba9Var = (ba9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = ba9Var.O1;
                if (view instanceof a8a) {
                    a8a a8aVar = (a8a) view;
                    if (a8aVar.getBoost().cooldown_until_date > 0) {
                        new p31(ba9Var.c, ba9Var.H0).G(R.raw.chats_infotip, 5, gl.T2(ue6.G(zn0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(a8aVar.getBoost())) {
                            arrayList4.remove(a8aVar.getBoost());
                        } else {
                            arrayList4.add(a8aVar.getBoost());
                        }
                        a8aVar.c(arrayList4.contains(a8aVar.getBoost()), true);
                        ba9Var.T0(true);
                        ba9Var.S1.a(arrayList4, chat2);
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
                ((UsersSelectActivity) this.b).b0((Context) this.c, view, i);
                break;
        }
    }
}
