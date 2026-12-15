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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements rf9 {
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
        g87 g87Var = (g87) this.b;
        d87 d87Var = (d87) this.c;
        if (i == 0) {
            g87Var.getClass();
            return;
        }
        w77 adapter = g87Var.getAdapter();
        if (adapter.x0 == null || adapter.i0) {
            int i2 = i - 1;
            Object J = g87Var.getAdapter().J(i2);
            int i3 = g87Var.getAdapter().Y;
            int i4 = g87Var.getAdapter().Z;
            if (g87Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = g87Var.getAdapter().m0;
                if (chat == null && g87Var.getAdapter().H0 != null) {
                    chat = g87Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(g87Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + bf2.K(chat, false);
                } else {
                    str = "";
                }
                d87Var.J(i3, i4, o40.l(sb, str, " "), false);
                return;
            }
            if (g87Var.getAdapter().G != null && i2 == 0) {
                d87Var.J(i3, i4, o40.l(new StringBuilder(), g87Var.getAdapter().G, " "), false);
                return;
            }
            if (J instanceof TLRPC.TL_document) {
                if (view instanceof rcb) {
                    ((rcb) view).getSendAnimationData();
                }
                TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                d87Var.F(tL_document, ab7.U(tL_document), g87Var.getAdapter().L(i2));
            } else if (J instanceof TLRPC.Chat) {
                String K = bf2.K((TLRPC.Chat) J, false);
                if (K != null) {
                    d87Var.J(i3, i4, io4.x("@", K, " "), false);
                }
            } else if (J instanceof TLRPC.User) {
                TLRPC.User user = (TLRPC.User) J;
                if (rlc.p(user) != null) {
                    d87Var.J(i3, i4, "@" + rlc.p(user) + " ", false);
                } else {
                    SpannableString spannableString = new SpannableString(io4.o(rlc.k(user, false), " "));
                    spannableString.setSpan(new nic(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                    d87Var.J(i3, i4, spannableString, false);
                }
            } else if (J instanceof String) {
                d87Var.J(i3, i4, J + " ", false);
            } else if (J instanceof ly6) {
                String str2 = ((ly6) J).a;
                d87Var.L(str2);
                if (str2 != null) {
                    try {
                    } catch (Exception unused) {
                        d87Var.J(i3, i4, str2, true);
                    }
                    if (str2.startsWith("animated_")) {
                        try {
                            fontMetricsInt = d87Var.x();
                        } catch (Exception e) {
                            bg4.g(e, false);
                            fontMetricsInt = null;
                        }
                        long parseLong = Long.parseLong(str2.substring(9));
                        TLRPC.Document e2 = qm.e(dlc.t0, parseLong);
                        SpannableString spannableString2 = new SpannableString(ab7.U(e2));
                        spannableString2.setSpan(e2 != null ? new bn(e2, fontMetricsInt) : new bn(parseLong, fontMetricsInt), 0, spannableString2.length(), 33);
                        d87Var.J(i3, i4, spannableString2, false);
                        g87Var.o(false);
                    }
                }
                d87Var.J(i3, i4, str2, true);
                g87Var.o(false);
            }
            if (J instanceof TLRPC.BotInlineResult) {
                TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                if ((!botInlineResult.type.equals("photo") || (botInlineResult.photo == null && botInlineResult.content == null)) && ((!botInlineResult.type.equals("gif") || (botInlineResult.document == null && botInlineResult.content == null)) && (!botInlineResult.type.equals(MediaStreamTrack.VIDEO_TRACK_KIND) || botInlineResult.document == null))) {
                    d87Var.f(botInlineResult, true, 0);
                    return;
                }
                ArrayList arrayList = new ArrayList(g87Var.getAdapter().S);
                g87Var.R = arrayList;
                PhotoViewer.r0().T1(null, g87Var.h, g87Var.a);
                PhotoViewer.r0().o1(arrayList, g87Var.getAdapter().M(i2), 3, false, g87Var.S, null);
            }
        }
    }

    private final void b(int i, View view) {
        pr8 pr8Var = (pr8) this.b;
        Context context = (Context) this.c;
        HashSet hashSet = pr8Var.q1;
        lr8 lr8Var = pr8Var.i1;
        if (bm.F1(context)) {
            ArrayList arrayList = pr8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof wub) {
                    int S = lr8Var.S(i) - 1;
                    int Q = lr8Var.Q(i) - 1;
                    if (Q <= 0 || S < 0) {
                        return;
                    }
                    or8 or8Var = (or8) pr8Var.s1.get(S);
                    if (Q != or8Var.b() || hashSet.contains(or8Var)) {
                        return;
                    }
                    if (or8Var.e && or8Var.f < or8Var.b.size()) {
                        int min = Math.min(or8Var.f + 50, or8Var.b.size());
                        or8Var.f = min;
                        if (min == or8Var.b.size()) {
                            or8Var.e = false;
                        }
                        pr8Var.y0(null);
                        lr8Var.X(true);
                        return;
                    }
                    hashSet.add(or8Var);
                    TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                    tL_messages_getPollVotes.peer = pr8Var.p1;
                    tL_messages_getPollVotes.id = pr8Var.n1.f1();
                    tL_messages_getPollVotes.limit = 50;
                    int i3 = tL_messages_getPollVotes.flags;
                    tL_messages_getPollVotes.option = or8Var.d;
                    tL_messages_getPollVotes.flags = i3 | 3;
                    tL_messages_getPollVotes.offset = or8Var.c;
                    ConnectionsManager.getInstance(pr8Var.a).sendRequest(tL_messages_getPollVotes, new cs7(pr8Var, or8Var, (byte) 8));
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
                    pr8Var.dismiss();
                    e S2 = LaunchActivity.S();
                    if (S2 != null) {
                        ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                        if (S2 instanceof gw1) {
                            if (pollVotesAlert$UserCell.h != null) {
                                TLRPC.User h = ((gw1) S2).h();
                                pr8Var.h1.getChildAt(0);
                                if (h != null && h.id == pollVotesAlert$UserCell.h.id) {
                                    i2 = 1;
                                }
                                profileActivity.J3(i2);
                            } else {
                                TLRPC.Chat chat = ((gw1) S2).e;
                                if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                    i2 = 1;
                                }
                                profileActivity.J3(i2);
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
        xca xcaVar = (xca) this.b;
        nmb nmbVar = (nmb) this.c;
        e eVar = nmbVar.f;
        tca tcaVar = xcaVar.x;
        gca gcaVar = xcaVar.r;
        if (i < 0 || i >= tcaVar.c.size()) {
            return;
        }
        qca qcaVar = (qca) tcaVar.c.get(i);
        TL_stories.StoryView storyView = qcaVar.b;
        TL_stories.StoryReaction storyReaction = qcaVar.c;
        if (storyView instanceof TL_stories.TL_storyView) {
            nmbVar.L(ProfileActivity.b3(storyView.user_id));
            return;
        }
        if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
            eVar.createOverlayStoryViewer().J(xcaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) qcaVar.b).story, jgb.a(gcaVar));
            return;
        }
        if (storyReaction instanceof TL_stories.TL_storyReaction) {
            nmbVar.L(ProfileActivity.b3(si3.n(storyReaction.peer_id)));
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
            long n = si3.n(message.peer_id);
            if (n >= 0) {
                bundle.putLong("user_id", n);
            } else {
                bundle.putLong("chat_id", -n);
            }
            bundle.putInt("message_id", message.id);
            nmbVar.L(new gw1(bundle));
            return;
        }
        ArrayList arrayList = new ArrayList();
        wca wcaVar = xcaVar.F;
        int i2 = 0;
        int i3 = -1;
        if (wcaVar != null) {
            int size = wcaVar.i.size();
            while (i2 < xcaVar.F.i.size()) {
                TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) xcaVar.F.i.get(i2);
                if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                    storyItem.dialogId = si3.n(tL_storyReactionPublicRepost.peer_id);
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
            xcaVar.H = null;
            eVar.createOverlayStoryViewer().J(xcaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, jgb.a(gcaVar));
            return;
        }
        xcaVar.H = new wfb(xcaVar.w, arrayList);
        xcaVar.I = i2;
        wca wcaVar2 = xcaVar.F;
        nmb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
        Context context = xcaVar.getContext();
        wfb wfbVar = xcaVar.H;
        jgb a = jgb.a(gcaVar);
        a.e = new tn9(wcaVar2, (byte) 27);
        createOverlayStoryViewer.G(context, i3, wfbVar, a);
    }

    private final void e(int i, View view) {
        hec hecVar = (hec) this.b;
        yxb yxbVar = (yxb) this.c;
        gic G = hecVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = hecVar.T1;
                if (charSequence == null || hecVar.S1) {
                    return;
                }
                bm.g(charSequence);
                return;
            }
            if (i2 == 2) {
                if (dlc.h(hecVar.a).p()) {
                    lj7.s1(hecVar.a).l4.L(0L, !r4.B(0L));
                    hecVar.dismiss();
                } else if (LaunchActivity.S() != null) {
                    new rt8(13, yxbVar, hecVar.getContext()).show();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0377 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0815  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x082a  */
    @Override // rf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(int i, View view) {
        u37 u37Var;
        gic G;
        int i2;
        Object O;
        yx2 yx2Var;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        int i4;
        int size;
        tg2 tg2Var;
        cub cubVar;
        byte b = 15;
        String str6 = null;
        switch (this.a) {
            case 0:
                s0 s0Var = (s0) this.b;
                yxb yxbVar = (yxb) this.c;
                gic G2 = s0Var.e2.G(i - 1);
                if (G2 != null && G2.d == 1) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yxbVar, s0Var.getContext());
                    alertDialog$Builder.a.S = hi6.M0(2131754995, null);
                    alertDialog$Builder.a.U = hi6.M0(2131754994, null);
                    alertDialog$Builder.g(hi6.M0(2131752564, null), null);
                    alertDialog$Builder.j(hi6.M0(2131751557, null), new m0(s0Var, (byte) 0));
                    alertDialog$Builder.c(-1);
                    alertDialog$Builder.o();
                    break;
                }
                break;
            case 1:
                jp0 jp0Var = (jp0) this.b;
                e eVar = (e) this.c;
                ArrayList arrayList = jp0Var.U1;
                if (view instanceof pqb) {
                    pqb pqbVar = (pqb) view;
                    int type = pqbVar.getType();
                    boolean z = pqbVar.e.h;
                    boolean z2 = !z;
                    pqbVar.setChecked(z2);
                    int i5 = pqb.M;
                    if (type == 0) {
                        jp0Var.o2 = z2;
                        jp0Var.a1(false, false);
                    } else if (type == 1) {
                        pqbVar.setDivider(z2);
                        jp0Var.n2 = z2;
                        jp0Var.a1(false, false);
                        tn0 tn0Var = jp0Var.X1;
                        int i6 = 0;
                        while (true) {
                            if (i6 < tn0Var.e.size()) {
                                sn0 sn0Var = (sn0) tn0Var.e.get(i6);
                                if (sn0Var.a == 15) {
                                    byte b2 = sn0Var.l;
                                    int i7 = pqb.M;
                                    if (b2 == 1) {
                                        int i8 = i6 + 1;
                                        if (z) {
                                            tn0Var.s(i8);
                                        } else {
                                            tn0Var.i(i8);
                                        }
                                    }
                                }
                                i6++;
                            }
                        }
                        jp0Var.X1.G();
                        boolean z3 = jp0Var.n2;
                        ap0 ap0Var = jp0Var.p2;
                        if (z3) {
                            bm.r(ap0Var);
                        } else {
                            bm.g3(ap0Var, 250L);
                        }
                    }
                }
                if (view instanceof qg0) {
                    if (view instanceof yo0) {
                        int selectedType = ((yo0) view).getSelectedType();
                        int i9 = yo0.w;
                        if (selectedType == 2) {
                            if (jp0Var.Y1 == selectedType) {
                                u37 u37Var2 = jp0Var.i2;
                                if (u37Var2 != null) {
                                    ((rba) u37Var2.b).X0(1, arrayList);
                                    ((mo0) u37Var2.c).h1.E(1);
                                    break;
                                }
                            }
                        } else if (selectedType != 3) {
                            if (selectedType == 1) {
                                u37 u37Var3 = jp0Var.i2;
                                if (u37Var3 != null) {
                                    ((rba) u37Var3.b).X0(1, arrayList);
                                    ((mo0) u37Var3.c).h1.E(1);
                                }
                            } else {
                                jp0Var.Z1 = selectedType;
                                jp0Var.a1(true, true);
                                jp0Var.Z0(true);
                                jp0Var.R0();
                            }
                        }
                        jp0Var.Y1 = selectedType;
                        jp0Var.a1(true, true);
                        jp0Var.Z0(true);
                        jp0Var.R0();
                    } else {
                        qg0 qg0Var = (qg0) view;
                        dg9 dg9Var = jp0Var.j1;
                        if (qg0Var.b()) {
                            for (int i10 = 0; i10 < dg9Var.getChildCount(); i10++) {
                                View childAt = dg9Var.getChildAt(i10);
                                if (childAt.getClass().isInstance(qg0Var)) {
                                    ((qg0) childAt).c(childAt == qg0Var, true);
                                }
                            }
                        }
                    }
                }
                if (view instanceof y68) {
                    int selectedType2 = ((y68) view).getSelectedType();
                    if (jp0Var.a2 == selectedType2 && (u37Var = jp0Var.i2) != null) {
                        ((rba) u37Var.b).X0(3, jp0Var.V1);
                        ((mo0) u37Var.c).h1.E(1);
                    }
                    jp0Var.a2 = selectedType2;
                    jp0Var.a1(false, false);
                    break;
                } else if (view instanceof cv3) {
                    jp0Var.c2 = ((TLRPC.TL_premiumGiftCodeOption) ((cv3) view).getGifCode()).months;
                    jp0Var.a1(false, false);
                    jp0Var.X1.G();
                    break;
                } else if (view instanceof zb3) {
                    Context context = eVar.getContext();
                    long j = jp0Var.d2;
                    bp0 bp0Var = new bp0(jp0Var);
                    yxb yxbVar2 = jp0Var.H0;
                    ak akVar = new ak(yxbVar2);
                    int i11 = akVar.b;
                    akd akdVar = new akd(context, yxbVar2);
                    ((vy0) akdVar.a).u0 = false;
                    oy7 oy7Var = new oy7(context, yxbVar2);
                    int i12 = akVar.a;
                    oy7Var.setTextColor(i12);
                    oy7Var.setTextOffset(bm.M(10.0f));
                    oy7Var.setItemCount(5);
                    fo0 fo0Var = new fo0(context, yxbVar2);
                    fo0Var.setWrapSelectorWheel(true);
                    fo0Var.setAllItemsCount(24);
                    fo0Var.setItemCount(5);
                    fo0Var.setTextColor(i12);
                    fo0Var.setTextOffset(-bm.M(10.0f));
                    fo0Var.setTag("HOUR");
                    go0 go0Var = new go0(context, yxbVar2);
                    go0Var.setWrapSelectorWheel(true);
                    go0Var.setAllItemsCount(60);
                    go0Var.setItemCount(5);
                    go0Var.setTextColor(i12);
                    go0Var.setTextOffset(-bm.M(34.0f));
                    ej ejVar = new ej(context, akVar, oy7Var, fo0Var, go0Var);
                    ejVar.setOrientation(1);
                    FrameLayout frameLayout = new FrameLayout(context);
                    ejVar.addView(frameLayout, h3f.t(-1, -2, 51, 22, 0, 0, 4));
                    TextView textView = new TextView(context);
                    textView.setText(hi6.M0(2131753274, "BoostingSelectDateTime"));
                    textView.setTextColor(i12);
                    zu2.r(textView, 1, 20.0f);
                    frameLayout.addView(textView, h3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                    textView.setOnTouchListener(new s8((byte) 16));
                    LinearLayout linearLayout = new LinearLayout(context);
                    linearLayout.setOrientation(0);
                    linearLayout.setWeightSum(1.0f);
                    ejVar.addView(linearLayout, h3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                    long currentTimeMillis = System.currentTimeMillis();
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(currentTimeMillis);
                    int i13 = calendar.get(1);
                    ac acVar = new ac(context, (byte) 12);
                    long f = lj7.s1(dlc.t0).n4.H0.f() * 1000;
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(f);
                    int i14 = calendar2.get(6);
                    calendar2.setTimeInMillis(System.currentTimeMillis());
                    calendar2.add(14, (int) f);
                    int i15 = calendar2.get(11);
                    int i16 = calendar.get(12);
                    linearLayout.addView(oy7Var, h3f.l(0.5f, 0, rv7.s4));
                    oy7Var.setMinValue(0);
                    oy7Var.setMaxValue(i14 - 1);
                    oy7Var.setWrapSelectorWheel(false);
                    oy7Var.setTag("DAY");
                    oy7Var.setFormatter(new yn0(currentTimeMillis, calendar, i13, (byte) 0));
                    zn0 zn0Var = new zn0(ejVar, fo0Var, go0Var, i15, i16, oy7Var);
                    fo0 fo0Var2 = fo0Var;
                    oy7Var.setOnValueChangedListener(zn0Var);
                    fo0Var2.setMinValue(0);
                    fo0Var2.setMaxValue(23);
                    linearLayout.addView(fo0Var2, h3f.l(0.2f, 0, rv7.s4));
                    fo0Var2.setFormatter(new g10((byte) 29));
                    fo0Var2.setOnValueChangedListener(zn0Var);
                    go0Var.setMinValue(0);
                    go0Var.setMaxValue(11);
                    go0Var.setValue(0);
                    go0Var.setFormatter(new ao0((byte) 0));
                    linearLayout.addView(go0Var, h3f.l(0.3f, 0, rv7.s4));
                    go0Var.setOnValueChangedListener(zn0Var);
                    if (j > 0) {
                        calendar.setTimeInMillis(System.currentTimeMillis());
                        calendar.set(12, 0);
                        calendar.set(13, 0);
                        calendar.set(14, 0);
                        calendar.set(11, 0);
                        int timeInMillis = (int) ((j - calendar.getTimeInMillis()) / 86400000);
                        calendar.setTimeInMillis(j);
                        go0Var.setValue(calendar.get(12) / 5);
                        int i17 = calendar.get(11);
                        fo0Var2 = fo0Var2;
                        fo0Var2.setValue(i17);
                        oy7Var.setValue(timeInMillis);
                        oy7Var.getValue();
                        zn0Var.k(oy7Var, oy7Var.getValue());
                        fo0Var2.getValue();
                        zn0Var.k(fo0Var2, fo0Var2.getValue());
                    }
                    acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                    acVar.setGravity(17);
                    acVar.setTextColor(akVar.g);
                    acVar.setTextSize(1, 14.0f);
                    acVar.setTypeface(bm.o());
                    acVar.setBackground(uxb.e(akVar.h, 8.0f));
                    acVar.setText(hi6.M0(2131753530, "BoostingConfirm"));
                    ejVar.addView(acVar, h3f.t(-1, 48, 83, 16, 15, 16, 16));
                    acVar.setOnClickListener(new rg(calendar, oy7Var, fo0Var2, go0Var, bp0Var, akdVar));
                    vy0 vy0Var = (vy0) akdVar.a;
                    vy0Var.N = ejVar;
                    vy0Var.show();
                    vy0Var.o0(i11);
                    vy0Var.H(i11);
                    bm.o3(vy0Var, hp2.h(i11) > 0.699999988079071d);
                    break;
                } else if (view instanceof ra) {
                    u37 u37Var4 = jp0Var.i2;
                    if (u37Var4 != null) {
                        ((rba) u37Var4.b).X0(2, jp0Var.T1);
                        ((mo0) u37Var4.c).h1.E(1);
                        break;
                    }
                } else if (view instanceof w4b) {
                    TL_stars.TL_starsGiveawayOption option = ((w4b) view).getOption();
                    if (option != null) {
                        jp0Var.g2 = option.stars;
                        jp0Var.a1(true, true);
                        jp0Var.Z0(true);
                        jp0Var.R0();
                        break;
                    }
                } else if (view instanceof r8b) {
                    jp0Var.b2 = true;
                    jp0Var.a1(true, true);
                    break;
                }
                break;
            case 2:
                ((up0) this.b).F0((Context) this.c, view, i);
                break;
            case 3:
                ss0 ss0Var = (ss0) this.b;
                ah2 ah2Var = (ah2) this.c;
                rjc rjcVar = ss0Var.Q1;
                if (rjcVar != null && (G = rjcVar.G(i - 1)) != null) {
                    Object obj = G.H;
                    if (obj instanceof zec) {
                        ah2Var.a(((zec) obj).a);
                        ss0Var.dismiss();
                        break;
                    }
                }
                break;
            case 4:
                ((zh1) this.b).F0((Context) this.c, i);
                break;
            case 5:
                ((ij1) this.b).X0((TLRPC.ChatFull) this.c, view, i);
                break;
            case 6:
                vi1 vi1Var = (vi1) this.b;
                zi1 zi1Var = (zi1) this.c;
                ij1 ij1Var = vi1Var.c;
                int i18 = zi1Var.d;
                syb sybVar = zi1Var.b;
                bj7 bj7Var = lj7.s1(i18).H3;
                if (bj7Var != null) {
                    ArrayList arrayList2 = bj7Var.c;
                    if (i >= 0 && i < arrayList2.size()) {
                        i2 = ((aj7) arrayList2.get(i)).c;
                        ij1Var.f = i2;
                        ij1Var.f1(true);
                        ij1Var.i1(true);
                        ij1Var.j1();
                        if (view.getLeft() >= bm.M(24.0f) + sybVar.getPaddingLeft()) {
                            sybVar.B0(-((bm.M(48.0f) + sybVar.getPaddingLeft()) - view.getLeft()), 0, null);
                            break;
                        } else if (view.getWidth() + view.getLeft() > (sybVar.getMeasuredWidth() - sybVar.getPaddingRight()) - bm.M(24.0f)) {
                            sybVar.B0(ps9.f(48.0f, sybVar.getMeasuredWidth() - sybVar.getPaddingRight(), view.getWidth() + view.getLeft()), 0, null);
                            break;
                        }
                    }
                }
                i2 = 0;
                ij1Var.f = i2;
                ij1Var.f1(true);
                ij1Var.i1(true);
                ij1Var.j1();
                if (view.getLeft() >= bm.M(24.0f) + sybVar.getPaddingLeft()) {
                }
                break;
            case 7:
                gw1 gw1Var = (gw1) this.b;
                TLObject tLObject = (TLObject) ((lc7) this.c).c.get(i);
                if (tLObject != null) {
                    gw1Var.L5(true);
                    Bundle bundle = new Bundle();
                    if (tLObject instanceof TLRPC.User) {
                        bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                    } else if (tLObject instanceof TLRPC.Chat) {
                        bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                    }
                    gw1Var.presentFragment(new ProfileActivity(bundle, null));
                    break;
                }
                break;
            case 8:
                b32 b32Var = (b32) this.b;
                yxb yxbVar3 = (yxb) this.c;
                w12 w12Var = b32Var.C2;
                p22[] p22VarArr = b32Var.F1;
                e eVar2 = b32Var.k1;
                e Q = eVar2 == null ? LaunchActivity.Q() : eVar2;
                if (Q != null && Q.getParentActivity() != null) {
                    if (view instanceof r22) {
                        Activity parentActivity = Q.getParentActivity();
                        int intValue = view.getTag() instanceof Integer ? ((Integer) view.getTag()).intValue() : -1;
                        if (intValue == 1) {
                            if (b32Var.P2 || b32Var.Q2 || !b32Var.L()) {
                                if (!b32Var.P2 && !b32Var.Q2) {
                                    r92 r92Var = new r92(1, b32Var, yxbVar3, b32Var.getContext());
                                    b32Var.U0 = r92Var;
                                    b32Var.d1(r92Var);
                                }
                                b32Var.d1(b32Var.p1);
                            }
                        } else if (intValue == 17) {
                            if (b32Var.C1 == null && (eVar2 instanceof gw1)) {
                                TLRPC.User h = ((gw1) eVar2).h();
                                if (b32.z0(h)) {
                                    u52 u52Var = new u52(b32Var, b32Var.getContext(), b32Var.N2, h, yxbVar3);
                                    b32Var.C1 = u52Var;
                                    p22VarArr[11] = u52Var;
                                }
                            }
                            u52 u52Var2 = b32Var.C1;
                            if (u52Var2 != null) {
                                b32Var.d1(u52Var2);
                            }
                        } else if (intValue == 3) {
                            if (b32Var.R2 || !b32Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_AUDIO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_AUDIO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    bm.X(b32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                b32Var.J0(true);
                            }
                        } else if (intValue == 4) {
                            if (b32Var.O2 || !b32Var.L()) {
                                if (Build.VERSION.SDK_INT >= 33) {
                                    if (parentActivity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") != 0 || parentActivity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") != 0) {
                                        parentActivity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, 4);
                                        break;
                                    }
                                } else if (parentActivity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0) {
                                    bm.X(b32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, 4);
                                    break;
                                }
                                b32Var.L0(true);
                            }
                        } else if (intValue == 5) {
                            if (b32Var.U2 || !b32Var.L()) {
                                if (b32Var.U2 && b32Var.getContext().checkSelfPermission("android.permission.READ_CONTACTS") != 0) {
                                    bm.X(b32Var.getContext()).requestPermissions(new String[]{"android.permission.READ_CONTACTS"}, 5);
                                    break;
                                } else {
                                    b32Var.K0();
                                }
                            }
                        } else if (intValue == 6) {
                            if ((b32Var.U2 || !b32Var.L()) && bm.K1(eVar2)) {
                                if (b32Var.U2) {
                                    if (b32Var.u1 == null) {
                                        i62 i62Var = new i62(b32Var, b32Var.getContext(), yxbVar3, (b32Var.I0 || b32Var.V2) ? false : true);
                                        b32Var.u1 = i62Var;
                                        p22VarArr[5] = i62Var;
                                        g62 g62Var = b32Var.v4;
                                        if (g62Var != null) {
                                            i62Var.setDelegate(g62Var);
                                        } else {
                                            i62Var.setDelegate(new e12(b32Var, b));
                                        }
                                    }
                                    b32Var.d1(b32Var.u1);
                                } else {
                                    r92 r92Var2 = new r92(6, b32Var, yxbVar3, b32Var.getContext());
                                    b32Var.U0 = r92Var2;
                                    b32Var.d1(r92Var2);
                                }
                            }
                        } else if (intValue == 9) {
                            if (b32Var.S2 || !b32Var.L()) {
                                if (b32Var.S2) {
                                    b32Var.f1(true, null);
                                } else {
                                    r92 r92Var3 = new r92(9, b32Var, yxbVar3, b32Var.getContext());
                                    b32Var.U0 = r92Var3;
                                    b32Var.d1(r92Var3);
                                }
                            }
                        } else if (intValue == 11) {
                            if (b32Var.y1 == null) {
                                a92 a92Var = new a92(b32Var, b32Var.a, b32Var.getContext());
                                b32Var.y1 = a92Var;
                                p22VarArr[7] = a92Var;
                                a92Var.setupBlurredSearchField(b32Var.K4);
                            }
                            b32Var.d1(b32Var.y1);
                        } else if (intValue == 12) {
                            if (b32Var.T2 || !b32Var.L()) {
                                if (b32Var.T2) {
                                    if (b32Var.t1 == null) {
                                        v82 v82Var = new v82(b32Var, b32Var.getContext(), true, yxbVar3, null);
                                        b32Var.t1 = v82Var;
                                        p22VarArr[12] = v82Var;
                                        v82Var.setDelegate(new e12(b32Var, (byte) 16));
                                    }
                                    b32Var.d1(b32Var.t1);
                                } else {
                                    r92 r92Var4 = new r92(9, b32Var, yxbVar3, b32Var.getContext());
                                    b32Var.U0 = r92Var4;
                                    b32Var.d1(r92Var4);
                                }
                            }
                        } else if (intValue == 13) {
                            if (b32Var.A1 == null) {
                                i52 i52Var = new i52(b32Var, b32Var.getContext(), yxbVar3, true);
                                b32Var.A1 = i52Var;
                                p22VarArr[8] = i52Var;
                                i52Var.setDelegate(b32Var.e3);
                            }
                            b32Var.d1(b32Var.A1);
                        } else if (intValue == 14) {
                            if (b32Var.z1 == null) {
                                i52 i52Var2 = new i52(b32Var, b32Var.getContext(), yxbVar3, false);
                                b32Var.z1 = i52Var2;
                                p22VarArr[9] = i52Var2;
                                i52Var2.setDelegate(b32Var.e3);
                            }
                            b32Var.d1(b32Var.z1);
                        } else if (intValue == 16) {
                            q92 q92Var = b32Var.B1;
                            if (q92Var == null) {
                                q92Var = new q92(b32Var.N2, b32Var, yxbVar3, b32Var.getContext());
                                b32Var.B1 = q92Var;
                                p22VarArr[10] = q92Var;
                            }
                            b32Var.d1(q92Var);
                        } else if (view.getTag() instanceof Integer) {
                            b32Var.d3.C1(((Integer) view.getTag()).intValue(), true, true, 0, 0, 0L, b32Var.w0(), false, 0L);
                        }
                    } else if (view instanceof q22) {
                        q22 q22Var = (q22) view;
                        TLRPC.TL_attachMenuBot tL_attachMenuBot = q22Var.c;
                        if (tL_attachMenuBot == null) {
                            b32Var.d3.i1(q22Var.b);
                            b32Var.dismiss();
                        } else if (tL_attachMenuBot.inactive) {
                            f8d.a(b32Var.getContext(), new ux1((Object) b32Var, (Object) q22Var, (byte) 2), null);
                        } else {
                            b32Var.a1(tL_attachMenuBot.bot_id, null, false, true);
                        }
                    }
                    int left = view.getLeft();
                    int right = view.getRight();
                    int M = bm.M(70.0f);
                    int i19 = left - M;
                    if (i19 < 0) {
                        w12Var.B0(i19, 0, null);
                        break;
                    } else {
                        int i20 = right + M;
                        if (i20 > w12Var.getMeasuredWidth()) {
                            w12Var.B0(i20 - w12Var.getMeasuredWidth(), 0, null);
                            break;
                        }
                    }
                }
                break;
            case 9:
                o42 o42Var = (o42) this.b;
                yxb yxbVar4 = (yxb) this.c;
                i42 i42Var = o42Var.Q;
                ig9 adapter = o42Var.L.getAdapter();
                k42 k42Var = o42Var.R;
                if (adapter == k42Var) {
                    O = k42Var.E(i);
                } else {
                    int S = i42Var.S(i);
                    int Q2 = i42Var.Q(i);
                    if (Q2 >= 0 && S >= 0) {
                        O = i42Var.O(S, Q2);
                    }
                }
                if (O != null) {
                    if (o42Var.N.isEmpty()) {
                        if (O instanceof yx2) {
                            yx2 yx2Var2 = (yx2) O;
                            TLRPC.User user = yx2Var2.m;
                            if (user != null) {
                                str3 = user.first_name;
                                str4 = user.last_name;
                            } else {
                                str3 = yx2Var2.i;
                                str4 = yx2Var2.j;
                            }
                            yx2Var = yx2Var2;
                            str2 = str4;
                            str = str3;
                        } else {
                            TLRPC.User user2 = (TLRPC.User) O;
                            yx2 yx2Var3 = new yx2();
                            String str7 = user2.first_name;
                            yx2Var3.i = str7;
                            String str8 = user2.last_name;
                            yx2Var3.j = str8;
                            yx2Var3.e.add(user2.phone);
                            yx2Var3.m = user2;
                            yx2Var = yx2Var3;
                            str = str7;
                            str2 = str8;
                        }
                        hg8 hg8Var = new hg8(o42Var.d.k1, yx2Var, null, null, null, null, str, str2, yxbVar4);
                        hg8Var.A1 = new a42(o42Var);
                        hg8Var.show();
                        break;
                    } else {
                        o42Var.e0((n42) view, O);
                        break;
                    }
                }
                break;
            case 10:
                ((xf2) this.b).k0((Context) this.c, view, i);
                break;
            case 11:
                vf3 vf3Var = (vf3) this.b;
                e eVar3 = (e) this.c;
                ug2 ug2Var = (ug2) vf3Var.c.d.get(i);
                byb i21 = ug2Var.a.i(vf3Var.r);
                jzb jzbVar = ug2Var.a.c;
                if (jzbVar == null) {
                    str5 = null;
                } else {
                    str5 = jzbVar.b;
                    if (str5 == null) {
                        str5 = jzbVar.a;
                    }
                }
                if (!str5.equals("🏠")) {
                    jzb jzbVar2 = ug2Var.a.c;
                    if (jzbVar2 != null && (str6 = jzbVar2.b) == null) {
                        str6 = jzbVar2.a;
                    }
                    if (!str6.equals("🎨")) {
                        i3 = -1;
                        if (i21 == null) {
                            TLRPC.TL_theme tL_theme = ((d24) ug2Var.a.f.get(vf3Var.r)).b;
                            byb O0 = cyb.O0(cyb.o0(tL_theme.settings.get(((d24) ug2Var.a.f.get(vf3Var.r)).d)));
                            if (O0 != null) {
                                ayb aybVar = (ayb) O0.d0.get(tL_theme.id);
                                if (aybVar == null) {
                                    aybVar = O0.d(tL_theme, eVar3.getCurrentAccount(), 0);
                                }
                                i3 = aybVar.a;
                                O0.u(i3);
                            }
                            i21 = O0;
                        }
                        cyb.J1(i21, false, i3, view);
                        vf3Var.h = i;
                        i4 = 0;
                        while (true) {
                            size = vf3Var.c.d.size();
                            tg2Var = vf3Var.c;
                            if (i4 < size) {
                                tg2Var.E(vf3Var.h);
                                for (int i22 = 0; i22 < vf3Var.a.getChildCount(); i22++) {
                                    h1c h1cVar = (h1c) vf3Var.a.getChildAt(i22);
                                    if (h1cVar != view && (cubVar = h1cVar.K) != null) {
                                        bm.r(cubVar);
                                        h1cVar.K.run();
                                    }
                                }
                                ((h1c) view).e();
                                if (i21 != null) {
                                    SharedPreferences.Editor edit = a.b.getSharedPreferences("themeconfig", 0).edit();
                                    edit.putString((vf3Var.n == 1 || i21.o()) ? "lastDarkTheme" : "lastDayTheme", i21.k());
                                    edit.commit();
                                }
                                cyb.L1(eVar3);
                                break;
                            } else {
                                ((ug2) tg2Var.d.get(i4)).d = i4 == vf3Var.h;
                                i4++;
                            }
                        }
                    }
                }
                i3 = ((d24) ug2Var.a.f.get(vf3Var.r)).e;
                if (i21 == null) {
                }
                cyb.J1(i21, false, i3, view);
                vf3Var.h = i;
                i4 = 0;
                while (true) {
                    size = vf3Var.c.d.size();
                    tg2Var = vf3Var.c;
                    if (i4 < size) {
                    }
                    ((ug2) tg2Var.d.get(i4)).d = i4 == vf3Var.h;
                    i4++;
                }
                break;
            case 12:
                ((tx3) this.b).e0((Context) this.c, i);
                break;
            case 13:
                ((bj5) this.b).q0((Context) this.c, view, i);
                break;
            case 14:
                n26 n26Var = (n26) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                j26 j26Var = n26Var.l1;
                ArrayList arrayList3 = n26Var.o1;
                if (!n26Var.w1 && arrayList3.get(i) != n26Var.s1) {
                    n26Var.s1 = (TLRPC.Peer) arrayList3.get(i);
                    boolean z4 = view instanceof jj5;
                    if (z4) {
                        ((jj5) view).c(true, true);
                    } else if (view instanceof wna) {
                        ((wna) view).b(true, true);
                        view.invalidate();
                    }
                    int childCount = j26Var.getChildCount();
                    for (int i23 = 0; i23 < childCount; i23++) {
                        View childAt2 = j26Var.getChildAt(i23);
                        if (childAt2 != view) {
                            if (z4) {
                                ((jj5) childAt2).c(false, true);
                            } else if (view instanceof wna) {
                                ((wna) childAt2).b(false, true);
                            }
                        }
                    }
                    if (n26Var.r1 != 0) {
                        n26Var.B0(chat, true);
                        break;
                    }
                }
                break;
            case 15:
                vq6 vq6Var = (vq6) this.b;
                Context context2 = (Context) this.c;
                HashMap hashMap = vq6Var.l0;
                if (i == vq6Var.R) {
                    TLRPC.User user3 = (TLRPC.User) hashMap.get(Long.valueOf(vq6Var.e.admin_id));
                    if (user3 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("user_id", user3.id);
                        lj7.s1(dlc.t0).j4(user3, false, false);
                        vq6Var.presentFragment(new ProfileActivity(bundle2, null));
                        break;
                    }
                } else if (i == vq6Var.y) {
                    mc6 mc6Var = new mc6(0, vq6Var.n);
                    mc6Var.T = vq6Var.t0;
                    vq6Var.presentFragment(mc6Var);
                    break;
                } else {
                    int i24 = vq6Var.E;
                    if (i < i24 || i >= vq6Var.F) {
                        int i25 = vq6Var.I;
                        if (i < i25 || i >= vq6Var.J) {
                            if (i == vq6Var.O) {
                                if (!vq6Var.d0) {
                                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(vq6Var.getParentActivity());
                                    alertDialog$Builder2.a.S = hi6.M0(2131751534, null);
                                    alertDialog$Builder2.a.U = hi6.M0(2131751535, null);
                                    alertDialog$Builder2.j(hi6.M0(2131751557, null), new jq6(vq6Var));
                                    alertDialog$Builder2.g(hi6.M0(2131752564, null), null);
                                    vq6Var.showDialog(alertDialog$Builder2.a);
                                    break;
                                }
                            } else {
                                int i26 = vq6Var.V;
                                if (i >= i26 && i < vq6Var.W) {
                                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) vq6Var.n0.get(i - i26);
                                    if (hashMap.containsKey(Long.valueOf(tL_chatAdminWithInvites.admin_id))) {
                                        vq6Var.getMessagesController().j4((TLRPC.User) hashMap.get(Long.valueOf(tL_chatAdminWithInvites.admin_id)), false, false);
                                    }
                                    vq6 vq6Var2 = new vq6(vq6Var.n, tL_chatAdminWithInvites.invites_count, tL_chatAdminWithInvites.admin_id);
                                    vq6Var2.n0(vq6Var.d, null);
                                    vq6Var.presentFragment(vq6Var2);
                                    break;
                                }
                            }
                        } else {
                            lz5 lz5Var = new lz5(context2, (TLRPC.TL_chatInviteExported) vq6Var.k0.get(i - i25), vq6Var.d, hashMap, vq6Var, vq6Var.n, false, vq6Var.h);
                            vq6Var.m0 = lz5Var;
                            lz5Var.show();
                            break;
                        }
                    } else {
                        lz5 lz5Var2 = new lz5(context2, (TLRPC.TL_chatInviteExported) vq6Var.j0.get(i - i24), vq6Var.d, hashMap, vq6Var, vq6Var.n, false, vq6Var.h);
                        vq6Var.m0 = lz5Var2;
                        lz5Var2.a2 = vq6Var.q0;
                        lz5Var2.show();
                        break;
                    }
                }
                break;
            case 16:
                a(i, view);
                break;
            case 17:
                ((hy7) this.b).f0((Context) this.c, view, i);
                break;
            case 18:
                b(i, view);
                break;
            case 19:
                ((PrivacySettingsActivity) this.b).D0((Context) this.c, view, i);
                break;
            case 20:
                ke9 ke9Var = (ke9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList4 = ke9Var.O1;
                if (view instanceof cca) {
                    cca ccaVar = (cca) view;
                    if (ccaVar.getBoost().cooldown_until_date > 0) {
                        new m41(ke9Var.c, ke9Var.H0).G(R.raw.chats_infotip, 5, bm.V2(hi6.G(xo0.b(), "BoostingWaitWarningPlural", new Object[0]))).k(true);
                        break;
                    } else {
                        if (arrayList4.contains(ccaVar.getBoost())) {
                            arrayList4.remove(ccaVar.getBoost());
                        } else {
                            arrayList4.add(ccaVar.getBoost());
                        }
                        ccaVar.c(arrayList4.contains(ccaVar.getBoost()), true);
                        ke9Var.T0(true);
                        ke9Var.S1.a(arrayList4, chat2);
                        break;
                    }
                }
                break;
            case 21:
                d(i, view);
                break;
            case 22:
                sac sacVar = (sac) this.b;
                kt1 kt1Var = (kt1) this.c;
                EditText editText = sacVar.w;
                long a = ((oac) sacVar.s.c.get(i)).a();
                gw1 gw1Var2 = kt1Var.a;
                if (gw1Var2.Z7()) {
                    gw1Var2.va(a);
                } else {
                    rbc rbcVar = gw1Var2.g2;
                    if (rbcVar != null) {
                        rbcVar.k(a, false);
                    }
                }
                if (editText.length() > 0) {
                    editText.setText("");
                }
                editText.clearFocus();
                sacVar.d();
                break;
            case 23:
                e(i, view);
                break;
            default:
                ((UsersSelectActivity) this.b).c0((Context) this.c, view, i);
                break;
        }
    }
}
