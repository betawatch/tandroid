// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sv1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ sv1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.X7;
        SharedPreferences.Editor edit = ef7.s1(chatActivityEnterView.R).Y3.edit();
        if (pj0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (ef7.s1(chatActivityEnterView.R).l4.L0.f && ef7.s1(chatActivityEnterView.R).l4.K0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = ef7.s1(chatActivityEnterView.R).Y1(wec.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            hl.S3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().t8 != null && pj0.e(chatActivityEnterView.getParentFragment().t8.birthday);
        id idVar = new id(3, null, chatActivityEnterView.getContext());
        idVar.q(200L);
        idVar.setOnCancelListener(new gt0(chatActivityEnterView, on0.l(chatActivityEnterView.R, null, new zv1(chatActivityEnterView, idVar, i2, z)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v110, types: [fu, ra9] */
    /* JADX WARN: Type inference failed for: r0v187, types: [az1] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r2v28, types: [rqa] */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r7v7, types: [org.telegram.tgnet.TLRPC$ChatFull] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        TLRPC.Peer peer;
        int i;
        int i2;
        byte b;
        ?? r17;
        ?? r16;
        boolean z;
        boolean z2;
        py1 py1Var;
        wx1 wx1Var;
        az1 az1Var;
        l99 l99Var;
        s59 s59Var;
        float f;
        int i3;
        int i4;
        float f2;
        float f3;
        orc orcVar;
        byte b2 = this.a;
        byte b3 = 19;
        int i5 = 0;
        ?? r3 = 0;
        byte b4 = 1;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i6 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    on3 on3Var = chatActivityEnterView.j1;
                    if (on3Var == null || !on3Var.s()) {
                        on3 on3Var2 = chatActivityEnterView.j1;
                        if (on3Var2 != null && on3Var2.r()) {
                            wx1 wx1Var2 = chatActivityEnterView.F0;
                            if (wx1Var2 != null) {
                                wx1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    } else {
                        on3 on3Var3 = chatActivityEnterView.j1;
                        if (on3Var3.p0 && on3Var3.s()) {
                            on3Var3.v();
                        }
                    }
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.u3 = false;
                        chatActivityEnterView.X1 = 0L;
                        chatActivityEnterView.D2(2, true);
                        break;
                    }
                }
                break;
            case 1:
                int i7 = ChatActivityEnterView.X7;
                hb hbVar = chatActivityEnterView.V;
                if ((hbVar == null || !hbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.W0();
                    break;
                }
                break;
            case 2:
                int i8 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                cv1 cv1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.T7 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.U0()) {
                    if (chatActivityEnterView2.O3.j() > hl.M(20.0f)) {
                        int E0 = chatActivityEnterView2.O3.E0();
                        int j = chatActivityEnterView2.O3.j();
                        if (j <= hl.M(20.0f)) {
                            E0 += j;
                        }
                        if (chatActivityEnterView2.X0) {
                            E0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (E0 < hl.M(200.0f)) {
                            chatActivityEnterView2.v0 = new pv1(chatActivityEnterView2, (byte) 17);
                            chatActivityEnterView2.U();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.O3.y() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        lx1 lx1Var = chatActivityEnterView2.r0;
                        if (lx1Var != null) {
                            lx1Var.e = false;
                            lx1Var.l(new pta[0]);
                            break;
                        } else {
                            ef7 s1 = ef7.s1(chatActivityEnterView2.R);
                            if (chatActivityEnterView2.T7) {
                                peer = chatActivityEnterView2.O3.l();
                            } else {
                                ef7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                                ?? N0 = ef7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                                r14 = N0;
                                peer = N0 != 0 ? N0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.O3.y() != null && !chatActivityEnterView2.O3.y().peers.isEmpty()) {
                                peer = chatActivityEnterView2.O3.y().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = gd2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                            if (chatActivityEnterView2.T7) {
                            } else {
                                cv1Var.getParentLayout().getOverlayContainerView();
                            }
                            lx1 lx1Var2 = new lx1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer2, chatActivityEnterView2.O3.y(), new ie(chatActivityEnterView2, r14, s1, b3), chatActivityEnterView2.K4);
                            chatActivityEnterView2.r0 = lx1Var2;
                            lx1Var2.e = true;
                            lx1Var2.c = (short) 220;
                            lx1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.r0.setClippingEnabled(true);
                            chatActivityEnterView2.r0.setFocusable(true);
                            chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hl.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.r0.setInputMethodMode(2);
                            chatActivityEnterView2.r0.setSoftInputMode(0);
                            chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.r0.b = false;
                            int i9 = -hl.M(4.0f);
                            int[] iArr = new int[2];
                            if (!hl.P1() || cv1Var == null) {
                                i = i9;
                            } else {
                                cv1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i9;
                            }
                            int E02 = chatActivityEnterView2.O3.E0();
                            int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                            int j2 = chatActivityEnterView2.O3.j();
                            if (j2 <= hl.M(20.0f)) {
                                E02 += j2;
                            }
                            if (chatActivityEnterView2.X0) {
                                E02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i9 << 1) + E02) - ((cv1Var == null || !cv1Var.isInBubbleMode()) ? hl.m : 0)) - chatActivityEnterView2.r0.p.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i9) - hl.M(2.0f);
                            } else {
                                int i10 = (cv1Var == null || !cv1Var.isInBubbleMode()) ? hl.m : 0;
                                chatActivityEnterView2.r0.o.getLayoutParams().height = ((E02 - i10) - hl.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i10;
                            }
                            final lx1 lx1Var3 = chatActivityEnterView2.r0;
                            View view2 = lx1Var3.u;
                            ra9 ra9Var = lx1Var3.v;
                            TLRPC.Peer peer3 = lx1Var3.r;
                            oba obaVar = lx1Var3.o;
                            i46 i46Var = lx1Var3.t;
                            ArrayList arrayList = lx1Var3.z;
                            int size = arrayList.size();
                            int i11 = 0;
                            while (i11 < size) {
                                Object obj = arrayList.get(i11);
                                i11++;
                                ((pta) obj).d();
                            }
                            arrayList.clear();
                            i46Var.setPivotX(hl.M(8.0f));
                            i46Var.setPivotY(i46Var.getMeasuredHeight() - hl.M(8.0f));
                            obaVar.setPivotX(0.0f);
                            obaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = lx1Var3.s.peers;
                            if (peer3 != null) {
                                int M = hl.M(54.0f);
                                r17 = 3;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                r16 = 2;
                                int i12 = 0;
                                while (i12 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i12).peer;
                                    View view3 = view2;
                                    ra9 ra9Var2 = ra9Var;
                                    long j3 = peer4.channel_id;
                                    if (j3 == 0 || j3 != peer3.channel_id) {
                                        long j4 = peer4.user_id;
                                        if (j4 == 0 || j4 != peer3.user_id) {
                                            long j5 = peer4.chat_id;
                                            if (j5 == 0 || j5 != peer3.chat_id) {
                                                i12++;
                                                view2 = view3;
                                                ra9Var = ra9Var2;
                                            }
                                        }
                                    }
                                    lx1Var3.w.g1(i12, (size2 - ((arrayList2.size() - 2) * M)) + hl.M(7.0f) + ((i12 == arrayList2.size() + (-1) || ra9Var2.getMeasuredHeight() >= size2) ? 0 : ra9Var2.getMeasuredHeight() % M));
                                    if (ra9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                r17 = 3;
                                r16 = 2;
                            }
                            i46Var.setScaleX(0.25f);
                            i46Var.setScaleY(0.25f);
                            obaVar.setAlpha(0.25f);
                            pta ptaVar = new pta(i46Var, pta.q);
                            ptaVar.m = dp1.j(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            ptaVar.b(new et3() { // from class: mba
                                @Override // et3
                                public final void a(pta ptaVar2, float f4, float f5) {
                                    byte b6 = b5;
                                    lx1 lx1Var4 = lx1Var3;
                                    switch (b6) {
                                        case 0:
                                            lx1Var4.o.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            lx1Var4.o.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            pta ptaVar2 = new pta(i46Var, pta.r);
                            ptaVar2.m = dp1.j(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            ptaVar2.b(new et3() { // from class: mba
                                @Override // et3
                                public final void a(pta ptaVar22, float f4, float f5) {
                                    byte b62 = b6;
                                    lx1 lx1Var4 = lx1Var3;
                                    switch (b62) {
                                        case 0:
                                            lx1Var4.o.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            lx1Var4.o.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            ct3 ct3Var = pta.v;
                            pta ptaVar3 = new pta(i46Var, ct3Var);
                            ptaVar3.m = dp1.j(1.0f, 750.0f, 1.0f);
                            pta ptaVar4 = new pta(obaVar, ct3Var);
                            ptaVar4.m = dp1.j(1.0f, 750.0f, 1.0f);
                            pta[] ptaVarArr = new pta[4];
                            ptaVarArr[0] = ptaVar;
                            ptaVarArr[1] = ptaVar2;
                            ptaVarArr[r16] = ptaVar3;
                            ptaVarArr[r17] = ptaVar4;
                            for (pta ptaVar5 : Arrays.asList(ptaVarArr)) {
                                arrayList.add(ptaVar5);
                                ptaVar5.a(new y11(lx1Var3, ptaVar5, (byte) 7));
                                ptaVar5.h();
                            }
                            lx1 lx1Var4 = chatActivityEnterView2.r0;
                            chatActivityEnterView2.t0 = i;
                            chatActivityEnterView2.u0 = i2;
                            lx1Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.q0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.s0 = new pv1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.T7) {
                        chatActivityEnterView2.O0(true, false, true);
                        break;
                    } else {
                        chatActivityEnterView2.O0(true, true, true);
                        break;
                    }
                }
                break;
            case 3:
                int i13 = ChatActivityEnterView.X7;
                cv1 cv1Var2 = chatActivityEnterView.E3;
                ww1 ww1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f4 = chatActivityEnterView.B0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new sm1(chatActivityEnterView, f4, b4));
                        chatActivityEnterView.b7.addListener(new t7(chatActivityEnterView, f4, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(v43.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    hb hbVar2 = chatActivityEnterView.V;
                    if (hbVar2 == null || !hbVar2.f) {
                        if (ww1Var.x) {
                            jw5 jw5Var = chatActivityEnterView.x7;
                            if (jw5Var != null) {
                                jw5Var.v();
                                chatActivityEnterView.x7 = null;
                                break;
                            } else {
                                wx1 wx1Var3 = chatActivityEnterView.F0;
                                if (wx1Var3 != null && cv1Var2 != null) {
                                    wx1Var3.m();
                                    ?? r2 = chatActivityEnterView.b2;
                                    jw5 jw5Var2 = new jw5(r2 != null ? r2 : chatActivityEnterView, chatActivityEnterView.K4, ww1Var, false, false, true);
                                    jw5Var2.i0 = hl.M(280.0f);
                                    cv1.D6(new g57(jw5Var2, chatActivityEnterView.F0), cv1Var2.h, true, true, true, true);
                                    jw5Var2.f0 = true;
                                    jw5Var2.p = new lj1(chatActivityEnterView, jw5Var2, (byte) 27);
                                    chatActivityEnterView.x7 = jw5Var2;
                                    jw5Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.B0) {
                            chatActivityEnterView.j2();
                            break;
                        } else if (chatActivityEnterView.U0() && chatActivityEnterView.U2 == 0) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Z1(0, true);
                                py1 py1Var2 = chatActivityEnterView.V0;
                                if (py1Var2 != null) {
                                    py1Var2.r(false);
                                }
                                wx1 wx1Var4 = chatActivityEnterView.F0;
                                if (wx1Var4 != null) {
                                    wx1Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.o4) {
                                chatActivityEnterView.a2(false, true, false, true);
                                chatActivityEnterView.a4 = true;
                                hl.e3(new iw1(chatActivityEnterView, (byte) 4), 200L);
                                break;
                            } else {
                                chatActivityEnterView.p1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.i2(1, 0, true, true);
                            py1 py1Var3 = chatActivityEnterView.V0;
                            wx1 wx1Var5 = chatActivityEnterView.F0;
                            boolean z3 = wx1Var5 != null && wx1Var5.length() > 0;
                            if (cv1Var2 != null) {
                                ni5 ni5Var = cv1Var2.N1;
                                if (ni5Var != null) {
                                    if (ni5Var.W) {
                                        ni5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cv1Var2.N1 = null;
                                if (z2) {
                                    z = true;
                                    py1Var3.A(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            py1Var3.A(z3, z);
                        }
                    }
                }
                break;
            case 4:
                int i14 = ChatActivityEnterView.X7;
                hb hbVar3 = chatActivityEnterView.V;
                if ((hbVar3 == null || !hbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.S1();
                    break;
                }
                break;
            case 5:
                int i15 = ChatActivityEnterView.X7;
                chatActivityEnterView.m1();
                break;
            case 6:
                int i16 = ChatActivityEnterView.X7;
                chatActivityEnterView.q1();
                break;
            case 7:
                int i17 = ChatActivityEnterView.X7;
                az1 az1Var2 = chatActivityEnterView.O3;
                if (az1Var2 != null) {
                    az1Var2.i0();
                    break;
                }
                break;
            case 8:
                int i18 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 >= 0) {
                        vy1 C = chatActivityEnterView.C();
                        chatActivityEnterView.R2 = C;
                        s41 d = s41.d(chatActivityEnterView.R);
                        String str = chatActivityEnterView.Q2.link;
                        String str2 = C.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                        iw1 iw1Var = new iw1(chatActivityEnterView, (byte) 5);
                        TL_account.TL_businessChatLink c = d.c(str);
                        if (c != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList3;
                            tL_inputBusinessChatLink.title = c.title;
                            d.b(c, tL_inputBusinessChatLink, iw1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            hl.B3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.c0.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                    }
                }
                break;
            case 9:
                int i19 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (wx1Var = chatActivityEnterView.F0) == null || !wx1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Z1(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.y();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.P(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (py1Var = chatActivityEnterView.V0) != null) {
                                py1Var.N(false);
                            }
                        } else if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.V0.N(true);
                        }
                        if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.a2(!chatActivityEnterView.o4, true, false, true);
                            break;
                        }
                    }
                }
                break;
            case 10:
                int i20 = ChatActivityEnterView.X7;
                ep0 ep0Var = chatActivityEnterView.m0;
                boolean z4 = ep0Var.w;
                ep0Var.setOpened(!z4);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.K0()) {
                    if (!z4) {
                        if (!chatActivityEnterView.X0 && !chatActivityEnterView.Y0) {
                            chatActivityEnterView.s1();
                            break;
                        } else {
                            hl.e3(new iw1(chatActivityEnterView, (byte) 19), 275L);
                            chatActivityEnterView.N0(false);
                            break;
                        }
                    }
                } else {
                    tx1 tx1Var = chatActivityEnterView.n0;
                    if (z4) {
                        if (tx1Var != null) {
                            tx1Var.c();
                            break;
                        }
                    } else {
                        if (tx1Var == null) {
                            tx1 tx1Var2 = new tx1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.n0 = tx1Var2;
                            fu fuVar = tx1Var2.c;
                            chatActivityEnterView.getContext();
                            fuVar.setLayoutManager(new e76());
                            ?? r0 = chatActivityEnterView.n0.c;
                            dp0 dp0Var = new dp0();
                            dp0Var.c = new ArrayList();
                            dp0Var.d = new ArrayList();
                            dp0Var.e = new ArrayList();
                            chatActivityEnterView.o0 = dp0Var;
                            r0.setAdapter(dp0Var);
                            chatActivityEnterView.n0.c.setOnItemClickListener(new vx1(chatActivityEnterView));
                            chatActivityEnterView.n0.c.setOnItemLongClickListener(new jx1(chatActivityEnterView));
                            chatActivityEnterView.n0.setClipToPadding(false);
                            chatActivityEnterView.b2.addView(chatActivityEnterView.n0, rwe.e(-1, -1, 80));
                            chatActivityEnterView.n0.setVisibility(8);
                            ik6 ik6Var = chatActivityEnterView.A7;
                            if (ik6Var != null) {
                                chatActivityEnterView.o0.E(ik6Var);
                            }
                            chatActivityEnterView.u2();
                        }
                        tx1 tx1Var3 = chatActivityEnterView.n0;
                        if (tx1Var3.getVisibility() != 0) {
                            tx1Var3.setVisibility(0);
                            tx1Var3.c.y0(0);
                            tx1Var3.n = true;
                            tx1Var3.f = false;
                            break;
                        } else if (tx1Var3.f) {
                            tx1Var3.f = false;
                            tx1Var3.a();
                            tx1Var3.d(false);
                            break;
                        }
                    }
                }
                break;
            case 11:
                int i21 = ChatActivityEnterView.X7;
                wx1 wx1Var6 = chatActivityEnterView.F0;
                String obj2 = wx1Var6 != null ? wx1Var6.getText().toString() : "";
                int indexOf = obj2.indexOf(32);
                if (indexOf != -1 && indexOf != obj2.length() - 1) {
                    chatActivityEnterView.setFieldText(obj2.substring(0, indexOf + 1));
                    break;
                } else {
                    chatActivityEnterView.setFieldText("");
                    break;
                }
            case 12:
                int i22 = ChatActivityEnterView.X7;
                z87 z87Var = chatActivityEnterView.M0;
                if (z87Var == null || z87Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.E1();
                        break;
                    }
                }
                break;
            case 13:
                int i23 = ChatActivityEnterView.X7;
                chatActivityEnterView.q1();
                break;
            case 14:
                int i24 = ChatActivityEnterView.X7;
                qx1 qx1Var = chatActivityEnterView.O0;
                if (qx1Var != null && qx1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                jj.J(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new hx1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                break;
            case 15:
                int i25 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                qx1 qx1Var2 = chatActivityEnterView3.O0;
                if (qx1Var2 != null && qx1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.F1(true, 2147483646, 0, 0L, true);
                break;
            case 16:
                int i26 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                qx1 qx1Var3 = chatActivityEnterView4.O0;
                if (qx1Var3 != null && qx1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.F1(false, 0, 0, 0L, true);
                break;
            case 17:
                int i27 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.V7 == 3 && (az1Var = chatActivityEnterView.O3) != null) {
                    az1Var.g1();
                    break;
                }
                break;
            case 18:
                int i28 = ChatActivityEnterView.X7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (!chatActivityEnterView.J1 || chatActivityEnterView.T1 || (l99Var = chatActivityEnterView.i1) == null || chatActivityEnterView.Q3 == null || l99Var.getVisibility() != 0 || chatActivityEnterView.i1.getWidth() <= 0 || (s59Var = chatActivityEnterView.h1) == null) {
                        chatActivityEnterView.B1();
                        break;
                    } else if (chatActivityEnterView.i1.S0 == null) {
                        s59Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.i1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                        chatActivityEnterView.A5 = null;
                        float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - hl.M(3.0f);
                        chatActivityEnterView.B7 = SystemClock.uptimeMillis() + 380;
                        yw1 yw1Var = chatActivityEnterView.g2;
                        if (yw1Var != null) {
                            yw1Var.invalidate();
                        }
                        hl.e3(new lj1(chatActivityEnterView, tL_document, (byte) 25), 100L);
                        try {
                            chatActivityEnterView.h1.performHapticFeedback(3, 2);
                        } catch (Exception unused4) {
                        }
                        l lVar = chatActivityEnterView.D2;
                        if (lVar != null) {
                            lVar.invalidate();
                        }
                        chatActivityEnterView.H5 = 0.0f;
                        chatActivityEnterView.G5 = 0.0f;
                        ValueAnimator valueAnimator = chatActivityEnterView.F5;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.F5 = ofFloat2;
                        ofFloat2.setDuration(160L);
                        chatActivityEnterView.F5.setInterpolator(v43.g);
                        chatActivityEnterView.F5.addUpdateListener(new tv1(chatActivityEnterView, r3 == true ? 1 : 0));
                        chatActivityEnterView.F5.start();
                        wrc wrcVar = chatActivityEnterView.r1;
                        if (wrcVar != null && (orcVar = wrcVar.L) != null && orcVar.R) {
                            orcVar.R = false;
                            orcVar.f0 = -1;
                            orcVar.invalidate();
                        }
                        l99 l99Var2 = chatActivityEnterView.i1;
                        kx1 kx1Var = new kx1(chatActivityEnterView);
                        RectF rectF = l99Var2.f0;
                        hza hzaVar = l99Var2.I0;
                        if (l99Var2.S0 == null && !l99Var2.W0) {
                            int width2 = l99Var2.getWidth();
                            int height2 = l99Var2.getHeight();
                            if (!l99Var2.d0 || width2 <= 0 || height2 <= 0) {
                                kx1Var.a();
                                break;
                            } else {
                                l99Var2.setPlaying(false);
                                l99Var2.p0 = false;
                                l99Var2.W = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f5 = width2;
                                    rectF.set(0.0f, 0.0f, f5, height2);
                                    l99Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i29 = width2;
                                    int i30 = height2;
                                    l99Var2.Z0 = l99Var2.f();
                                    l99Var2.Y0 = width < f5 / 2.0f;
                                    int max = Math.max(1, Math.round(hl.p * 0.75f));
                                    int i31 = 0;
                                    for (int i32 = 0; i32 < i30; i32 += max) {
                                        for (int i33 = 0; i33 < i29; i33 += max) {
                                            int i34 = iArr4[(i32 * i29) + i33];
                                            if ((i34 >>> 24) > 60) {
                                                if (l99Var2.e(i34)) {
                                                    i31++;
                                                } else {
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                    float f6 = i31 > 1100 ? 1100.0f / i31 : 1.0f;
                                    float min = i5 > 0 ? Math.min(1.0f, 360.0f / i5) : 0.0f;
                                    hzaVar.a();
                                    hzaVar.T = 0.0f;
                                    hzaVar.S = 0.0f;
                                    hzaVar.e(l99Var2.Z0);
                                    hzaVar.b = hza.l(xrb.v0(xrb.Pe, l99Var2.a), l99Var2.Z0);
                                    float f7 = hl.p;
                                    int i35 = 0;
                                    int i36 = 0;
                                    int i37 = 0;
                                    while (i35 < i30) {
                                        int i38 = 0;
                                        while (i38 < i29) {
                                            int i39 = iArr4[(i35 * i29) + i38];
                                            int i40 = i29;
                                            int i41 = i30;
                                            if ((i39 >>> 24) > 60) {
                                                i37++;
                                                int i42 = i37 * 7;
                                                if (l99.c(i42 + 3) <= (l99Var2.e(i39) ? f6 : min)) {
                                                    float f8 = l99Var2.Y0 ? i38 / f5 : 1.0f - (i38 / f5);
                                                    float c2 = (((l99.c(i42 + 13) * 0.04f) + (0.42f * f8)) * 760.0f) / 1000.0f;
                                                    float c3 = l99.c(i42 + 11);
                                                    float c4 = l99.c(i42 + 12);
                                                    float f9 = c3 - 0.5f;
                                                    f2 = f6;
                                                    float f10 = max;
                                                    i3 = max;
                                                    float f11 = (f9 * f10) + i38;
                                                    float f12 = i35;
                                                    i4 = i35;
                                                    float f13 = c4 - 0.5f;
                                                    float f14 = (f13 * f10) + f12;
                                                    f3 = min;
                                                    float g = dp1.g(c3, 0.25f, 0.25f, width - f11, f11);
                                                    f = height;
                                                    l99Var2.I0.j(f11, f14, g, Math.min(f14, f) - (((l99.c(i42 + 14) * 9.0f) + 3.0f) * f7), b00.x(f13, 4.0f, f7, width), b00.x(f9, 4.0f, f7, f), irb.A(f8, 0.3f, 0.8f, (l99.c(i42 + 15) * 0.2f) + 0.45f), c2);
                                                    i36++;
                                                    i38 += i3;
                                                    height = f;
                                                    min = f3;
                                                    i29 = i40;
                                                    i30 = i41;
                                                    f6 = f2;
                                                    max = i3;
                                                    i35 = i4;
                                                }
                                            }
                                            f = height;
                                            i3 = max;
                                            i4 = i35;
                                            f2 = f6;
                                            f3 = min;
                                            i38 += i3;
                                            height = f;
                                            min = f3;
                                            i29 = i40;
                                            i30 = i41;
                                            f6 = f2;
                                            max = i3;
                                            i35 = i4;
                                        }
                                        i35 += max;
                                        i30 = i30;
                                    }
                                    l99Var2.S0 = createBitmap;
                                    l99Var2.T0 = i36;
                                    l99Var2.V0 = kx1Var;
                                    l99Var2.U0 = SystemClock.uptimeMillis();
                                    l99Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    kx1Var.a();
                                    return;
                                }
                            }
                        }
                    }
                }
                break;
            case 19:
                int i43 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    wx1 wx1Var7 = chatActivityEnterView.F0;
                    if (wx1Var7 != null) {
                        wx1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.c3 != null) {
                    if (!chatActivityEnterView.U0() || chatActivityEnterView.U2 != 1) {
                        chatActivityEnterView.i2(1, 1, true, true);
                    } else if (chatActivityEnterView.U0() && chatActivityEnterView.U2 == 1) {
                        chatActivityEnterView.i2(0, 1, true, false);
                    }
                } else if (chatActivityEnterView.e3) {
                    chatActivityEnterView.setFieldText("/");
                    wx1 wx1Var8 = chatActivityEnterView.F0;
                    if (wx1Var8 != null) {
                        wx1Var8.requestFocus();
                    }
                    chatActivityEnterView.o1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.a2(false, false, false, true);
                    break;
                }
                break;
            case 20:
                int i44 = ChatActivityEnterView.X7;
                az1 az1Var3 = chatActivityEnterView.O3;
                if (az1Var3 != null && !az1Var3.g()) {
                    ?? r02 = chatActivityEnterView.O3;
                    fz1 fz1Var = chatActivityEnterView.G0;
                    r02.b1(fz1Var, ((xpa) fz1Var.c).getText(), true);
                    break;
                }
                break;
            case 21:
                a(view);
                break;
            default:
                int i45 = ChatActivityEnterView.X7;
                chatActivityEnterView.w0();
                break;
        }
    }
}
