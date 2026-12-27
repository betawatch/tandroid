// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class my1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ my1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = wp7.w1(chatActivityEnterView.U).d4.edit();
        if (hm0.d(chatActivityEnterView.H3.z8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (wp7.w1(chatActivityEnterView.U).r4.S0.f && wp7.w1(chatActivityEnterView.U).r4.R0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull c2 = wp7.w1(chatActivityEnterView.U).c2(aee.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().z8 == null || !chatActivityEnterView.getParentFragment().z8.display_gifts_button) && (c2 == null || !c2.display_gifts_button)) {
            an.W3(chatActivityEnterView.C2, false);
        }
        TLRPC.User j = chatActivityEnterView.getParentFragment().j();
        if (j == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().z8 != null && hm0.e(chatActivityEnterView.getParentFragment().z8.birthday);
        df dfVar = new df(3, null, chatActivityEnterView.getContext());
        dfVar.r(200L);
        dfVar.setOnCancelListener(new xv0(chatActivityEnterView, jq0.l(chatActivityEnterView.U, null, new qy1(chatActivityEnterView, dfVar, j, z, (byte) 0)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        TLRPC.Peer peer;
        int i;
        int i2;
        byte b;
        char c;
        boolean z;
        boolean z2;
        i12 i12Var;
        o02 o02Var;
        km9 km9Var;
        ti9 ti9Var;
        float f;
        int i3;
        int i4;
        int i5;
        float f2;
        mse mseVar;
        s12 s12Var;
        byte b2 = this.a;
        byte b3 = 6;
        int i6 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f3 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.m0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.l0();
                    mt3 mt3Var = chatActivityEnterView.m1;
                    if (mt3Var == null || !mt3Var.s()) {
                        mt3 mt3Var2 = chatActivityEnterView.m1;
                        if (mt3Var2 != null && mt3Var2.r()) {
                            o02 o02Var2 = chatActivityEnterView.I0;
                            if (o02Var2 != null) {
                                o02Var2.setText("");
                            }
                            chatActivityEnterView.m1.o();
                        }
                    } else {
                        mt3 mt3Var3 = chatActivityEnterView.m1;
                        if (mt3Var3.s0 && mt3Var3.s()) {
                            mt3Var3.v();
                        }
                    }
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.x3 = false;
                        chatActivityEnterView.a2 = 0L;
                        chatActivityEnterView.K2(2, true);
                        break;
                    }
                }
                break;
            case 1:
                float f4 = ChatActivityEnterView.s9;
                kb kbVar = chatActivityEnterView.b0;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.E0();
                    break;
                }
                break;
            case 2:
                float f5 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                qx1 qx1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.Z0()) {
                    byte b4 = 19;
                    if (chatActivityEnterView2.R3.e() > an.M(20.0f)) {
                        int r0 = chatActivityEnterView2.R3.r0();
                        int e = chatActivityEnterView2.R3.e();
                        if (e <= an.M(20.0f)) {
                            r0 += e;
                        }
                        if (chatActivityEnterView2.a1) {
                            r0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (r0 < an.M(200.0f)) {
                            chatActivityEnterView2.y0 = new ey1(chatActivityEnterView2, b4);
                            chatActivityEnterView2.W();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.R3.p() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        e02 e02Var = chatActivityEnterView2.u0;
                        if (e02Var != null) {
                            e02Var.e = false;
                            e02Var.l(new a8b[0]);
                            break;
                        } else {
                            wp7 w1 = wp7.w1(chatActivityEnterView2.U);
                            if (chatActivityEnterView2.o9) {
                                peer = chatActivityEnterView2.R3.f();
                            } else {
                                wp7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                                TLRPC.ChatFull P0 = wp7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                                r14 = P0;
                                peer = P0 != 0 ? P0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.R3.p() != null && !chatActivityEnterView2.R3.p().peers.isEmpty()) {
                                peer = chatActivityEnterView2.R3.p().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = xg2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                            if (chatActivityEnterView2.o9) {
                            } else {
                                qx1Var.getParentLayout().getOverlayContainerView();
                            }
                            e02 e02Var2 = new e02(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, peer2, chatActivityEnterView2.R3.p(), new dg(chatActivityEnterView2, r14, w1, b4), chatActivityEnterView2.N4);
                            chatActivityEnterView2.u0 = e02Var2;
                            e02Var2.e = true;
                            e02Var2.c = (short) 220;
                            e02Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.u0.setClippingEnabled(true);
                            chatActivityEnterView2.u0.setFocusable(true);
                            chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.u0.setInputMethodMode(2);
                            chatActivityEnterView2.u0.setSoftInputMode(0);
                            chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.u0.b = false;
                            int i7 = -an.M(4.0f);
                            int[] iArr = new int[2];
                            if (!an.S1() || qx1Var == null) {
                                i = i7;
                            } else {
                                qx1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i7;
                            }
                            int r02 = chatActivityEnterView2.R3.r0();
                            int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                            int e2 = chatActivityEnterView2.R3.e();
                            if (e2 <= an.M(20.0f)) {
                                r02 += e2;
                            }
                            if (chatActivityEnterView2.a1) {
                                r02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i7 << 1) + r02) - ((qx1Var == null || !qx1Var.isInBubbleMode()) ? an.m : 0)) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i7) - an.M(2.0f);
                            } else {
                                int i8 = (qx1Var == null || !qx1Var.isInBubbleMode()) ? an.m : 0;
                                chatActivityEnterView2.u0.p.getLayoutParams().height = ((r02 - i8) - an.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i8;
                            }
                            final e02 e02Var3 = chatActivityEnterView2.u0;
                            View view2 = e02Var3.v;
                            pn9 pn9Var = e02Var3.w;
                            TLRPC.Peer peer3 = e02Var3.s;
                            bpa bpaVar = e02Var3.p;
                            ye6 ye6Var = e02Var3.u;
                            ArrayList arrayList = e02Var3.A;
                            int size = arrayList.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object obj = arrayList.get(i9);
                                i9++;
                                ((a8b) obj).d();
                            }
                            arrayList.clear();
                            ye6Var.setPivotX(an.M(8.0f));
                            ye6Var.setPivotY(ye6Var.getMeasuredHeight() - an.M(8.0f));
                            bpaVar.setPivotX(0.0f);
                            bpaVar.setPivotY(0.0f);
                            ArrayList<k7c> arrayList2 = e02Var3.t.peers;
                            if (peer3 != null) {
                                int M = an.M(54.0f);
                                c = 2;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                int i10 = 0;
                                while (i10 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i10).peer;
                                    View view3 = view2;
                                    pn9 pn9Var2 = pn9Var;
                                    long j = peer4.channel_id;
                                    if (j == 0 || j != peer3.channel_id) {
                                        long j2 = peer4.user_id;
                                        if (j2 == 0 || j2 != peer3.user_id) {
                                            long j3 = peer4.chat_id;
                                            if (j3 == 0 || j3 != peer3.chat_id) {
                                                i10++;
                                                view2 = view3;
                                                pn9Var = pn9Var2;
                                            }
                                        }
                                    }
                                    e02Var3.x.g1(i10, (size2 - ((arrayList2.size() - 2) * M)) + an.M(7.0f) + ((i10 == arrayList2.size() + (-1) || pn9Var2.getMeasuredHeight() >= size2) ? 0 : pn9Var2.getMeasuredHeight() % M));
                                    if (pn9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                c = 2;
                            }
                            ye6Var.setScaleX(0.25f);
                            ye6Var.setScaleY(0.25f);
                            bpaVar.setAlpha(0.25f);
                            a8b a8bVar = new a8b(ye6Var, a8b.q);
                            a8bVar.m = wr1.k(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            a8bVar.b(new fz3() { // from class: zoa
                                @Override // fz3
                                public final void a(a8b a8bVar2, float f6, float f7) {
                                    byte b6 = b5;
                                    e02 e02Var4 = e02Var3;
                                    switch (b6) {
                                        case 0:
                                            e02Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            e02Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            a8b a8bVar2 = new a8b(ye6Var, a8b.r);
                            a8bVar2.m = wr1.k(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            a8bVar2.b(new fz3() { // from class: zoa
                                @Override // fz3
                                public final void a(a8b a8bVar22, float f6, float f7) {
                                    byte b62 = b6;
                                    e02 e02Var4 = e02Var3;
                                    switch (b62) {
                                        case 0:
                                            e02Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            e02Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            dz3 dz3Var = a8b.v;
                            a8b a8bVar3 = new a8b(ye6Var, dz3Var);
                            a8bVar3.m = wr1.k(1.0f, 750.0f, 1.0f);
                            a8b a8bVar4 = new a8b(bpaVar, dz3Var);
                            a8bVar4.m = wr1.k(1.0f, 750.0f, 1.0f);
                            a8b[] a8bVarArr = new a8b[4];
                            a8bVarArr[0] = a8bVar;
                            a8bVarArr[1] = a8bVar2;
                            a8bVarArr[c] = a8bVar3;
                            a8bVarArr[3] = a8bVar4;
                            for (a8b a8bVar5 : Arrays.asList(a8bVarArr)) {
                                arrayList.add(a8bVar5);
                                a8bVar5.a(new r41(e02Var3, a8bVar5, (byte) 6));
                                a8bVar5.h();
                            }
                            e02 e02Var4 = chatActivityEnterView2.u0;
                            chatActivityEnterView2.w0 = i;
                            chatActivityEnterView2.x0 = i2;
                            e02Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.t0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.v0 = new ey1(chatActivityEnterView2, (byte) 18);
                    if (chatActivityEnterView2.o9) {
                        chatActivityEnterView2.R0(true, false, true);
                        break;
                    } else {
                        chatActivityEnterView2.R0(true, true, true);
                        break;
                    }
                }
                break;
            case 3:
                float f6 = ChatActivityEnterView.s9;
                qx1 qx1Var2 = chatActivityEnterView.H3;
                nz1 nz1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.t0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f7 = chatActivityEnterView.E0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new kp1(chatActivityEnterView, f7, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f7, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(c93.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    kb kbVar2 = chatActivityEnterView.b0;
                    if (kbVar2 == null || !kbVar2.f) {
                        if (nz1Var.x) {
                            w66 w66Var = chatActivityEnterView.Q8;
                            if (w66Var != null) {
                                w66Var.v();
                                chatActivityEnterView.Q8 = null;
                                break;
                            } else {
                                o02 o02Var3 = chatActivityEnterView.I0;
                                if (o02Var3 != null && qx1Var2 != null) {
                                    o02Var3.m();
                                    FrameLayout frameLayout = chatActivityEnterView.e2;
                                    w66 w66Var2 = new w66(frameLayout != null ? frameLayout : chatActivityEnterView, chatActivityEnterView.N4, nz1Var, false, false, true);
                                    w66Var2.p0 = an.M(280.0f);
                                    qx1.M6(new of7(w66Var2, chatActivityEnterView.I0), qx1Var2.h, true, true, true, true);
                                    w66Var2.l0 = true;
                                    w66Var2.p = new wk1(chatActivityEnterView, w66Var2, (byte) 28);
                                    chatActivityEnterView.Q8 = w66Var2;
                                    w66Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.E0) {
                            chatActivityEnterView.p2();
                            break;
                        } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                i12 i12Var2 = chatActivityEnterView.Y0;
                                if (i12Var2 != null) {
                                    i12Var2.r(false);
                                }
                                o02 o02Var4 = chatActivityEnterView.I0;
                                if (o02Var4 != null) {
                                    o02Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.r4) {
                                chatActivityEnterView.g2(false, true, false, true);
                                chatActivityEnterView.d4 = true;
                                an.i3(new az1(chatActivityEnterView, (byte) 7), 200L);
                                break;
                            } else {
                                chatActivityEnterView.v1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.o2(1, 0, true, true);
                            i12 i12Var3 = chatActivityEnterView.Y0;
                            o02 o02Var5 = chatActivityEnterView.I0;
                            boolean z3 = o02Var5 != null && o02Var5.length() > 0;
                            if (qx1Var2 != null) {
                                ls5 ls5Var = qx1Var2.R1;
                                if (ls5Var != null) {
                                    if (ls5Var.c0) {
                                        ls5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                qx1Var2.R1 = null;
                                if (z2) {
                                    z = true;
                                    i12Var3.A(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            i12Var3.A(z3, z);
                        }
                    }
                }
                break;
            case 4:
                float f8 = ChatActivityEnterView.s9;
                kb kbVar3 = chatActivityEnterView.b0;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.y1();
                    break;
                }
                break;
            case 5:
                float f9 = ChatActivityEnterView.s9;
                s12 s12Var2 = chatActivityEnterView.R3;
                if (s12Var2 != null) {
                    s12Var2.X();
                    break;
                }
                break;
            case 6:
                float f10 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 >= 0) {
                        n12 D = chatActivityEnterView.D();
                        chatActivityEnterView.U2 = D;
                        k71 d = k71.d(chatActivityEnterView.U);
                        String str = chatActivityEnterView.T2.link;
                        String str2 = D.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = D.b;
                        az1 az1Var = new az1(chatActivityEnterView, (byte) 8);
                        TL_account.TL_businessChatLink c2 = d.c(str);
                        if (c2 != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList3;
                            tL_inputBusinessChatLink.title = c2.title;
                            d.b(c2, tL_inputBusinessChatLink, az1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.f0;
                        if (numberTextView != null) {
                            an.F3(3.5f, numberTextView, null);
                            try {
                                chatActivityEnterView.f0.performHapticFeedback(3, 2);
                                break;
                            } catch (Exception unused2) {
                                return;
                            }
                        }
                    }
                }
                break;
            case 7:
                float f11 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.W0.getVisibility() == 0 && chatActivityEnterView.W0.getAlpha() == 1.0f && !chatActivityEnterView.c4) {
                    if (!chatActivityEnterView.r3 || (o02Var = chatActivityEnterView.I0) == null || !o02Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.R(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (i12Var = chatActivityEnterView.Y0) != null) {
                                i12Var.M(false);
                            }
                        } else if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.Y0.M(true);
                        }
                        if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.g2(!chatActivityEnterView.r4, true, false, true);
                            break;
                        }
                    }
                }
                break;
            case 8:
                float f12 = ChatActivityEnterView.s9;
                chatActivityEnterView.s1();
                break;
            case 9:
                float f13 = ChatActivityEnterView.s9;
                yr0 yr0Var = chatActivityEnterView.p0;
                boolean z4 = yr0Var.w;
                yr0Var.setOpened(!z4);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.N0()) {
                    if (!z4) {
                        if (!chatActivityEnterView.a1 && !chatActivityEnterView.b1) {
                            chatActivityEnterView.y1();
                            break;
                        } else {
                            an.i3(new az1(chatActivityEnterView, (byte) 22), 275L);
                            chatActivityEnterView.Q0(false);
                            break;
                        }
                    }
                } else {
                    m02 m02Var = chatActivityEnterView.q0;
                    if (z4) {
                        if (m02Var != null) {
                            m02Var.c();
                            break;
                        }
                    } else {
                        if (m02Var == null) {
                            m02 m02Var2 = new m02(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.q0 = m02Var2;
                            cw cwVar = m02Var2.c;
                            chatActivityEnterView.getContext();
                            cwVar.setLayoutManager(new vh6());
                            cw cwVar2 = chatActivityEnterView.q0.c;
                            xr0 xr0Var = new xr0();
                            xr0Var.c = new ArrayList();
                            xr0Var.d = new ArrayList();
                            xr0Var.e = new ArrayList();
                            chatActivityEnterView.r0 = xr0Var;
                            cwVar2.setAdapter(xr0Var);
                            chatActivityEnterView.q0.c.setOnItemClickListener(new n02(chatActivityEnterView));
                            chatActivityEnterView.q0.c.setOnItemLongClickListener(new c02(chatActivityEnterView));
                            chatActivityEnterView.q0.setClipToPadding(false);
                            chatActivityEnterView.e2.addView(chatActivityEnterView.q0, hyg.e(-1, -1, 80));
                            chatActivityEnterView.q0.setVisibility(8);
                            dv6 dv6Var = chatActivityEnterView.V8;
                            if (dv6Var != null) {
                                chatActivityEnterView.r0.E(dv6Var);
                            }
                            chatActivityEnterView.B2();
                        }
                        m02 m02Var3 = chatActivityEnterView.q0;
                        if (m02Var3.getVisibility() != 0) {
                            m02Var3.setVisibility(0);
                            m02Var3.c.B0(0);
                            m02Var3.n = true;
                            m02Var3.f = false;
                            break;
                        } else if (m02Var3.f) {
                            m02Var3.f = false;
                            m02Var3.a();
                            m02Var3.d(false);
                            break;
                        }
                    }
                }
                break;
            case 10:
                float f14 = ChatActivityEnterView.s9;
                chatActivityEnterView.w1();
                break;
            case 11:
                float f15 = ChatActivityEnterView.s9;
                chatActivityEnterView.w1();
                break;
            case 12:
                float f16 = ChatActivityEnterView.s9;
                o02 o02Var6 = chatActivityEnterView.I0;
                String obj2 = o02Var6 != null ? o02Var6.getText().toString() : "";
                int indexOf = obj2.indexOf(32);
                if (indexOf != -1 && indexOf != obj2.length() - 1) {
                    chatActivityEnterView.setFieldText(obj2.substring(0, indexOf + 1));
                    break;
                } else {
                    chatActivityEnterView.setFieldText("");
                    break;
                }
                break;
            case 13:
                float f17 = ChatActivityEnterView.s9;
                j02 j02Var = chatActivityEnterView.R0;
                if (j02Var != null && j02Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                dl.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new a02(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                break;
            case 14:
                float f18 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                j02 j02Var2 = chatActivityEnterView3.R0;
                if (j02Var2 != null && j02Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                break;
            case 15:
                float f19 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                j02 j02Var3 = chatActivityEnterView4.R0;
                if (j02Var3 != null && j02Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                break;
            case 16:
                float f20 = ChatActivityEnterView.s9;
                hj7 hj7Var = chatActivityEnterView.P0;
                if (hj7Var == null || hj7Var.x0) {
                    AnimatorSet animatorSet = chatActivityEnterView.l3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.j0 == null) {
                        chatActivityEnterView.K1();
                        break;
                    }
                }
                break;
            case 17:
                float f21 = ChatActivityEnterView.s9;
                AnimatorSet animatorSet2 = chatActivityEnterView.l3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.U1;
                    int[] iArr3 = chatActivityEnterView.T1;
                    if (!chatActivityEnterView.M1 || chatActivityEnterView.W1 || (km9Var = chatActivityEnterView.l1) == null || chatActivityEnterView.T3 == null || km9Var.getVisibility() != 0 || chatActivityEnterView.l1.getWidth() <= 0 || (ti9Var = chatActivityEnterView.k1) == null) {
                        chatActivityEnterView.H1();
                        break;
                    } else if (chatActivityEnterView.l1.V0 == null) {
                        ti9Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.l1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                        chatActivityEnterView.D5 = null;
                        float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - an.M(3.0f);
                        chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                        pz1 pz1Var = chatActivityEnterView.j2;
                        if (pz1Var != null) {
                            pz1Var.invalidate();
                        }
                        an.i3(new wk1(chatActivityEnterView, tL_document, (byte) 26), 100L);
                        try {
                            chatActivityEnterView.k1.performHapticFeedback(3, 2);
                        } catch (Exception unused4) {
                        }
                        l lVar = chatActivityEnterView.G2;
                        if (lVar != null) {
                            lVar.invalidate();
                        }
                        chatActivityEnterView.K5 = 0.0f;
                        chatActivityEnterView.J5 = 0.0f;
                        ValueAnimator valueAnimator = chatActivityEnterView.I5;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.I5 = ofFloat2;
                        ofFloat2.setDuration(160L);
                        chatActivityEnterView.I5.setInterpolator(c93.g);
                        chatActivityEnterView.I5.addUpdateListener(new iy1(chatActivityEnterView, b3));
                        chatActivityEnterView.I5.start();
                        xse xseVar = chatActivityEnterView.u1;
                        if (xseVar != null && (mseVar = xseVar.R) != null && mseVar.T) {
                            mseVar.T = false;
                            mseVar.h0 = -1;
                            mseVar.invalidate();
                        }
                        km9 km9Var2 = chatActivityEnterView.l1;
                        d02 d02Var = new d02(chatActivityEnterView);
                        RectF rectF = km9Var2.i0;
                        wdb wdbVar = km9Var2.L0;
                        if (km9Var2.V0 == null && !km9Var2.Z0) {
                            int width2 = km9Var2.getWidth();
                            int height2 = km9Var2.getHeight();
                            if (!km9Var2.g0 || width2 <= 0 || height2 <= 0) {
                                d02Var.a();
                                break;
                            } else {
                                km9Var2.setPlaying(false);
                                km9Var2.s0 = false;
                                km9Var2.c0 = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f22 = width2;
                                    rectF.set(0.0f, 0.0f, f22, height2);
                                    km9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i11 = width2;
                                    int i12 = height2;
                                    km9Var2.c1 = km9Var2.f();
                                    km9Var2.b1 = width < f22 / 2.0f;
                                    int max = Math.max(1, Math.round(an.p * 0.75f));
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < i12; i14 += max) {
                                        for (int i15 = 0; i15 < i11; i15 += max) {
                                            int i16 = iArr4[(i14 * i11) + i15];
                                            if ((i16 >>> 24) > 60) {
                                                if (km9Var2.e(i16)) {
                                                    i13++;
                                                } else {
                                                    i6++;
                                                }
                                            }
                                        }
                                    }
                                    float f23 = i13 > 1100 ? 1100.0f / i13 : 1.0f;
                                    float min = i6 > 0 ? Math.min(1.0f, 360.0f / i6) : 0.0f;
                                    wdbVar.a();
                                    wdbVar.T = 0.0f;
                                    wdbVar.S = 0.0f;
                                    wdbVar.e(km9Var2.c1);
                                    wdbVar.b = wdb.l(fqd.u0(fqd.Je, km9Var2.a), km9Var2.c1);
                                    float f24 = an.p;
                                    int i17 = 0;
                                    int i18 = 0;
                                    int i19 = 0;
                                    while (i17 < i12) {
                                        int i20 = 0;
                                        while (i20 < i11) {
                                            int i21 = iArr4[(i17 * i11) + i20];
                                            int i22 = i11;
                                            float f25 = f23;
                                            if ((i21 >>> 24) > 60) {
                                                i19++;
                                                int i23 = i19 * 7;
                                                if (km9.c(i23 + 3) <= (km9Var2.e(i21) ? f25 : min)) {
                                                    float f26 = km9Var2.b1 ? i20 / f22 : 1.0f - (i20 / f22);
                                                    float c3 = (((km9.c(i23 + 13) * 0.04f) + (0.42f * f26)) * 760.0f) / 1000.0f;
                                                    float c4 = km9.c(i23 + 11);
                                                    float c5 = km9.c(i23 + 12);
                                                    float f27 = c4 - 0.5f;
                                                    i5 = i12;
                                                    float f28 = max;
                                                    i3 = max;
                                                    float f29 = (f27 * f28) + i20;
                                                    float f30 = i17;
                                                    i4 = i17;
                                                    float f31 = c5 - 0.5f;
                                                    float f32 = (f31 * f28) + f30;
                                                    f2 = min;
                                                    float g = wr1.g(c4, 0.25f, 0.25f, width - f29, f29);
                                                    f = height;
                                                    km9Var2.L0.j(f29, f32, g, Math.min(f32, f) - (((km9.c(i23 + 14) * 9.0f) + 3.0f) * f24), w50.y(f31, 4.0f, f24, width), w50.y(f27, 4.0f, f24, f), uwb.A(f26, 0.3f, 0.8f, (km9.c(i23 + 15) * 0.2f) + 0.45f), c3);
                                                    i18++;
                                                    i20 += i3;
                                                    height = f;
                                                    f23 = f25;
                                                    min = f2;
                                                    i11 = i22;
                                                    i12 = i5;
                                                    max = i3;
                                                    i17 = i4;
                                                }
                                            }
                                            f = height;
                                            i3 = max;
                                            i4 = i17;
                                            i5 = i12;
                                            f2 = min;
                                            i20 += i3;
                                            height = f;
                                            f23 = f25;
                                            min = f2;
                                            i11 = i22;
                                            i12 = i5;
                                            max = i3;
                                            i17 = i4;
                                        }
                                        i17 += max;
                                        f23 = f23;
                                    }
                                    km9Var2.V0 = createBitmap;
                                    km9Var2.W0 = i18;
                                    km9Var2.Y0 = d02Var;
                                    km9Var2.X0 = SystemClock.uptimeMillis();
                                    km9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    d02Var.a();
                                    return;
                                }
                            }
                        }
                    }
                }
                break;
            case 18:
                float f33 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    o02 o02Var7 = chatActivityEnterView.I0;
                    if (o02Var7 != null) {
                        o02Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.f3 != null) {
                    if (!chatActivityEnterView.Z0() || chatActivityEnterView.X2 != 1) {
                        chatActivityEnterView.o2(1, 1, true, true);
                    } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 1) {
                        chatActivityEnterView.o2(0, 1, true, false);
                    }
                } else if (chatActivityEnterView.h3) {
                    chatActivityEnterView.setFieldText("/");
                    o02 o02Var8 = chatActivityEnterView.I0;
                    if (o02Var8 != null) {
                        o02Var8.requestFocus();
                    }
                    chatActivityEnterView.u1();
                }
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.g2(false, false, false, true);
                    break;
                }
                break;
            case 19:
                float f34 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.q9 == 3 && (s12Var = chatActivityEnterView.R3) != null) {
                    s12Var.W0();
                    break;
                }
                break;
            case 20:
                a(view);
                break;
            case 21:
                float f35 = ChatActivityEnterView.s9;
                chatActivityEnterView.x0();
                break;
            default:
                float f36 = ChatActivityEnterView.s9;
                s12 s12Var3 = chatActivityEnterView.R3;
                if (s12Var3 != null && !s12Var3.d()) {
                    s12 s12Var4 = chatActivityEnterView.R3;
                    z12 z12Var = chatActivityEnterView.J0;
                    s12Var4.I0(z12Var, ((j4b) z12Var.c).getText(), true);
                    break;
                }
                break;
        }
    }
}
