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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements fa9 {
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
        h47 h47Var = (h47) this.b;
        e47 e47Var = (e47) this.c;
        if (i == 0) {
            h47Var.getClass();
            return;
        }
        x37 adapter = h47Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = h47Var.getAdapter().J(i2);
            int i3 = h47Var.getAdapter().Y;
            int i4 = h47Var.getAdapter().Z;
            if (h47Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = h47Var.getAdapter().m0;
                if (chat == null && h47Var.getAdapter().H0 != null) {
                    chat = h47Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(h47Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + gd2.K(chat, false);
                } else {
                    str = "";
                }
                e47Var.W0(i3, i4, b00.k(sb, str, " "), false);
                return;
            }
            if (h47Var.getAdapter().G != null && i2 == 0) {
                e47Var.W0(i3, i4, b00.k(new StringBuilder(), h47Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof p6b) {
                    ((p6b) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                e47Var.B0(tL_document, a77.U(tL_document), h47Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = gd2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    e47Var.W0(i3, i4, uv6.o("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (jfc.p(user) != null) {
                    e47Var.W0(i3, i4, "@" + jfc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(se4.p(jfc.k(user, false), " "));
                    spannableString.setSpan(new hcc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    e47Var.W0(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                e47Var.W0(i3, i4, J + " ", false);
            } else if (J instanceof mu6) {
                String str2 = ((mu6) J).a;
                e47Var.e1(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        e47Var.W0(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = e47Var.p0();
                        } catch (Exception e) {
                            ed4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = wl.e(wec.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(a77.U(e2));
                        spannableString2.setSpan(e2 != null ? new hm(e2, fontMetricsInt) : new hm(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        e47Var.W0(i3, i4, spannableString2, false);
                        h47Var.o(false);
                    }
                }
                e47Var.W0(i3, i4, str2, true);
                h47Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    e47Var.v(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(h47Var.getAdapter().S);
                h47Var.R = arrayList;
                PhotoViewer.r0().T1(null, h47Var.h, h47Var.a);
                PhotoViewer.r0().o1(arrayList, h47Var.getAdapter().M(i2), 3, false, h47Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        gm8 gm8Var = (gm8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = gm8Var.u1;
        cm8 cm8Var = gm8Var.m1;
        if (hl.D1(context)) {
            ArrayList arrayList = gm8Var.z1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof pob) {
                    int S = cm8Var.S(i) - 1;
                    int Q = cm8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    fm8 fm8Var = (fm8) gm8Var.w1.get(S);
                    if (Q != fm8Var.b() || hashSet.contains(fm8Var)) {
                        return;
                    }
                    if (fm8Var.e && fm8Var.f < fm8Var.b.size()) {
                        int min = Math.min(fm8Var.f + 50, fm8Var.b.size());
                        fm8Var.f = min;
                        if (min == fm8Var.b.size()) {
                            fm8Var.e = false;
                        }
                        gm8Var.E0(null);
                        cm8Var.X(true);
                        return;
                    }
                    hashSet.add(fm8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = gm8Var.t1;
                    tL_messages_getPollVotes.id = gm8Var.r1.e1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = fm8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = fm8Var.c;
                    ConnectionsManager.getInstance(gm8Var.a).sendRequest(tL_messages_getPollVotes, new bo7(gm8Var, fm8Var, (byte) 8));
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
                    gm8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof cv1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User i4 = ((cv1) S2).i();
                                gm8Var.l1.getChildAt(0);
                                if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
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
        r7a r7aVar = (r7a) this.b;
        jgb jgbVar = (jgb) this.c;
        e eVar = jgbVar.f;
        n7a n7aVar = r7aVar.x;
        a7a a7aVar = r7aVar.r;
        if (i < 0 || i >= n7aVar.c.size()) {
            return;
        }
        k7a k7aVar = (k7a) n7aVar.c.get(i);
        TL_stories.StoryView storyView = k7aVar.b;
        TL_stories.StoryReaction storyReaction = k7aVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            jgbVar.L(ProfileActivity.P2(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(r7aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) k7aVar.b).story, hab.a(a7aVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            jgbVar.L(ProfileActivity.P2(ig3.n(storyReaction.peer_id)));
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
            long n = ig3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            jgbVar.L(new cv1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        q7a q7aVar = r7aVar.F;
        int i2 = 0;
        int i3 = -1;
        if (q7aVar != null) {
            int size = q7aVar.i.size();
            while (i2 < r7aVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) r7aVar.F.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = ig3.n(tL_storyReactionPublicRepost.peer_id);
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
            r7aVar.H = null;
            eVar.createOverlayStoryViewer().J(r7aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, hab.a(a7aVar));
            return;
        }
        r7aVar.H = new u9b(r7aVar.w, arrayList);
        r7aVar.I = i2;
        q7a q7aVar2 = r7aVar.F;
        jgb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = r7aVar.getContext();
        u9b u9bVar = r7aVar.H;
        hab a = hab.a(a7aVar);
        a.e = new pi9(q7aVar2, (byte) 26);
        createOverlayStoryViewer.G(context, i3, u9bVar, a);
    }

    private final void e(int i, View view) {
        l4c l4cVar = (l4c) this.b;
        es1 es1Var = (es1) this.c;
        EditText editText = l4cVar.w;
        long a = ((h4c) l4cVar.s.c.get(i)).a();
        cv1 cv1Var = es1Var.a;
        if (cv1Var.b8()) {
            cv1Var.xa(a);
        } else {
            j5c j5cVar = cv1Var.g2;
            if (j5cVar != null) {
                j5cVar.k(a, false);
            }
        }
        boolean h = l4cVar.h();
        l4cVar.V = 0L;
        l4cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            l4cVar.l(false);
            l4cVar.n();
        }
        editText.clearFocus();
        l4cVar.d();
    }

    private final void f(int i, View view) {
        z7c z7cVar = (z7c) this.b;
        trb trbVar = (trb) this.c;
        acc G = z7cVar.e2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = z7cVar.X1;
                if (charSequence == null || z7cVar.W1) {
                    return;
                }
                hl.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (wec.h(z7cVar.a).p()) {
                    ef7.s1(z7cVar.a).j4.K(0L, !r4.A(0L));
                    z7cVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new io8(13, trbVar, z7cVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07db  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07f0  */
    @Override // fa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(int i, View view) {
        vz6 vz6Var;
        acc G;
        int i2;
        Object O;
        tv2 tv2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        we2 we2Var;
        qbb qbbVar;
        byte b = 12;
        String str6 = null;
        char c = 1;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                trb trbVar = (trb) this.c;
                acc G2 = s0Var.i2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = xd6.M0(2131754995, null);
                    alertDialog$Builder.a.U = xd6.M0(2131754994, null);
                    alertDialog$Builder.g(xd6.M0(2131752562, null), null);
                    alertDialog$Builder.j(xd6.M0(2131751555, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                ao0 ao0Var = (ao0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = ao0Var.Y1;
                if (view instanceof lkb) {
                    lkb lkbVar = (lkb) view;
                    int type = lkbVar.getType();
                    boolean z = lkbVar.e.h;
                    boolean z2 = !z;
                    lkbVar.setChecked(z2);
                    int i5 = lkb.M;
                    if (type == 0) {
                        ao0Var.s2 = z2;
                        ao0Var.g1(false, false);
                    } else if (type == 1) {
                        lkbVar.setDivider(z2);
                        ao0Var.r2 = z2;
                        ao0Var.g1(false, false);
                        km0 km0Var = ao0Var.b2;
                        int i6 = 0;
                        while (true) {
                            if (i6 < km0Var.e.size()) {
                                jm0 jm0Var = (jm0) km0Var.e.get(i6);
                                if (jm0Var.a == 15) {
                                    byte b2 = jm0Var.l;
                                    int i7 = lkb.M;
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
                            hl.r(rn0Var);
                        } else {
                            hl.e3(rn0Var, 250L);
                        }
                    }
                }
                if (view instanceof if0) {
                    if (view instanceof pn0) {
                        int selectedType = ((pn0) view).getSelectedType();
                        int i9 = pn0.w;
                        if (selectedType == 2) {
                            if (ao0Var.c2 == selectedType) {
                                vz6 vz6Var2 = ao0Var.m2;
                                if (vz6Var2 != null) {
                                    ((l6a) vz6Var2.b).d1(1, arrayList);
                                    ((dn0) vz6Var2.c).l1.F(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                vz6 vz6Var3 = ao0Var.m2;
                                if (vz6Var3 != null) {
                                    ((l6a) vz6Var3.b).d1(1, arrayList);
                                    ((dn0) vz6Var3.c).l1.F(1);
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
                        ra9 ra9Var = ao0Var.n1;
                        if (if0Var.b()) {
                            for (int i10 = 0; i10 < ra9Var.getChildCount(); i10++) {
                                View childAt = ra9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(if0Var)) {
                                    ((if0) childAt).c(childAt == if0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof o18) {
                    int selectedType2 = ((o18) view).getSelectedType();
                    if (ao0Var.e2 == selectedType2 && (vz6Var = ao0Var.m2) != null) {
                        ((l6a) vz6Var.b).d1(3, ao0Var.Z1);
                        ((dn0) vz6Var.c).l1.F(1);
                    }
                    ao0Var.e2 = selectedType2;
                    ao0Var.g1(false, false);
                    break;
                } else if (view instanceof qs3) {
                    ao0Var.g2 = ((TLRPC.TL_premiumGiftCodeOption) ((qs3) view).getGifCode()).months;
                    ao0Var.g1(false, false);
                    ao0Var.b2.G();
                    break;
                } else if (view instanceof q93) {
                    Context context = eVar.getContext();
                    long j = ao0Var.h2;
                    sn0 sn0Var = new sn0(ao0Var);
                    trb trbVar2 = ao0Var.J0;
                    gj gjVar = new gj(trbVar2);
                    int i11 = gjVar.b;
                    pdd pddVar = new pdd(context, trbVar2);
                    ((nx0) pddVar.b).w0 = false;
                    kt7 kt7Var = new kt7(context, trbVar2);
                    int i12 = gjVar.a;
                    kt7Var.setTextColor(i12);
                    kt7Var.setTextOffset(hl.M(10.0f));
                    kt7Var.setItemCount(5);
                    wm0 wm0Var = new wm0(context, trbVar2);
                    wm0Var.setWrapSelectorWheel(true);
                    wm0Var.setAllItemsCount(24);
                    wm0Var.setItemCount(5);
                    wm0Var.setTextColor(i12);
                    wm0Var.setTextOffset(-hl.M(10.0f));
                    wm0Var.setTag("HOUR");
                    xm0 xm0Var = new xm0(context, trbVar2);
                    xm0Var.setWrapSelectorWheel(true);
                    xm0Var.setAllItemsCount(60);
                    xm0Var.setItemCount(5);
                    xm0Var.setTextColor(i12);
                    xm0Var.setTextOffset(-hl.M(34.0f));
                    ki kiVar = new ki(context, gjVar, kt7Var, wm0Var, xm0Var);
                    kiVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    kiVar.addView(frameLayout, rwe.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(xd6.M0(2131753272, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    ls2.s(textView, 1, 20.0f);
                    frameLayout.addView(textView, rwe.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new p8((byte) 17));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    kiVar.addView(linearLayout, rwe.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    xb xbVar = new xb(context, (byte) 12);
                    long f = ef7.s1(wec.t0).l4.H0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(kt7Var, rwe.l(0.5f, 0, lq7.s4));
                    kt7Var.setMinValue(0);
                    kt7Var.setMaxValue(i14 - 1);
                    kt7Var.setWrapSelectorWheel(false);
                    kt7Var.setTag("DAY");
                    kt7Var.setFormatter(new pm0(currentTimeMillis, calendar, i13, (byte) 0));
                    qm0 qm0Var = new qm0(kiVar, wm0Var, xm0Var, i15, i16, kt7Var);
                    kt7Var.setOnValueChangedListener(qm0Var);
                    wm0Var.setMinValue(0);
                    wm0Var.setMaxValue(23);
                    linearLayout.addView(wm0Var, rwe.l(0.2f, 0, lq7.s4));
                    wm0Var.setFormatter(new wz((byte) 29));
                    wm0Var.setOnValueChangedListener(qm0Var);
                    xm0Var.setMinValue(0);
                    xm0Var.setMaxValue(11);
                    xm0Var.setValue(0);
                    xm0Var.setFormatter(new rm0((byte) 0));
                    linearLayout.addView(xm0Var, rwe.l(0.3f, 0, lq7.s4));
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
                        kt7Var.setValue(timeInMillis);
                        kt7Var.getValue();
                        qm0Var.e(kt7Var, kt7Var.getValue());
                        wm0Var.getValue();
                        qm0Var.e(wm0Var, wm0Var.getValue());
                    }
                    xbVar.setPadding(hl.M(34.0f), 0, hl.M(34.0f), 0);
                    xbVar.setGravity(17);
                    xbVar.setTextColor(gjVar.g);
                    xbVar.setTextSize(1, 14.0f);
                    xbVar.setTypeface(hl.o());
                    xbVar.setBackground(prb.e(gjVar.h, 8.0f));
                    xbVar.setText(xd6.M0(2131753528, "BoostingConfirm"));
                    kiVar.addView(xbVar, rwe.t(-1, 48, 83, 16, 15, 16, 16));
                    xbVar.setOnClickListener(new xf(calendar, kt7Var, wm0Var, xm0Var, sn0Var, pddVar));
                    nx0 nx0Var = (nx0) pddVar.b;
                    nx0Var.O = kiVar;
                    nx0Var.show();
                    nx0Var.t0(i11);
                    nx0Var.K(i11);
                    hl.m3(nx0Var, fn2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof oa) {
                    vz6 vz6Var4 = ao0Var.m2;
                    if (vz6Var4 != null) {
                        ((l6a) vz6Var4.b).d1(2, ao0Var.X1);
                        ((dn0) vz6Var4.c).l1.F(1);
                        break;
                    }
                } else if (view instanceof wya) {
                    TL_stars.TL_starsGiveawayOption option = ((wya) view).getOption();
                    if (option != null) {
                        ao0Var.k2 = option.stars;
                        ao0Var.g1(true, true);
                        ao0Var.f1(true);
                        ao0Var.X0();
                        break;
                    }
                } else if (view instanceof r2b) {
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
                df2 df2Var = (df2) this.c;
                jdc jdcVar = jr0Var.U1;
                if (jdcVar != null && (G = jdcVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof r8c) {
                        df2Var.a(((r8c) obj).a);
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
                nsb nsbVar = ph1Var.b;
                ve7 ve7Var = ef7.s1(i17).F3;
                if (ve7Var != null) {
                    ArrayList arrayList2 = ve7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((ue7) arrayList2.get(i)).c;
                        yh1Var.f = i2;
                        yh1Var.d1(true);
                        yh1Var.g1(true);
                        yh1Var.h1();
                        if (view.getLeft() >= hl.M(24.0f) + nsbVar.getPaddingLeft()) {
                            nsbVar.z0(-((hl.M(48.0f) + nsbVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (nsbVar.getMeasuredWidth() - nsbVar.getPaddingRight()) - hl.M(24.0f)) {
                            nsbVar.z0(jl9.f(48.0f, nsbVar.getMeasuredWidth() - nsbVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                yh1Var.f = i2;
                yh1Var.d1(true);
                yh1Var.g1(true);
                yh1Var.h1();
                if (view.getLeft() >= hl.M(24.0f) + nsbVar.getPaddingLeft()) {
                }
                break;
            case 7:
                cv1 cv1Var = (cv1) this.b;
                TLObject tLObject = (TLObject) ((j87) this.c).c.get(i);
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
                trb trbVar3 = (trb) this.c;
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
                                    d82 d82Var = new d82(1, s12Var, trbVar3, s12Var.getContext());
                                    s12Var.N1 = d82Var;
                                    s12Var.B1(d82Var);
                                }
                                s12Var.B1(s12Var.d2);
                            }
                        } else if (intValue == 17) {
                            if (s12Var.q2 == null && (eVar2 instanceof cv1)) {
                                TLRPC.User i18 = ((cv1) eVar2).i();
                                if (s12.c1(i18)) {
                                    m42 m42Var = new m42(s12Var, s12Var.getContext(), s12Var.G3, i18, trbVar3);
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
                                    hl.X(s12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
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
                                    hl.X(s12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                s12Var.n1(true);
                            }
                        } else if (intValue == 5) {
                            if (s12Var.N3 || !s12Var.G0()) {
                                if (s12Var.N3 && s12Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    hl.X(s12Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    s12Var.m1();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((s12Var.N3 || !s12Var.G0()) && hl.I1(eVar2)) {
                                if (s12Var.N3) {
                                    if (s12Var.i2 == null) {
                                        x42 x42Var = new x42(s12Var, s12Var.getContext(), trbVar3, (s12Var.B1 || s12Var.O3) ? false : true);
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
                                    d82 d82Var2 = new d82(6, s12Var, trbVar3, s12Var.getContext());
                                    s12Var.N1 = d82Var2;
                                    s12Var.B1(d82Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (s12Var.L3 || !s12Var.G0()) {
                                if (s12Var.L3) {
                                    s12Var.D1(true, null);
                                } else {
                                    d82 d82Var3 = new d82(9, s12Var, trbVar3, s12Var.getContext());
                                    s12Var.N1 = d82Var3;
                                    s12Var.B1(d82Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (s12Var.m2 == null) {
                                m72 m72Var = new m72(s12Var, s12Var.J0, s12Var.getContext());
                                s12Var.m2 = m72Var;
                                k12VarArr[7] = m72Var;
                                m72Var.setupBlurredSearchField(s12Var.E4);
                            }
                            s12Var.B1(s12Var.m2);
                        } else if (intValue == 12) {
                            if (s12Var.M3 || !s12Var.G0()) {
                                if (s12Var.M3) {
                                    if (s12Var.h2 == null) {
                                        h72 h72Var = new h72(s12Var, s12Var.getContext(), true, trbVar3, null);
                                        s12Var.h2 = h72Var;
                                        k12VarArr[1] = h72Var;
                                        h72Var.setDelegate(new a02(s12Var, (byte) 13));
                                    }
                                    s12Var.B1(s12Var.h2);
                                } else {
                                    d82 d82Var4 = new d82(9, s12Var, trbVar3, s12Var.getContext());
                                    s12Var.N1 = d82Var4;
                                    s12Var.B1(d82Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (s12Var.o2 == null) {
                                a42 a42Var = new a42(s12Var, s12Var.getContext(), trbVar3, true);
                                s12Var.o2 = a42Var;
                                k12VarArr[8] = a42Var;
                                a42Var.setDelegate(s12Var.X3);
                            }
                            s12Var.B1(s12Var.o2);
                        } else if (intValue == 14) {
                            if (s12Var.n2 == null) {
                                a42 a42Var2 = new a42(s12Var, s12Var.getContext(), trbVar3, false);
                                s12Var.n2 = a42Var2;
                                k12VarArr[9] = a42Var2;
                                a42Var2.setDelegate(s12Var.X3);
                            }
                            s12Var.B1(s12Var.n2);
                        } else if (intValue == 16) {
                            c82 c82Var = s12Var.p2;
                            if (c82Var == null) {
                                c82Var = new c82(s12Var.G3, s12Var, trbVar3, s12Var.getContext());
                                s12Var.p2 = c82Var;
                                k12VarArr[10] = c82Var;
                            }
                            s12Var.B1(c82Var);
                        } else if (view.getTag() instanceof Integer) {
                            s12Var.W3.H0(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, s12Var.b1(), false, 0L);
                        }
                    } else if (view instanceof l12) {
                        l12 l12Var = (l12) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = l12Var.c;
                        if (tL_attachMenuBot == null) {
                            s12Var.W3.E0(l12Var.b);
                            s12Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            t1d.a(s12Var.getContext(), new ux1((Object) s12Var, (Object) l12Var, (byte) (c == true ? 1 : 0)), null);
                        } else {
                            s12Var.y1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = hl.M(70.0f);
                    int i19 = left - M;
                    if (i19 < 0) {
                        r02Var.z0(i19, 0, null);
                        break;
                    } else {
                        int i20 = right + M;
                        if (i20 > r02Var.getMeasuredWidth()) {
                            r02Var.z0(i20 - r02Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                g32 g32Var = (g32) this.b;
                trb trbVar4 = (trb) this.c;
                a32 a32Var = g32Var.F;
                xa9 adapter = g32Var.s.getAdapter();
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
                        if (O instanceof tv2) {
                            tv2 tv2Var2 = (tv2) O;
                            TLRPC.User user = tv2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = tv2Var2.i;
                                str4 = tv2Var2.j;
                            }
                            tv2Var = tv2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            tv2 tv2Var3 = new tv2();
                            String str7 = user2.first_name;
                            tv2Var3.i = str7;
                            String str8 = user2.last_name;
                            tv2Var3.j = str8;
                            tv2Var3.e.add(user2.phone);
                            tv2Var3.m = user2;
                            tv2Var = tv2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        wa8 wa8Var = new wa8(g32Var.b.Z1, tv2Var, null, null, null, null, str, str2, trbVar4);
                        wa8Var.E1 = new s22(g32Var);
                        wa8Var.show();
                        break;
                    } else {
                        g32Var.P((f32) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((zd2) this.b).i0((Context) this.c, view, i);
                break;
            case 11:
                md3 md3Var = (md3) this.b;
                e eVar3 = (e) this.c;
                xe2 xe2Var = (xe2) md3Var.c.d.get(i);
                wrb i21 = xe2Var.a.i(md3Var.r);
                atb atbVar = xe2Var.a.c;
                if (atbVar == null) {
                    str5 = null;
                } else {
                    str5 = atbVar.b;
                    if (str5 == null) {
                        str5 = atbVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    atb atbVar2 = xe2Var.a.c;
                    if (atbVar2 != null && (str6 = atbVar2.b) == null) {
                        str6 = atbVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i21 == null) {
                            TLRPC.TL_theme tL_theme = ((pz3) xe2Var.a.f.get(md3Var.r)).b;
                            wrb O0 = xrb.O0(xrb.q0(tL_theme.settings.get(((pz3) xe2Var.a.f.get(md3Var.r)).d)));
                            if (O0 != null) {
                                vrb vrbVar = (vrb) O0.d0.get(tL_theme.id);
                                if (vrbVar == null) {
                                    vrbVar = O0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = vrbVar.a;
                                O0.u(i3);
                            }
                            i21 = O0;
                        }
                        xrb.I1(i21, false, i3, view);
                        md3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = md3Var.c.d.size();
                            we2Var = md3Var.c;
                            if (i4 < size) {
                                we2Var.E(md3Var.h);
                                for (int i22 = 0; i22 < md3Var.a.getChildCount(); i22++) {
                                    xub xubVar = (xub) md3Var.a.getChildAt(i22);
                                    if (xubVar != view && (qbbVar = xubVar.K) != null) {
                                        hl.r(qbbVar);
                                        xubVar.K.run();
                                    }
                                }
                                ((xub) view).e();
                                if (i21 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((md3Var.n == 1 || i21.o()) ? "lastDarkTheme" : "lastDayTheme", i21.k());
                                    edit.commit();
                                }
                                xrb.K1(eVar3);
                                break;
                            } else {
                                ((xe2) we2Var.d.get(i4)).d = i4 == md3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((pz3) xe2Var.a.f.get(md3Var.r)).e;
                if (i21 == null) {
                }
                xrb.I1(i21, false, i3, view);
                md3Var.h = i;
                i4 = 0;
                while (true) {
                    size = md3Var.c.d.size();
                    we2Var = md3Var.c;
                    if (i4 < size) {
                    }
                    ((xe2) we2Var.d.get(i4)).d = i4 == md3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((ev3) this.b).c0((Context) this.c, i);
                break;
            case 13:
                ((te5) this.b).o0((Context) this.c, view, i);
                break;
            case 14:
                fy5 fy5Var = (fy5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                by5 by5Var = fy5Var.p1;
                ArrayList arrayList3 = fy5Var.s1;
                if (!fy5Var.A1 && arrayList3.get(i) != fy5Var.w1) {
                    fy5Var.w1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof df5;
                    if (z4) {
                        ((df5) view).c(true, true);
                    } else if (view instanceof gia) {
                        ((gia) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = by5Var.getChildCount();
                    for (int i23 = 0; i23 < childCount; i23++) {
                        View childAt2 = by5Var.getChildAt(i23);
                        if (childAt2 != view) {
                            if (z4) {
                                ((df5) childAt2).c(false, true);
                            } else if (view instanceof gia) {
                                ((gia) childAt2).b(false, true);
                            }
                        }
                    }
                    if (fy5Var.v1 != 0) {
                        fy5Var.H0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                lm6 lm6Var = (lm6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = lm6Var.l0;
                if (i == lm6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(lm6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        ef7.s1(wec.t0).i4(user3, false, false);
                        lm6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == lm6Var.y) {
                    c86 c86Var = new c86(0, lm6Var.n);
                    c86Var.T = lm6Var.t0;
                    lm6Var.presentFragment(c86Var);
                    break;
                } else {
                    int i24 = lm6Var.E;
                    if (i < i24 || i >= lm6Var.F) {
                        int i25 = lm6Var.I;
                        if (i < i25 || i >= lm6Var.J) {
                            if (i == lm6Var.O) {
                                if (!lm6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(lm6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = xd6.M0(2131751532, null);
                                    alertDialog$Builder2.a.U = xd6.M0(2131751533, null);
                                    alertDialog$Builder2.j(xd6.M0(2131751555, null), new zl6(lm6Var));
                                    alertDialog$Builder2.g(xd6.M0(2131752562, null), null);
                                    lm6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i26 = lm6Var.V;
                                if (i >= i26 && i < lm6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) lm6Var.n0.get(i - i26);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        lm6Var.getMessagesController().i4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    lm6 lm6Var2 = new lm6(lm6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    lm6Var2.l0(lm6Var.d, null);
                                    lm6Var.presentFragment(lm6Var2);
                                    break;
                                }
                            }
                        } else {
                            ev5 ev5Var = new ev5(context2, (TLRPC.TL_chatInviteExported) lm6Var.k0.get(i - i25), lm6Var.d, hashMap, lm6Var, lm6Var.n, false, lm6Var.h);
                            lm6Var.m0 = ev5Var;
                            ev5Var.show();
                            break;
                        }
                    } else {
                        ev5 ev5Var2 = new ev5(context2, (TLRPC.TL_chatInviteExported) lm6Var.j0.get(i - i24), lm6Var.d, hashMap, lm6Var, lm6Var.n, false, lm6Var.h);
                        lm6Var.m0 = ev5Var2;
                        ev5Var2.e2 = lm6Var.q0;
                        ev5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((dt7) this.b).d0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).B0((Context) this.c, view, i);
                break;
            case 20:
                x89 x89Var = (x89) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = x89Var.S1;
                if (view instanceof w6a) {
                    w6a w6aVar = (w6a) view;
                    if (w6aVar.getBoost().cooldown_until_date > 0) {
                        new e31(x89Var.c, x89Var.J0).G(R.raw.chats_infotip, 5, hl.T2(xd6.G(on0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(w6aVar.getBoost())) {
                            arrayList4.remove(w6aVar.getBoost());
                        } else {
                            arrayList4.add(w6aVar.getBoost());
                        }
                        w6aVar.c(arrayList4.contains(w6aVar.getBoost()), true);
                        x89Var.Z0(true);
                        x89Var.W1.a(arrayList4, chat2);
                        break;
                    }
                }
                break;
            case 21:
                c(i, view);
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
