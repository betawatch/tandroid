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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ tw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = gj7.w1(chatActivityEnterView.U).d4.edit();
        if (ml0.e(chatActivityEnterView.H3.z8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (gj7.w1(chatActivityEnterView.U).r4.S0.f && gj7.w1(chatActivityEnterView.U).r4.R0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        rzc c2 = gj7.w1(chatActivityEnterView.U).c2(b6f.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().z8 == null || !chatActivityEnterView.getParentFragment().z8.display_gifts_button) && (c2 == null || !c2.display_gifts_button)) {
            nm.W3(chatActivityEnterView.C2, false);
        }
        qzc i = chatActivityEnterView.getParentFragment().i();
        if (i == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().z8 != null && ml0.d(chatActivityEnterView.getParentFragment().z8.birthday);
        ze zeVar = new ze(3, null, chatActivityEnterView.getContext());
        zeVar.r(200L);
        zeVar.setOnCancelListener(new xu0(chatActivityEnterView, mp0.l(chatActivityEnterView.U, null, new xw1(chatActivityEnterView, zeVar, i, z, (byte) 0)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        cic cicVar;
        int i;
        int i2;
        byte b;
        char c;
        boolean z;
        boolean z2;
        oz1 oz1Var;
        uy1 uy1Var;
        fe9 fe9Var;
        sa9 sa9Var;
        float f;
        int i3;
        int i4;
        int i5;
        float f2;
        nkf nkfVar;
        yz1 yz1Var;
        byte b2 = this.a;
        byte b3 = 6;
        int i6 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f3 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.m0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.l0();
                    mq3 mq3Var = chatActivityEnterView.m1;
                    if (mq3Var == null || !mq3Var.q()) {
                        mq3 mq3Var2 = chatActivityEnterView.m1;
                        if (mq3Var2 != null && mq3Var2.p()) {
                            uy1 uy1Var2 = chatActivityEnterView.I0;
                            if (uy1Var2 != null) {
                                uy1Var2.setText("");
                            }
                            chatActivityEnterView.m1.l();
                        }
                    } else {
                        mq3 mq3Var3 = chatActivityEnterView.m1;
                        if (mq3Var3.s0 && mq3Var3.q()) {
                            mq3Var3.t();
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
                ib ibVar = chatActivityEnterView.b0;
                if ((ibVar == null || !ibVar.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.z0();
                    break;
                }
                break;
            case 2:
                float f5 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                yv1 yv1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.Z0()) {
                    byte b4 = 19;
                    if (chatActivityEnterView2.R3.f() > nm.M(20.0f)) {
                        int g0 = chatActivityEnterView2.R3.g0();
                        int f6 = chatActivityEnterView2.R3.f();
                        if (f6 <= nm.M(20.0f)) {
                            g0 += f6;
                        }
                        if (chatActivityEnterView2.a1) {
                            g0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (g0 < nm.M(200.0f)) {
                            chatActivityEnterView2.y0 = new lw1(chatActivityEnterView2, (byte) 19);
                            chatActivityEnterView2.W();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.R3.q() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        ky1 ky1Var = chatActivityEnterView2.u0;
                        if (ky1Var != null) {
                            ky1Var.e = false;
                            ky1Var.l(new xxa[0]);
                            break;
                        } else {
                            gj7 w1 = gj7.w1(chatActivityEnterView2.U);
                            if (chatActivityEnterView2.o9) {
                                cicVar = chatActivityEnterView2.R3.g();
                            } else {
                                gj7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                                vub P0 = gj7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                                r14 = P0;
                                cicVar = P0 != 0 ? P0.default_send_as : null;
                            }
                            if (cicVar == null && chatActivityEnterView2.R3.q() != null && !chatActivityEnterView2.R3.q().peers.isEmpty()) {
                                cicVar = chatActivityEnterView2.R3.q().peers.get(0).peer;
                            }
                            cic cicVar2 = cicVar;
                            boolean V = pe2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                            if (chatActivityEnterView2.o9) {
                            } else {
                                yv1Var.getParentLayout().getOverlayContainerView();
                            }
                            ky1 ky1Var2 = new ky1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, cicVar2, chatActivityEnterView2.R3.q(), new ag(chatActivityEnterView2, r14, w1, b4), chatActivityEnterView2.N4);
                            chatActivityEnterView2.u0 = ky1Var2;
                            ky1Var2.e = true;
                            ky1Var2.c = (short) 220;
                            ky1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.u0.setClippingEnabled(true);
                            chatActivityEnterView2.u0.setFocusable(true);
                            chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(nm.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.u0.setInputMethodMode(2);
                            chatActivityEnterView2.u0.setSoftInputMode(0);
                            chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.u0.b = false;
                            int i7 = -nm.M(4.0f);
                            int[] iArr = new int[2];
                            if (!nm.S1() || yv1Var == null) {
                                i = i7;
                            } else {
                                yv1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i7;
                            }
                            int g02 = chatActivityEnterView2.R3.g0();
                            int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                            int f7 = chatActivityEnterView2.R3.f();
                            if (f7 <= nm.M(20.0f)) {
                                g02 += f7;
                            }
                            if (chatActivityEnterView2.a1) {
                                g02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i7 << 1) + g02) - ((yv1Var == null || !yv1Var.isInBubbleMode()) ? nm.m : 0)) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i7) - nm.M(2.0f);
                            } else {
                                int i8 = (yv1Var == null || !yv1Var.isInBubbleMode()) ? nm.m : 0;
                                chatActivityEnterView2.u0.p.getLayoutParams().height = ((g02 - i8) - nm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i8;
                            }
                            final ky1 ky1Var3 = chatActivityEnterView2.u0;
                            View view2 = ky1Var3.v;
                            kf9 kf9Var = ky1Var3.w;
                            cic cicVar3 = ky1Var3.s;
                            zfa zfaVar = ky1Var3.p;
                            sx5 sx5Var = ky1Var3.u;
                            ArrayList arrayList = ky1Var3.A;
                            int size = arrayList.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object obj = arrayList.get(i9);
                                i9++;
                                ((xxa) obj).d();
                            }
                            arrayList.clear();
                            sx5Var.setPivotX(nm.M(8.0f));
                            sx5Var.setPivotY(sx5Var.getMeasuredHeight() - nm.M(8.0f));
                            zfaVar.setPivotX(0.0f);
                            zfaVar.setPivotY(0.0f);
                            ArrayList<snc> arrayList2 = ky1Var3.t.peers;
                            if (cicVar3 != null) {
                                int M = nm.M(54.0f);
                                c = 2;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                int i10 = 0;
                                while (i10 < arrayList2.size()) {
                                    cic cicVar4 = arrayList2.get(i10).peer;
                                    View view3 = view2;
                                    kf9 kf9Var2 = kf9Var;
                                    long j = cicVar4.channel_id;
                                    if (j == 0 || j != cicVar3.channel_id) {
                                        long j2 = cicVar4.user_id;
                                        if (j2 == 0 || j2 != cicVar3.user_id) {
                                            long j3 = cicVar4.chat_id;
                                            if (j3 == 0 || j3 != cicVar3.chat_id) {
                                                i10++;
                                                view2 = view3;
                                                kf9Var = kf9Var2;
                                            }
                                        }
                                    }
                                    ky1Var3.x.g1(i10, (size2 - ((arrayList2.size() - 2) * M)) + nm.M(7.0f) + ((i10 == arrayList2.size() + (-1) || kf9Var2.getMeasuredHeight() >= size2) ? 0 : kf9Var2.getMeasuredHeight() % M));
                                    if (kf9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                c = 2;
                            }
                            sx5Var.setScaleX(0.25f);
                            sx5Var.setScaleY(0.25f);
                            zfaVar.setAlpha(0.25f);
                            xxa xxaVar = new xxa(sx5Var, xxa.q);
                            xxaVar.m = mq1.k(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            xxaVar.b(new fw3() { // from class: xfa
                                @Override // fw3
                                public final void a(xxa xxaVar2, float f8, float f9) {
                                    byte b6 = b5;
                                    ky1 ky1Var4 = ky1Var3;
                                    switch (b6) {
                                        case 0:
                                            ky1Var4.p.setScaleX(1.0f / f8);
                                            break;
                                        default:
                                            ky1Var4.p.setScaleY(1.0f / f8);
                                            break;
                                    }
                                }
                            });
                            xxa xxaVar2 = new xxa(sx5Var, xxa.r);
                            xxaVar2.m = mq1.k(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            xxaVar2.b(new fw3() { // from class: xfa
                                @Override // fw3
                                public final void a(xxa xxaVar22, float f8, float f9) {
                                    byte b62 = b6;
                                    ky1 ky1Var4 = ky1Var3;
                                    switch (b62) {
                                        case 0:
                                            ky1Var4.p.setScaleX(1.0f / f8);
                                            break;
                                        default:
                                            ky1Var4.p.setScaleY(1.0f / f8);
                                            break;
                                    }
                                }
                            });
                            dw3 dw3Var = xxa.v;
                            xxa xxaVar3 = new xxa(sx5Var, dw3Var);
                            xxaVar3.m = mq1.k(1.0f, 750.0f, 1.0f);
                            xxa xxaVar4 = new xxa(zfaVar, dw3Var);
                            xxaVar4.m = mq1.k(1.0f, 750.0f, 1.0f);
                            xxa[] xxaVarArr = new xxa[4];
                            xxaVarArr[0] = xxaVar;
                            xxaVarArr[1] = xxaVar2;
                            xxaVarArr[c] = xxaVar3;
                            xxaVarArr[3] = xxaVar4;
                            for (xxa xxaVar5 : Arrays.asList(xxaVarArr)) {
                                arrayList.add(xxaVar5);
                                xxaVar5.a(new q31(ky1Var3, xxaVar5, (byte) 6));
                                xxaVar5.h();
                            }
                            ky1 ky1Var4 = chatActivityEnterView2.u0;
                            chatActivityEnterView2.w0 = i;
                            chatActivityEnterView2.x0 = i2;
                            ky1Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.t0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.v0 = new lw1(chatActivityEnterView2, (byte) 18);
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
                float f8 = ChatActivityEnterView.s9;
                yv1 yv1Var2 = chatActivityEnterView.H3;
                ux1 ux1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.t0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f9 = chatActivityEnterView.E0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new ao1(chatActivityEnterView, f9, (byte) 1));
                        chatActivityEnterView.b7.addListener(new t7(chatActivityEnterView, f9, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(h63.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    ib ibVar2 = chatActivityEnterView.b0;
                    if (ibVar2 == null || !ibVar2.f) {
                        if (ux1Var.x) {
                            g16 g16Var = chatActivityEnterView.Q8;
                            if (g16Var != null) {
                                g16Var.v();
                                chatActivityEnterView.Q8 = null;
                                break;
                            } else {
                                uy1 uy1Var3 = chatActivityEnterView.I0;
                                if (uy1Var3 != null && yv1Var2 != null) {
                                    uy1Var3.m();
                                    FrameLayout frameLayout = chatActivityEnterView.e2;
                                    g16 g16Var2 = new g16(frameLayout != null ? frameLayout : chatActivityEnterView, chatActivityEnterView.N4, ux1Var, false, false, true);
                                    g16Var2.p0 = nm.M(280.0f);
                                    yv1.M6(new e97(g16Var2, chatActivityEnterView.I0), yv1Var2.h, true, true, true, true);
                                    g16Var2.l0 = true;
                                    g16Var2.p = new nj1(chatActivityEnterView, g16Var2, (byte) 28);
                                    chatActivityEnterView.Q8 = g16Var2;
                                    g16Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.E0) {
                            chatActivityEnterView.p2();
                            break;
                        } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                oz1 oz1Var2 = chatActivityEnterView.Y0;
                                if (oz1Var2 != null) {
                                    oz1Var2.r(false);
                                }
                                uy1 uy1Var4 = chatActivityEnterView.I0;
                                if (uy1Var4 != null) {
                                    uy1Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.r4) {
                                chatActivityEnterView.g2(false, true, false, true);
                                chatActivityEnterView.d4 = true;
                                nm.i3(new hx1(chatActivityEnterView, (byte) 7), 200L);
                                break;
                            } else {
                                chatActivityEnterView.v1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.o2(1, 0, true, true);
                            oz1 oz1Var3 = chatActivityEnterView.Y0;
                            uy1 uy1Var5 = chatActivityEnterView.I0;
                            boolean z3 = uy1Var5 != null && uy1Var5.length() > 0;
                            if (yv1Var2 != null) {
                                ym5 ym5Var = yv1Var2.R1;
                                if (ym5Var != null) {
                                    if (ym5Var.c0) {
                                        ym5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                yv1Var2.R1 = null;
                                if (z2) {
                                    z = true;
                                    oz1Var3.A(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            oz1Var3.A(z3, z);
                        }
                    }
                }
                break;
            case 4:
                float f10 = ChatActivityEnterView.s9;
                ib ibVar3 = chatActivityEnterView.b0;
                if ((ibVar3 == null || !ibVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.u1();
                    break;
                }
                break;
            case 5:
                float f11 = ChatActivityEnterView.s9;
                yz1 yz1Var2 = chatActivityEnterView.R3;
                if (yz1Var2 != null) {
                    yz1Var2.U();
                    break;
                }
                break;
            case 6:
                float f12 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 >= 0) {
                        tz1 D = chatActivityEnterView.D();
                        chatActivityEnterView.U2 = D;
                        i61 d = i61.d(chatActivityEnterView.U);
                        String str = chatActivityEnterView.T2.link;
                        String str2 = D.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = D.b;
                        hx1 hx1Var = new hx1(chatActivityEnterView, (byte) 8);
                        wrb c2 = d.c(str);
                        if (c2 != null) {
                            d2c d2cVar = new d2c();
                            d2cVar.message = str2;
                            d2cVar.entities = arrayList3;
                            d2cVar.title = c2.title;
                            d.b(c2, d2cVar, hx1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.f0;
                        if (numberTextView != null) {
                            nm.F3(3.5f, numberTextView, null);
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
                float f13 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.W0.getVisibility() == 0 && chatActivityEnterView.W0.getAlpha() == 1.0f && !chatActivityEnterView.c4) {
                    if (!chatActivityEnterView.r3 || (uy1Var = chatActivityEnterView.I0) == null || !uy1Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (oz1Var = chatActivityEnterView.Y0) != null) {
                                oz1Var.N(false);
                            }
                        } else if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.Y0.N(true);
                        }
                        if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.g2(!chatActivityEnterView.r4, true, false, true);
                            break;
                        }
                    }
                }
                break;
            case 8:
                float f14 = ChatActivityEnterView.s9;
                chatActivityEnterView.s1();
                break;
            case 9:
                float f15 = ChatActivityEnterView.s9;
                ar0 ar0Var = chatActivityEnterView.p0;
                boolean z4 = ar0Var.w;
                ar0Var.setOpened(!z4);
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
                            nm.i3(new hx1(chatActivityEnterView, (byte) 22), 275L);
                            chatActivityEnterView.Q0(false);
                            break;
                        }
                    }
                } else {
                    sy1 sy1Var = chatActivityEnterView.q0;
                    if (z4) {
                        if (sy1Var != null) {
                            sy1Var.c();
                            break;
                        }
                    } else {
                        if (sy1Var == null) {
                            sy1 sy1Var2 = new sy1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.q0 = sy1Var2;
                            ov ovVar = sy1Var2.c;
                            chatActivityEnterView.getContext();
                            ovVar.setLayoutManager(new tb6());
                            ov ovVar2 = chatActivityEnterView.q0.c;
                            zq0 zq0Var = new zq0();
                            zq0Var.d = new ArrayList();
                            zq0Var.e = new ArrayList();
                            zq0Var.f = new ArrayList();
                            chatActivityEnterView.r0 = zq0Var;
                            ovVar2.setAdapter(zq0Var);
                            chatActivityEnterView.q0.c.setOnItemClickListener(new ty1(chatActivityEnterView));
                            chatActivityEnterView.q0.c.setOnItemLongClickListener(new iy1(chatActivityEnterView));
                            chatActivityEnterView.q0.setClipToPadding(false);
                            chatActivityEnterView.e2.addView(chatActivityEnterView.q0, nqh.e(-1, -1, 80));
                            chatActivityEnterView.q0.setVisibility(8);
                            xo6 xo6Var = chatActivityEnterView.V8;
                            if (xo6Var != null) {
                                chatActivityEnterView.r0.E(xo6Var);
                            }
                            chatActivityEnterView.B2();
                        }
                        sy1 sy1Var3 = chatActivityEnterView.q0;
                        if (sy1Var3.getVisibility() != 0) {
                            sy1Var3.setVisibility(0);
                            sy1Var3.c.B0(0);
                            sy1Var3.n = true;
                            sy1Var3.f = false;
                            break;
                        } else if (sy1Var3.f) {
                            sy1Var3.f = false;
                            sy1Var3.a();
                            sy1Var3.d(false);
                            break;
                        }
                    }
                }
                break;
            case 10:
                float f16 = ChatActivityEnterView.s9;
                chatActivityEnterView.w1();
                break;
            case 11:
                float f17 = ChatActivityEnterView.s9;
                chatActivityEnterView.w1();
                break;
            case 12:
                float f18 = ChatActivityEnterView.s9;
                uy1 uy1Var6 = chatActivityEnterView.I0;
                String obj2 = uy1Var6 != null ? uy1Var6.getText().toString() : "";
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
                float f19 = ChatActivityEnterView.s9;
                py1 py1Var = chatActivityEnterView.R0;
                if (py1Var != null && py1Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                qk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new gy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                break;
            case 14:
                float f20 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                py1 py1Var2 = chatActivityEnterView3.R0;
                if (py1Var2 != null && py1Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                break;
            case 15:
                float f21 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                py1 py1Var3 = chatActivityEnterView4.R0;
                if (py1Var3 != null && py1Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                break;
            case 16:
                float f22 = ChatActivityEnterView.s9;
                vc7 vc7Var = chatActivityEnterView.P0;
                if (vc7Var == null || vc7Var.x0) {
                    AnimatorSet animatorSet = chatActivityEnterView.l3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.j0 == null) {
                        chatActivityEnterView.K1();
                        break;
                    }
                }
                break;
            case 17:
                float f23 = ChatActivityEnterView.s9;
                AnimatorSet animatorSet2 = chatActivityEnterView.l3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.U1;
                    int[] iArr3 = chatActivityEnterView.T1;
                    if (!chatActivityEnterView.M1 || chatActivityEnterView.W1 || (fe9Var = chatActivityEnterView.l1) == null || chatActivityEnterView.T3 == null || fe9Var.getVisibility() != 0 || chatActivityEnterView.l1.getWidth() <= 0 || (sa9Var = chatActivityEnterView.k1) == null) {
                        chatActivityEnterView.H1();
                        break;
                    } else if (chatActivityEnterView.l1.V0 == null) {
                        sa9Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.l1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                        chatActivityEnterView.D5 = null;
                        float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - nm.M(3.0f);
                        chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                        vx1 vx1Var = chatActivityEnterView.j2;
                        if (vx1Var != null) {
                            vx1Var.invalidate();
                        }
                        nm.i3(new nj1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                        chatActivityEnterView.I5.setInterpolator(h63.g);
                        chatActivityEnterView.I5.addUpdateListener(new pw1(chatActivityEnterView, b3));
                        chatActivityEnterView.I5.start();
                        ykf ykfVar = chatActivityEnterView.u1;
                        if (ykfVar != null && (nkfVar = ykfVar.R) != null && nkfVar.T) {
                            nkfVar.T = false;
                            nkfVar.h0 = -1;
                            nkfVar.invalidate();
                        }
                        fe9 fe9Var2 = chatActivityEnterView.l1;
                        jy1 jy1Var = new jy1(chatActivityEnterView);
                        RectF rectF = fe9Var2.i0;
                        r3b r3bVar = fe9Var2.L0;
                        if (fe9Var2.V0 == null && !fe9Var2.Z0) {
                            int width2 = fe9Var2.getWidth();
                            int height2 = fe9Var2.getHeight();
                            if (!fe9Var2.g0 || width2 <= 0 || height2 <= 0) {
                                jy1Var.a();
                                break;
                            } else {
                                fe9Var2.setPlaying(false);
                                fe9Var2.s0 = false;
                                fe9Var2.c0 = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f24 = width2;
                                    rectF.set(0.0f, 0.0f, f24, height2);
                                    fe9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i11 = width2;
                                    int i12 = height2;
                                    fe9Var2.c1 = fe9Var2.f();
                                    fe9Var2.b1 = width < f24 / 2.0f;
                                    int max = Math.max(1, Math.round(nm.p * 0.75f));
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < i12; i14 += max) {
                                        for (int i15 = 0; i15 < i11; i15 += max) {
                                            int i16 = iArr4[(i14 * i11) + i15];
                                            if ((i16 >>> 24) > 60) {
                                                if (fe9Var2.e(i16)) {
                                                    i13++;
                                                } else {
                                                    i6++;
                                                }
                                            }
                                        }
                                    }
                                    float f25 = i13 > 1100 ? 1100.0f / i13 : 1.0f;
                                    float min = i6 > 0 ? Math.min(1.0f, 360.0f / i6) : 0.0f;
                                    r3bVar.a();
                                    r3bVar.T = 0.0f;
                                    r3bVar.S = 0.0f;
                                    r3bVar.e(fe9Var2.c1);
                                    r3bVar.b = r3b.l(aje.u0(aje.Je, fe9Var2.a), fe9Var2.c1);
                                    float f26 = nm.p;
                                    int i17 = 0;
                                    int i18 = 0;
                                    int i19 = 0;
                                    while (i17 < i12) {
                                        int i20 = 0;
                                        while (i20 < i11) {
                                            int i21 = iArr4[(i17 * i11) + i20];
                                            int i22 = i11;
                                            float f27 = f25;
                                            if ((i21 >>> 24) > 60) {
                                                i19++;
                                                int i23 = i19 * 7;
                                                if (fe9.c(i23 + 3) <= (fe9Var2.e(i21) ? f27 : min)) {
                                                    float f28 = fe9Var2.b1 ? i20 / f24 : 1.0f - (i20 / f24);
                                                    float c3 = (((fe9.c(i23 + 13) * 0.04f) + (0.42f * f28)) * 760.0f) / 1000.0f;
                                                    float c4 = fe9.c(i23 + 11);
                                                    float c5 = fe9.c(i23 + 12);
                                                    float f29 = c4 - 0.5f;
                                                    i5 = i12;
                                                    float f30 = max;
                                                    i3 = max;
                                                    float f31 = (f29 * f30) + i20;
                                                    float f32 = i17;
                                                    i4 = i17;
                                                    float f33 = c5 - 0.5f;
                                                    float f34 = (f33 * f30) + f32;
                                                    f2 = min;
                                                    float g = mq1.g(c4, 0.25f, 0.25f, width - f31, f31);
                                                    f = height;
                                                    fe9Var2.L0.j(f31, f34, g, Math.min(f34, f) - (((fe9.c(i23 + 14) * 9.0f) + 3.0f) * f26), h50.y(f33, 4.0f, f26, width), h50.y(f29, 4.0f, f26, f), emb.A(f28, 0.3f, 0.8f, (fe9.c(i23 + 15) * 0.2f) + 0.45f), c3);
                                                    i18++;
                                                    i20 += i3;
                                                    height = f;
                                                    f25 = f27;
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
                                            f25 = f27;
                                            min = f2;
                                            i11 = i22;
                                            i12 = i5;
                                            max = i3;
                                            i17 = i4;
                                        }
                                        i17 += max;
                                        f25 = f25;
                                    }
                                    fe9Var2.V0 = createBitmap;
                                    fe9Var2.W0 = i18;
                                    fe9Var2.Y0 = jy1Var;
                                    fe9Var2.X0 = SystemClock.uptimeMillis();
                                    fe9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    jy1Var.a();
                                    return;
                                }
                            }
                        }
                    }
                }
                break;
            case 18:
                float f35 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    uy1 uy1Var7 = chatActivityEnterView.I0;
                    if (uy1Var7 != null) {
                        uy1Var7.requestFocus();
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
                    uy1 uy1Var8 = chatActivityEnterView.I0;
                    if (uy1Var8 != null) {
                        uy1Var8.requestFocus();
                    }
                    chatActivityEnterView.u1();
                }
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.g2(false, false, false, true);
                    break;
                }
                break;
            case 19:
                float f36 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.q9 == 3 && (yz1Var = chatActivityEnterView.R3) != null) {
                    yz1Var.J0();
                    break;
                }
                break;
            case 20:
                a(view);
                break;
            case 21:
                float f37 = ChatActivityEnterView.s9;
                chatActivityEnterView.x0();
                break;
            default:
                float f38 = ChatActivityEnterView.s9;
                yz1 yz1Var3 = chatActivityEnterView.R3;
                if (yz1Var3 != null && !yz1Var3.d()) {
                    yz1 yz1Var4 = chatActivityEnterView.R3;
                    f02 f02Var = chatActivityEnterView.J0;
                    yz1Var4.D0(f02Var, ((hua) f02Var.c).getText(), true);
                    break;
                }
                break;
        }
    }
}
