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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements z89 {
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
        f37 f37Var = (f37) this.b;
        c37 c37Var = (c37) this.c;
        if (i == 0) {
            f37Var.getClass();
            return;
        }
        v27 adapter = f37Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = f37Var.getAdapter().J(i2);
            int i3 = f37Var.getAdapter().Y;
            int i4 = f37Var.getAdapter().Z;
            if (f37Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = f37Var.getAdapter().m0;
                if (chat == null && f37Var.getAdapter().H0 != null) {
                    chat = f37Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(f37Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + fd2.K(chat, false);
                } else {
                    str = "";
                }
                c37Var.H0(i3, i4, b00.k(sb, str, " "), false);
                return;
            }
            if (f37Var.getAdapter().G != null && i2 == 0) {
                c37Var.H0(i3, i4, b00.k(new StringBuilder(), f37Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof j5b) {
                    ((j5b) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                c37Var.m0(tL_document, y57.U(tL_document), f37Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = fd2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    c37Var.H0(i3, i4, me4.y("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (cec.p(user) != null) {
                    c37Var.H0(i3, i4, "@" + cec.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(me4.o(cec.k(user, false), " "));
                    spannableString.setSpan(new abc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    c37Var.H0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                c37Var.H0(i3, i4, J + " ", false);
            } else if (J instanceof kt6) {
                String str2 = ((kt6) J).a;
                c37Var.T0(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        c37Var.H0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = c37Var.w();
                        } catch (Exception e) {
                            yc4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = vl.e(pdc.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(y57.U(e2));
                        spannableString2.setSpan(e2 != null ? new gm(e2, fontMetricsInt) : new gm(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        c37Var.H0(i3, i4, spannableString2, false);
                        f37Var.o(false);
                    }
                }
                c37Var.H0(i3, i4, str2, true);
                f37Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    c37Var.s(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(f37Var.getAdapter().S);
                f37Var.R = arrayList;
                PhotoViewer.q0().T1(null, f37Var.h, f37Var.a);
                PhotoViewer.q0().o1(arrayList, f37Var.getAdapter().M(i2), 3, false, f37Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        wk8 wk8Var = (wk8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = wk8Var.u1;
        sk8 sk8Var = wk8Var.m1;
        if (gl.D1(context)) {
            ArrayList arrayList = wk8Var.z1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof hnb) {
                    int S = sk8Var.S(i) - 1;
                    int Q = sk8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    vk8 vk8Var = (vk8) wk8Var.w1.get(S);
                    if (Q != vk8Var.b() || hashSet.contains(vk8Var)) {
                        return;
                    }
                    if (vk8Var.e && vk8Var.f < vk8Var.b.size()) {
                        int min = Math.min(vk8Var.f + 50, vk8Var.b.size());
                        vk8Var.f = min;
                        if (min == vk8Var.b.size()) {
                            vk8Var.e = false;
                        }
                        wk8Var.E0(null);
                        sk8Var.X(true);
                        return;
                    }
                    hashSet.add(vk8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = wk8Var.t1;
                    tL_messages_getPollVotes.id = wk8Var.r1.e1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = vk8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = vk8Var.c;
                    ConnectionsManager.getInstance(wk8Var.a).sendRequest(tL_messages_getPollVotes, new zm7(wk8Var, vk8Var, (byte) 8));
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
                    wk8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof cv1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User h = ((cv1) S2).h();
                                wk8Var.l1.getChildAt(0);
                                if (h != null && h.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.x3(i2);
                            } else {
                                TLRPC.Chat chat = ((cv1) S2).e;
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

    private final void c(int i, View view) {
        TLRPC.Message message;
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        k6a k6aVar = (k6a) this.b;
        cfb cfbVar = (cfb) this.c;
        e eVar = cfbVar.f;
        g6a g6aVar = k6aVar.x;
        t5a t5aVar = k6aVar.r;
        if (i < 0 || i >= g6aVar.c.size()) {
            return;
        }
        d6a d6aVar = (d6a) g6aVar.c.get(i);
        TL_stories.StoryView storyView = d6aVar.b;
        TL_stories.StoryReaction storyReaction = d6aVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            cfbVar.L(ProfileActivity.P2(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(k6aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) d6aVar.b).story, a9b.a(t5aVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            cfbVar.L(ProfileActivity.P2(fg3.n(storyReaction.peer_id)));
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
            long n = fg3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            cfbVar.L(new cv1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        j6a j6aVar = k6aVar.F;
        int i2 = 0;
        int i3 = -1;
        if (j6aVar != null) {
            int size = j6aVar.i.size();
            while (i2 < k6aVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) k6aVar.F.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = fg3.n(tL_storyReactionPublicRepost.peer_id);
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
            k6aVar.H = null;
            eVar.createOverlayStoryViewer().J(k6aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, a9b.a(t5aVar));
            return;
        }
        k6aVar.H = new n8b(k6aVar.w, arrayList);
        k6aVar.I = i2;
        j6a j6aVar2 = k6aVar.F;
        cfb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = k6aVar.getContext();
        n8b n8bVar = k6aVar.H;
        a9b a = a9b.a(t5aVar);
        a.e = new ud9(j6aVar2, (byte) 27);
        createOverlayStoryViewer.G(context, i3, n8bVar, a);
    }

    private final void d(int i, View view) {
        e3c e3cVar = (e3c) this.b;
        es1 es1Var = (es1) this.c;
        EditText editText = e3cVar.w;
        long a = ((a3c) e3cVar.s.c.get(i)).a();
        cv1 cv1Var = es1Var.a;
        if (cv1Var.c8()) {
            cv1Var.ya(a);
        } else {
            c4c c4cVar = cv1Var.g2;
            if (c4cVar != null) {
                c4cVar.k(a, false);
            }
        }
        boolean h = e3cVar.h();
        e3cVar.V = 0L;
        e3cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            e3cVar.l(false);
            e3cVar.n();
        }
        editText.clearFocus();
        e3cVar.d();
    }

    private final void f(int i, View view) {
        s6c s6cVar = (s6c) this.b;
        kqb kqbVar = (kqb) this.c;
        tac G = s6cVar.e2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = s6cVar.X1;
                if (charSequence == null || s6cVar.W1) {
                    return;
                }
                gl.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (pdc.h(s6cVar.a).p()) {
                    ce7.s1(s6cVar.a).j4.K(0L, !r4.A(0L));
                    s6cVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new an8(13, kqbVar, s6cVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07db  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07f0  */
    @Override // z89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, View view) {
        uy6 uy6Var;
        tac G;
        int i2;
        Object O;
        rv2 rv2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        ve2 ve2Var;
        ibb ibbVar;
        byte b = 12;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                kqb kqbVar = (kqb) this.c;
                tac G2 = s0Var.i2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = sc6.M0(2131754995, null);
                    alertDialog$Builder.a.U = sc6.M0(2131754994, null);
                    alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                    alertDialog$Builder.j(sc6.M0(2131751555, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                ao0 ao0Var = (ao0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = ao0Var.Y1;
                if (view instanceof ejb) {
                    ejb ejbVar = (ejb) view;
                    int type = ejbVar.getType();
                    boolean z = ejbVar.e.h;
                    boolean z2 = !z;
                    ejbVar.setChecked(z2);
                    int i5 = ejb.M;
                    if (type == 0) {
                        ao0Var.s2 = z2;
                        ao0Var.g1(false, false);
                    } else if (type == 1) {
                        ejbVar.setDivider(z2);
                        ao0Var.r2 = z2;
                        ao0Var.g1(false, false);
                        km0 km0Var = ao0Var.b2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < km0Var.e.size()) {
                                jm0 jm0Var = (jm0) km0Var.e.get(i6);
                                if (jm0Var.a == 15) {
                                    byte b2 = jm0Var.l;
                                    int i7 = ejb.M;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            km0Var.s(i8);
                                        } else {
                                            km0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        ao0Var.b2.G();
                        boolean z3 = ao0Var.r2;
                        rn0 rn0Var = ao0Var.t2;
                        if (z3) {
                            gl.r(rn0Var);
                        } else {
                            gl.e3(rn0Var, 250L);
                        }
                    }
                }
                if (view instanceof if0) {
                    if (view instanceof pn0) {
                        int selectedType = ((pn0) view).getSelectedType();
                        int i9 = pn0.w;
                        if (selectedType == 2) {
                            if (ao0Var.c2 == selectedType) {
                                uy6 uy6Var2 = ao0Var.m2;
                                if (uy6Var2 != null) {
                                    ((e5a) uy6Var2.b).d1(1, arrayList);
                                    ((dn0) uy6Var2.c).l1.F(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                uy6 uy6Var3 = ao0Var.m2;
                                if (uy6Var3 != null) {
                                    ((e5a) uy6Var3.b).d1(1, arrayList);
                                    ((dn0) uy6Var3.c).l1.F(1);
                                }
                            } else {
                                ao0Var.d2 = selectedType;
                                ao0Var.g1(true, true);
                                ao0Var.f1(true);
                                ao0Var.X0();
                            }
                        }
                        ao0Var.c2 = selectedType;
                        ao0Var.g1(true, true);
                        ao0Var.f1(true);
                        ao0Var.X0();
                    } else {
                        if0 if0Var = (if0) view;
                        l99 l99Var = ao0Var.n1;
                        if (if0Var.b()) {
                            for (int i10 = 0; i10 < l99Var.getChildCount(); i10++) {
                                View childAt = l99Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(if0Var)) {
                                    ((if0) childAt).c(childAt == if0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof h08) {
                    int selectedType2 = ((h08) view).getSelectedType();
                    if (ao0Var.e2 == selectedType2 && (uy6Var = ao0Var.m2) != null) {
                        ((e5a) uy6Var.b).d1(3, ao0Var.Z1);
                        ((dn0) uy6Var.c).l1.F(1);
                    }
                    ao0Var.e2 = selectedType2;
                    ao0Var.g1(false, false);
                    break;
                } else if (view instanceof ms3) {
                    ao0Var.g2 = ((TLRPC.TL_premiumGiftCodeOption) ((ms3) view).getGifCode()).months;
                    ao0Var.g1(false, false);
                    ao0Var.b2.G();
                    break;
                } else if (view instanceof n93) {
                    Context context = eVar.getContext();
                    long j = ao0Var.h2;
                    sn0 sn0Var = new sn0(ao0Var);
                    kqb kqbVar2 = ao0Var.J0;
                    fj fjVar = new fj(kqbVar2);
                    int i11 = fjVar.b;
                    wbd wbdVar = new wbd(context, kqbVar2);
                    ((nx0) wbdVar.b).w0 = false;
                    cs7 cs7Var = new cs7(context, kqbVar2);
                    int i12 = fjVar.a;
                    cs7Var.setTextColor(i12);
                    cs7Var.setTextOffset(gl.M(10.0f));
                    cs7Var.setItemCount(5);
                    wm0 wm0Var = new wm0(context, kqbVar2);
                    wm0Var.setWrapSelectorWheel(true);
                    wm0Var.setAllItemsCount(24);
                    wm0Var.setItemCount(5);
                    wm0Var.setTextColor(i12);
                    wm0Var.setTextOffset(-gl.M(10.0f));
                    wm0Var.setTag("HOUR");
                    xm0 xm0Var = new xm0(context, kqbVar2);
                    xm0Var.setWrapSelectorWheel(true);
                    xm0Var.setAllItemsCount(60);
                    xm0Var.setItemCount(5);
                    xm0Var.setTextColor(i12);
                    xm0Var.setTextOffset(-gl.M(34.0f));
                    ji jiVar = new ji(context, fjVar, cs7Var, wm0Var, xm0Var);
                    jiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    jiVar.addView(frameLayout, que.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(sc6.M0(2131753272, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    ks2.t(textView, 1, 20.0f);
                    frameLayout.addView(textView, que.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    jiVar.addView(linearLayout, que.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    wb wbVar = new wb(context, (byte) 12);
                    long f = ce7.s1(pdc.t0).l4.G0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(cs7Var, que.l(0.5f, 0, ep7.s4));
                    cs7Var.setMinValue(0);
                    cs7Var.setMaxValue(i14 - 1);
                    cs7Var.setWrapSelectorWheel(false);
                    cs7Var.setTag("DAY");
                    cs7Var.setFormatter(new pm0(currentTimeMillis, calendar, i13, (byte) 0));
                    qm0 qm0Var = new qm0(jiVar, wm0Var, xm0Var, i15, i16, cs7Var);
                    cs7Var.setOnValueChangedListener(qm0Var);
                    wm0Var.setMinValue(0);
                    wm0Var.setMaxValue(23);
                    linearLayout.addView(wm0Var, que.l(0.2f, 0, ep7.s4));
                    wm0Var.setFormatter(new wz((byte) 29));
                    wm0Var.setOnValueChangedListener(qm0Var);
                    xm0Var.setMinValue(0);
                    xm0Var.setMaxValue(11);
                    xm0Var.setValue(0);
                    xm0Var.setFormatter(new rm0((byte) 0));
                    linearLayout.addView(xm0Var, que.l(0.3f, 0, ep7.s4));
                    xm0Var.setOnValueChangedListener(qm0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        xm0Var.setValue(calendar.get(12) / 5);
                        wm0Var.setValue(calendar.get(11));
                        cs7Var.setValue(timeInMillis);
                        cs7Var.getValue();
                        qm0Var.i(cs7Var, cs7Var.getValue());
                        wm0Var.getValue();
                        qm0Var.i(wm0Var, wm0Var.getValue());
                    }
                    wbVar.setPadding(gl.M(34.0f), 0, gl.M(34.0f), 0);
                    wbVar.setGravity(17);
                    wbVar.setTextColor(fjVar.g);
                    wbVar.setTextSize(1, 14.0f);
                    wbVar.setTypeface(gl.o());
                    wbVar.setBackground(gqb.e(fjVar.h, 8.0f));
                    wbVar.setText(sc6.M0(2131753528, "BoostingConfirm"));
                    jiVar.addView(wbVar, que.t(-1, 48, 83, 16, 15, 16, 16));
                    wbVar.setOnClickListener(new wf(calendar, cs7Var, wm0Var, xm0Var, sn0Var, wbdVar));
                    nx0 nx0Var = (nx0) wbdVar.b;
                    nx0Var.O = jiVar;
                    nx0Var.show();
                    nx0Var.s0(i11);
                    nx0Var.K(i11);
                    gl.m3(nx0Var, en2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof na) {
                    uy6 uy6Var4 = ao0Var.m2;
                    if (uy6Var4 != null) {
                        ((e5a) uy6Var4.b).d1(2, ao0Var.X1);
                        ((dn0) uy6Var4.c).l1.F(1);
                        break;
                    }
                } else if (view instanceof oxa) {
                    TL_stars.TL_starsGiveawayOption option = ((oxa) view).getOption();
                    if (option != null) {
                        ao0Var.k2 = option.stars;
                        ao0Var.g1(true, true);
                        ao0Var.f1(true);
                        ao0Var.X0();
                        break;
                    }
                } else if (view instanceof l1b) {
                    ao0Var.f2 = true;
                    ao0Var.g1(true, true);
                    break;
                }
                break;
            case 2:
                ((lo0) this.b).D0((Context) this.c, view, i);
                break;
            case 3:
                jr0 jr0Var = (jr0) this.b;
                cf2 cf2Var = (cf2) this.c;
                ccc cccVar = jr0Var.U1;
                if (cccVar != null && (G = cccVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof k7c) {
                        cf2Var.a(((k7c) obj).a);
                        jr0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((pg1) this.b).D0((Context) this.c, i);
                break;
            case 5:
                ((yh1) this.b).V0((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                lh1 lh1Var = (lh1) this.b;
                ph1 ph1Var = (ph1) this.c;
                yh1 yh1Var = lh1Var.c;
                int i17 = ph1Var.d;
                frb frbVar = ph1Var.b;
                td7 td7Var = ce7.s1(i17).F3;
                if (td7Var != null) {
                    ArrayList arrayList2 = td7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((sd7) arrayList2.get(i)).c;
                        yh1Var.f = i2;
                        yh1Var.d1(true);
                        yh1Var.g1(true);
                        yh1Var.h1();
                        if (view.getLeft() >= gl.M(24.0f) + frbVar.getPaddingLeft()) {
                            frbVar.z0(-((gl.M(48.0f) + frbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (frbVar.getMeasuredWidth() - frbVar.getPaddingRight()) - gl.M(24.0f)) {
                            frbVar.z0(ck9.f(48.0f, frbVar.getMeasuredWidth() - frbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                yh1Var.f = i2;
                yh1Var.d1(true);
                yh1Var.g1(true);
                yh1Var.h1();
                if (view.getLeft() >= gl.M(24.0f) + frbVar.getPaddingLeft()) {
                }
                break;
            case 7:
                cv1 cv1Var = (cv1) this.b;
                TLObject tLObject = (TLObject) ((h77) this.c).c.get(i);
                if (tLObject != null) {
                    cv1Var.L5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    cv1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                s12 s12Var = (s12) this.b;
                kqb kqbVar3 = (kqb) this.c;
                r02 r02Var = s12Var.v3;
                k12[] k12VarArr = s12Var.t2;
                e eVar2 = s12Var.Z1;
                e Q = eVar2 == null ? LaunchActivity.Q() : eVar2;
                if (Q != null && Q.getParentActivity() != null) {
                    if (view instanceof m12) {
                        Activity parentActivity = Q.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (s12Var.I3 || s12Var.J3 || !s12Var.G0()) {
                                if (!s12Var.I3 && !s12Var.J3) {
                                    c82 c82Var = new c82(1, s12Var, kqbVar3, s12Var.getContext());
                                    s12Var.N1 = c82Var;
                                    s12Var.B1(c82Var);
                                }
                                s12Var.B1(s12Var.d2);
                            }
                        } else if (intValue == 17) {
                            if (s12Var.q2 == null && (eVar2 instanceof cv1)) {
                                TLRPC.User h = ((cv1) eVar2).h();
                                if (s12.c1(h)) {
                                    m42 m42Var = new m42(s12Var, s12Var.getContext(), s12Var.G3, h, kqbVar3);
                                    s12Var.q2 = m42Var;
                                    k12VarArr[11] = m42Var;
                                }
                            }
                            k12 k12Var = s12Var.q2;
                            if (k12Var != null) {
                                s12Var.B1(k12Var);
                            }
                        } else if (intValue == 3) {
                            if (s12Var.K3 || !s12Var.G0()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    gl.X(s12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                s12Var.l1(true);
                            }
                        } else if (intValue == 4) {
                            if (s12Var.H3 || !s12Var.G0()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    gl.X(s12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                s12Var.n1(true);
                            }
                        } else if (intValue == 5) {
                            if (s12Var.N3 || !s12Var.G0()) {
                                if (s12Var.N3 && s12Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    gl.X(s12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    s12Var.m1();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((s12Var.N3 || !s12Var.G0()) && gl.I1(eVar2)) {
                                if (s12Var.N3) {
                                    if (s12Var.i2 == null) {
                                        x42 x42Var = new x42(s12Var, s12Var.getContext(), kqbVar3, (s12Var.B1 || s12Var.O3) ? false : true);
                                        s12Var.i2 = x42Var;
                                        k12VarArr[5] = x42Var;
                                        w42 w42Var = s12Var.t4;
                                        if (w42Var != null) {
                                            x42Var.setDelegate(w42Var);
                                        } else {
                                            x42Var.setDelegate(new a02(s12Var, b));
                                        }
                                    }
                                    s12Var.B1(s12Var.i2);
                                } else {
                                    c82 c82Var2 = new c82(6, s12Var, kqbVar3, s12Var.getContext());
                                    s12Var.N1 = c82Var2;
                                    s12Var.B1(c82Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (s12Var.L3 || !s12Var.G0()) {
                                if (s12Var.L3) {
                                    s12Var.D1(true, null);
                                } else {
                                    c82 c82Var3 = new c82(9, s12Var, kqbVar3, s12Var.getContext());
                                    s12Var.N1 = c82Var3;
                                    s12Var.B1(c82Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (s12Var.m2 == null) {
                                l72 l72Var = new l72(s12Var, s12Var.J0, s12Var.getContext());
                                s12Var.m2 = l72Var;
                                k12VarArr[7] = l72Var;
                                l72Var.setupBlurredSearchField(s12Var.E4);
                            }
                            s12Var.B1(s12Var.m2);
                        } else if (intValue == 12) {
                            if (s12Var.M3 || !s12Var.G0()) {
                                if (s12Var.M3) {
                                    if (s12Var.h2 == null) {
                                        g72 g72Var = new g72(s12Var, s12Var.getContext(), true, kqbVar3, null);
                                        s12Var.h2 = g72Var;
                                        k12VarArr[1] = g72Var;
                                        g72Var.setDelegate(new a02(s12Var, (byte) 13));
                                    }
                                    s12Var.B1(s12Var.h2);
                                } else {
                                    c82 c82Var4 = new c82(9, s12Var, kqbVar3, s12Var.getContext());
                                    s12Var.N1 = c82Var4;
                                    s12Var.B1(c82Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (s12Var.o2 == null) {
                                a42 a42Var = new a42(s12Var, s12Var.getContext(), kqbVar3, true);
                                s12Var.o2 = a42Var;
                                k12VarArr[8] = a42Var;
                                a42Var.setDelegate(s12Var.X3);
                            }
                            s12Var.B1(s12Var.o2);
                        } else if (intValue == 14) {
                            if (s12Var.n2 == null) {
                                a42 a42Var2 = new a42(s12Var, s12Var.getContext(), kqbVar3, false);
                                s12Var.n2 = a42Var2;
                                k12VarArr[9] = a42Var2;
                                a42Var2.setDelegate(s12Var.X3);
                            }
                            s12Var.B1(s12Var.n2);
                        } else if (intValue == 16) {
                            b82 b82Var = s12Var.p2;
                            if (b82Var == null) {
                                b82Var = new b82(s12Var.G3, s12Var, kqbVar3, s12Var.getContext());
                                s12Var.p2 = b82Var;
                                k12VarArr[10] = b82Var;
                            }
                            s12Var.B1(b82Var);
                        } else if (view.getTag() instanceof Integer) {
                            s12Var.W3.z0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, s12Var.b1(), false, 0L);
                        }
                    } else if (view instanceof l12) {
                        l12 l12Var = (l12) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = l12Var.c;
                        if (tL_attachMenuBot == null) {
                            s12Var.W3.i0(l12Var.b);
                            s12Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            b0d.a(s12Var.getContext(), new ux1((Object) s12Var, (Object) l12Var, (byte) (c == true ? 1 : 0)), null);
                        } else {
                            s12Var.y1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = gl.M(70.0f);
                    int i18 = left - M;
                    if (i18 < 0) {
                        r02Var.z0(i18, 0, null);
                        break;
                    } else {
                        int i19 = right + M;
                        if (i19 > r02Var.getMeasuredWidth()) {
                            r02Var.z0(i19 - r02Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                g32 g32Var = (g32) this.b;
                kqb kqbVar4 = (kqb) this.c;
                a32 a32Var = g32Var.F;
                r99 adapter = g32Var.s.getAdapter();
                c32 c32Var = g32Var.G;
                if (adapter == c32Var) {
                    O = c32Var.E(i);
                } else {
                    int S = a32Var.S(i);
                    int Q2 = a32Var.Q(i);
                    if (Q2 >= 0 && S >= 0) {
                        O = a32Var.O(S, Q2);
                    }
                }
                if (O != null) {
                    if (g32Var.x.isEmpty()) {
                        if (O instanceof rv2) {
                            rv2 rv2Var2 = (rv2) O;
                            TLRPC.User user = rv2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = rv2Var2.i;
                                str4 = rv2Var2.j;
                            }
                            rv2Var = rv2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            rv2 rv2Var3 = new rv2();
                            String str7 = user2.first_name;
                            rv2Var3.i = str7;
                            String str8 = user2.last_name;
                            rv2Var3.j = str8;
                            rv2Var3.e.add(user2.phone);
                            rv2Var3.m = user2;
                            rv2Var = rv2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        p98 p98Var = new p98(g32Var.b.Z1, rv2Var, null, null, null, null, str, str2, kqbVar4);
                        p98Var.E1 = new s22(g32Var);
                        p98Var.show();
                        break;
                    } else {
                        g32Var.P((f32) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((yd2) this.b).h0((Context) this.c, view, i);
                break;
            case 11:
                jd3 jd3Var = (jd3) this.b;
                e eVar3 = (e) this.c;
                we2 we2Var = (we2) jd3Var.c.d.get(i);
                oqb i20 = we2Var.a.i(jd3Var.r);
                srb srbVar = we2Var.a.c;
                if (srbVar == null) {
                    str5 = null;
                } else {
                    str5 = srbVar.b;
                    if (str5 == null) {
                        str5 = srbVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    srb srbVar2 = we2Var.a.c;
                    if (srbVar2 != null && (str6 = srbVar2.b) == null) {
                        str6 = srbVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i20 == null) {
                            TLRPC.TL_theme tL_theme = ((mz3) we2Var.a.f.get(jd3Var.r)).b;
                            oqb O0 = pqb.O0(pqb.q0(tL_theme.settings.get(((mz3) we2Var.a.f.get(jd3Var.r)).d)));
                            if (O0 != null) {
                                nqb nqbVar = (nqb) O0.d0.get(tL_theme.id);
                                if (nqbVar == null) {
                                    nqbVar = O0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = nqbVar.a;
                                O0.u(i3);
                            }
                            i20 = O0;
                        }
                        pqb.I1(i20, false, i3, view);
                        jd3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = jd3Var.c.d.size();
                            ve2Var = jd3Var.c;
                            if (i4 < size) {
                                ve2Var.E(jd3Var.h);
                                for (int i21 = 0; i21 < jd3Var.a.getChildCount(); i21++) {
                                    ptb ptbVar = (ptb) jd3Var.a.getChildAt(i21);
                                    if (ptbVar != view && (ibbVar = ptbVar.K) != null) {
                                        gl.r(ibbVar);
                                        ptbVar.K.run();
                                    }
                                }
                                ((ptb) view).e();
                                if (i20 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((jd3Var.n == 1 || i20.o()) ? "lastDarkTheme" : "lastDayTheme", i20.k());
                                    edit.commit();
                                }
                                pqb.K1(eVar3);
                                break;
                            } else {
                                ((we2) ve2Var.d.get(i4)).d = i4 == jd3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((mz3) we2Var.a.f.get(jd3Var.r)).e;
                if (i20 == null) {
                }
                pqb.I1(i20, false, i3, view);
                jd3Var.h = i;
                i4 = 0;
                while (true) {
                    size = jd3Var.c.d.size();
                    ve2Var = jd3Var.c;
                    if (i4 < size) {
                    }
                    ((we2) ve2Var.d.get(i4)).d = i4 == jd3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((av3) this.b).b0((Context) this.c, i);
                break;
            case 13:
                ((pd5) this.b).n0((Context) this.c, view, i);
                break;
            case 14:
                cx5 cx5Var = (cx5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                yw5 yw5Var = cx5Var.p1;
                ArrayList arrayList3 = cx5Var.s1;
                if (!cx5Var.A1 && arrayList3.get(i) != cx5Var.w1) {
                    cx5Var.w1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof zd5;
                    if (z4) {
                        ((zd5) view).c(true, true);
                    } else if (view instanceof aha) {
                        ((aha) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = yw5Var.getChildCount();
                    for (int i22 = 0; i22 < childCount; i22++) {
                        View childAt2 = yw5Var.getChildAt(i22);
                        if (childAt2 != view) {
                            if (z4) {
                                ((zd5) childAt2).c(false, true);
                            } else if (view instanceof aha) {
                                ((aha) childAt2).b(false, true);
                            }
                        }
                    }
                    if (cx5Var.v1 != 0) {
                        cx5Var.H0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                hl6 hl6Var = (hl6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = hl6Var.l0;
                if (i == hl6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(hl6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        ce7.s1(pdc.t0).i4(user3, false, false);
                        hl6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == hl6Var.y) {
                    y66 y66Var = new y66(0, hl6Var.n);
                    y66Var.T = hl6Var.t0;
                    hl6Var.presentFragment(y66Var);
                    break;
                } else {
                    int i23 = hl6Var.E;
                    if (i < i23 || i >= hl6Var.F) {
                        int i24 = hl6Var.I;
                        if (i < i24 || i >= hl6Var.J) {
                            if (i == hl6Var.O) {
                                if (!hl6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(hl6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = sc6.M0(2131751532, null);
                                    alertDialog$Builder2.a.U = sc6.M0(2131751533, null);
                                    alertDialog$Builder2.j(sc6.M0(2131751555, null), new vk6(hl6Var));
                                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                                    hl6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i25 = hl6Var.V;
                                if (i >= i25 && i < hl6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) hl6Var.n0.get(i - i25);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        hl6Var.getMessagesController().i4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    hl6 hl6Var2 = new hl6(hl6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    hl6Var2.k0(hl6Var.d, null);
                                    hl6Var.presentFragment(hl6Var2);
                                    break;
                                }
                            }
                        } else {
                            bu5 bu5Var = new bu5(context2, (TLRPC.TL_chatInviteExported) hl6Var.k0.get(i - i24), hl6Var.d, hashMap, hl6Var, hl6Var.n, false, hl6Var.h);
                            hl6Var.m0 = bu5Var;
                            bu5Var.show();
                            break;
                        }
                    } else {
                        bu5 bu5Var2 = new bu5(context2, (TLRPC.TL_chatInviteExported) hl6Var.j0.get(i - i23), hl6Var.d, hashMap, hl6Var, hl6Var.n, false, hl6Var.h);
                        hl6Var.m0 = bu5Var2;
                        bu5Var2.e2 = hl6Var.q0;
                        bu5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((vr7) this.b).c0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).B0((Context) this.c, view, i);
                break;
            case 20:
                r79 r79Var = (r79) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = r79Var.S1;
                if (view instanceof p5a) {
                    p5a p5aVar = (p5a) view;
                    if (p5aVar.getBoost().cooldown_until_date > 0) {
                        new e31(r79Var.c, r79Var.J0).G(R.raw.chats_infotip, 5, gl.T2(sc6.G(on0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(p5aVar.getBoost())) {
                            arrayList4.remove(p5aVar.getBoost());
                        } else {
                            arrayList4.add(p5aVar.getBoost());
                        }
                        p5aVar.c(arrayList4.contains(p5aVar.getBoost()), true);
                        r79Var.Z0(true);
                        r79Var.W1.a(arrayList4, chat2);
                        break;
                    }
                }
                break;
            case 21:
                c(i, view);
                break;
            case 22:
                d(i, view);
                break;
            case 23:
                f(i, view);
                break;
            default:
                ((UsersSelectActivity) this.b).Z((Context) this.c, view, i);
                break;
        }
    }
}
