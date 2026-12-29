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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
        SharedPreferences.Editor edit = mk7.w1(chatActivityEnterView.U).d4.edit();
        if (ml0.e(chatActivityEnterView.H3.z8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (mk7.w1(chatActivityEnterView.U).r4.U0.f && mk7.w1(chatActivityEnterView.U).r4.T0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        l2d c2 = mk7.w1(chatActivityEnterView.U).c2(t9f.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().z8 == null || !chatActivityEnterView.getParentFragment().z8.display_gifts_button) && (c2 == null || !c2.display_gifts_button)) {
            nm.W3(chatActivityEnterView.C2, false);
        }
        k2d i = chatActivityEnterView.getParentFragment().i();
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
        ukc ukcVar;
        int i;
        int i2;
        byte b;
        char c;
        boolean z;
        boolean z2;
        pz1 pz1Var;
        vy1 vy1Var;
        xf9 xf9Var;
        lc9 lc9Var;
        float f;
        int i3;
        int i4;
        int i5;
        float f2;
        iof iofVar;
        zz1 zz1Var;
        byte b2 = this.a;
        byte b3 = 6;
        int i6 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f3 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.m0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.l0();
                    nq3 nq3Var = chatActivityEnterView.m1;
                    if (nq3Var == null || !nq3Var.q()) {
                        nq3 nq3Var2 = chatActivityEnterView.m1;
                        if (nq3Var2 != null && nq3Var2.p()) {
                            vy1 vy1Var2 = chatActivityEnterView.I0;
                            if (vy1Var2 != null) {
                                vy1Var2.setText("");
                            }
                            chatActivityEnterView.m1.m();
                        }
                    } else {
                        nq3 nq3Var3 = chatActivityEnterView.m1;
                        if (nq3Var3.s0 && nq3Var3.q()) {
                            nq3Var3.u();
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
                    chatActivityEnterView.R3.A0();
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
                        int i0 = chatActivityEnterView2.R3.i0();
                        int f6 = chatActivityEnterView2.R3.f();
                        if (f6 <= nm.M(20.0f)) {
                            i0 += f6;
                        }
                        if (chatActivityEnterView2.a1) {
                            i0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (i0 < nm.M(200.0f)) {
                            chatActivityEnterView2.y0 = new lw1(chatActivityEnterView2, (byte) 19);
                            chatActivityEnterView2.X();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.R3.q() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        ly1 ly1Var = chatActivityEnterView2.u0;
                        if (ly1Var != null) {
                            ly1Var.e = false;
                            ly1Var.l(new sza[0]);
                            break;
                        } else {
                            mk7 w1 = mk7.w1(chatActivityEnterView2.U);
                            if (chatActivityEnterView2.o9) {
                                ukcVar = chatActivityEnterView2.R3.g();
                            } else {
                                mk7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                                dxb P0 = mk7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                                r14 = P0;
                                ukcVar = P0 != 0 ? P0.default_send_as : null;
                            }
                            if (ukcVar == null && chatActivityEnterView2.R3.q() != null && !chatActivityEnterView2.R3.q().peers.isEmpty()) {
                                ukcVar = chatActivityEnterView2.R3.q().peers.get(0).peer;
                            }
                            ukc ukcVar2 = ukcVar;
                            boolean V = qe2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                            if (chatActivityEnterView2.o9) {
                            } else {
                                yv1Var.getParentLayout().getOverlayContainerView();
                            }
                            ly1 ly1Var2 = new ly1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, ukcVar2, chatActivityEnterView2.R3.q(), new ag(chatActivityEnterView2, r14, w1, b4), chatActivityEnterView2.N4);
                            chatActivityEnterView2.u0 = ly1Var2;
                            ly1Var2.e = true;
                            ly1Var2.c = (short) 220;
                            ly1Var2.setOutsideTouchable(true);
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
                            int i02 = chatActivityEnterView2.R3.i0();
                            int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                            int f7 = chatActivityEnterView2.R3.f();
                            if (f7 <= nm.M(20.0f)) {
                                i02 += f7;
                            }
                            if (chatActivityEnterView2.a1) {
                                i02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i7 << 1) + i02) - ((yv1Var == null || !yv1Var.isInBubbleMode()) ? nm.m : 0)) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i7) - nm.M(2.0f);
                            } else {
                                int i8 = (yv1Var == null || !yv1Var.isInBubbleMode()) ? nm.m : 0;
                                chatActivityEnterView2.u0.p.getLayoutParams().height = ((i02 - i8) - nm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i8;
                            }
                            final ly1 ly1Var3 = chatActivityEnterView2.u0;
                            View view2 = ly1Var3.v;
                            ch9 ch9Var = ly1Var3.w;
                            ukc ukcVar3 = ly1Var3.s;
                            sha shaVar = ly1Var3.p;
                            tx5 tx5Var = ly1Var3.u;
                            ArrayList arrayList = ly1Var3.A;
                            int size = arrayList.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object obj = arrayList.get(i9);
                                i9++;
                                ((sza) obj).d();
                            }
                            arrayList.clear();
                            tx5Var.setPivotX(nm.M(8.0f));
                            tx5Var.setPivotY(tx5Var.getMeasuredHeight() - nm.M(8.0f));
                            shaVar.setPivotX(0.0f);
                            shaVar.setPivotY(0.0f);
                            ArrayList<kqc> arrayList2 = ly1Var3.t.peers;
                            if (ukcVar3 != null) {
                                int M = nm.M(54.0f);
                                c = 2;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                int i10 = 0;
                                while (i10 < arrayList2.size()) {
                                    ukc ukcVar4 = arrayList2.get(i10).peer;
                                    View view3 = view2;
                                    ch9 ch9Var2 = ch9Var;
                                    long j = ukcVar4.channel_id;
                                    if (j == 0 || j != ukcVar3.channel_id) {
                                        long j2 = ukcVar4.user_id;
                                        if (j2 == 0 || j2 != ukcVar3.user_id) {
                                            long j3 = ukcVar4.chat_id;
                                            if (j3 == 0 || j3 != ukcVar3.chat_id) {
                                                i10++;
                                                view2 = view3;
                                                ch9Var = ch9Var2;
                                            }
                                        }
                                    }
                                    ly1Var3.x.g1(i10, (size2 - ((arrayList2.size() - 2) * M)) + nm.M(7.0f) + ((i10 == arrayList2.size() + (-1) || ch9Var2.getMeasuredHeight() >= size2) ? 0 : ch9Var2.getMeasuredHeight() % M));
                                    if (ch9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                c = 2;
                            }
                            tx5Var.setScaleX(0.25f);
                            tx5Var.setScaleY(0.25f);
                            shaVar.setAlpha(0.25f);
                            sza szaVar = new sza(tx5Var, sza.q);
                            szaVar.m = oq1.k(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            szaVar.b(new gw3() { // from class: qha
                                @Override // gw3
                                public final void a(sza szaVar2, float f8, float f9) {
                                    byte b6 = b5;
                                    ly1 ly1Var4 = ly1Var3;
                                    switch (b6) {
                                        case 0:
                                            ly1Var4.p.setScaleX(1.0f / f8);
                                            break;
                                        default:
                                            ly1Var4.p.setScaleY(1.0f / f8);
                                            break;
                                    }
                                }
                            });
                            sza szaVar2 = new sza(tx5Var, sza.r);
                            szaVar2.m = oq1.k(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            szaVar2.b(new gw3() { // from class: qha
                                @Override // gw3
                                public final void a(sza szaVar22, float f8, float f9) {
                                    byte b62 = b6;
                                    ly1 ly1Var4 = ly1Var3;
                                    switch (b62) {
                                        case 0:
                                            ly1Var4.p.setScaleX(1.0f / f8);
                                            break;
                                        default:
                                            ly1Var4.p.setScaleY(1.0f / f8);
                                            break;
                                    }
                                }
                            });
                            ew3 ew3Var = sza.v;
                            sza szaVar3 = new sza(tx5Var, ew3Var);
                            szaVar3.m = oq1.k(1.0f, 750.0f, 1.0f);
                            sza szaVar4 = new sza(shaVar, ew3Var);
                            szaVar4.m = oq1.k(1.0f, 750.0f, 1.0f);
                            sza[] szaVarArr = new sza[4];
                            szaVarArr[0] = szaVar;
                            szaVarArr[1] = szaVar2;
                            szaVarArr[c] = szaVar3;
                            szaVarArr[3] = szaVar4;
                            for (sza szaVar5 : Arrays.asList(szaVarArr)) {
                                arrayList.add(szaVar5);
                                szaVar5.a(new r31(ly1Var3, szaVar5, (byte) 6));
                                szaVar5.h();
                            }
                            ly1 ly1Var4 = chatActivityEnterView2.u0;
                            chatActivityEnterView2.w0 = i;
                            chatActivityEnterView2.x0 = i2;
                            ly1Var4.showAtLocation(view, 51, i, i2);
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
                vx1 vx1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.t0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f9 = chatActivityEnterView.E0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new bo1(chatActivityEnterView, f9, (byte) 1));
                        chatActivityEnterView.b7.addListener(new t7(chatActivityEnterView, f9, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(i63.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    ib ibVar2 = chatActivityEnterView.b0;
                    if (ibVar2 == null || !ibVar2.f) {
                        if (vx1Var.x) {
                            h16 h16Var = chatActivityEnterView.Q8;
                            if (h16Var != null) {
                                h16Var.v();
                                chatActivityEnterView.Q8 = null;
                                break;
                            } else {
                                vy1 vy1Var3 = chatActivityEnterView.I0;
                                if (vy1Var3 != null && yv1Var2 != null) {
                                    vy1Var3.m();
                                    FrameLayout frameLayout = chatActivityEnterView.e2;
                                    h16 h16Var2 = new h16(frameLayout != null ? frameLayout : chatActivityEnterView, chatActivityEnterView.N4, vx1Var, false, false, true);
                                    h16Var2.p0 = nm.M(280.0f);
                                    yv1.M6(new ka7(h16Var2, chatActivityEnterView.I0), yv1Var2.h, true, true, true, true);
                                    h16Var2.l0 = true;
                                    h16Var2.p = new oj1(chatActivityEnterView, h16Var2, (byte) 28);
                                    chatActivityEnterView.Q8 = h16Var2;
                                    h16Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.E0) {
                            chatActivityEnterView.p2();
                            break;
                        } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                pz1 pz1Var2 = chatActivityEnterView.Y0;
                                if (pz1Var2 != null) {
                                    pz1Var2.r(false);
                                }
                                vy1 vy1Var4 = chatActivityEnterView.I0;
                                if (vy1Var4 != null) {
                                    vy1Var4.requestFocus();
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
                            pz1 pz1Var3 = chatActivityEnterView.Y0;
                            vy1 vy1Var5 = chatActivityEnterView.I0;
                            boolean z3 = vy1Var5 != null && vy1Var5.length() > 0;
                            if (yv1Var2 != null) {
                                an5 an5Var = yv1Var2.R1;
                                if (an5Var != null) {
                                    if (an5Var.c0) {
                                        an5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                yv1Var2.R1 = null;
                                if (z2) {
                                    z = true;
                                    pz1Var3.A(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            pz1Var3.A(z3, z);
                        }
                    }
                }
                break;
            case 4:
                float f10 = ChatActivityEnterView.s9;
                ib ibVar3 = chatActivityEnterView.b0;
                if ((ibVar3 == null || !ibVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.v1();
                    break;
                }
                break;
            case 5:
                float f11 = ChatActivityEnterView.s9;
                zz1 zz1Var2 = chatActivityEnterView.R3;
                if (zz1Var2 != null) {
                    zz1Var2.U();
                    break;
                }
                break;
            case 6:
                float f12 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 >= 0) {
                        uz1 D = chatActivityEnterView.D();
                        chatActivityEnterView.U2 = D;
                        j61 d = j61.d(chatActivityEnterView.U);
                        String str = chatActivityEnterView.T2.link;
                        String str2 = D.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = D.b;
                        hx1 hx1Var = new hx1(chatActivityEnterView, (byte) 8);
                        eub c2 = d.c(str);
                        if (c2 != null) {
                            u4c u4cVar = new u4c();
                            u4cVar.message = str2;
                            u4cVar.entities = arrayList3;
                            u4cVar.title = c2.title;
                            d.b(c2, u4cVar, hx1Var);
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
                    if (!chatActivityEnterView.r3 || (vy1Var = chatActivityEnterView.I0) == null || !vy1Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (pz1Var = chatActivityEnterView.Y0) != null) {
                                pz1Var.N(false);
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
                    ty1 ty1Var = chatActivityEnterView.q0;
                    if (z4) {
                        if (ty1Var != null) {
                            ty1Var.c();
                            break;
                        }
                    } else {
                        if (ty1Var == null) {
                            ty1 ty1Var2 = new ty1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.q0 = ty1Var2;
                            ov ovVar = ty1Var2.c;
                            chatActivityEnterView.getContext();
                            ovVar.setLayoutManager(new xb6());
                            ov ovVar2 = chatActivityEnterView.q0.c;
                            zq0 zq0Var = new zq0();
                            zq0Var.d = new ArrayList();
                            zq0Var.e = new ArrayList();
                            zq0Var.f = new ArrayList();
                            chatActivityEnterView.r0 = zq0Var;
                            ovVar2.setAdapter(zq0Var);
                            chatActivityEnterView.q0.c.setOnItemClickListener(new uy1(chatActivityEnterView));
                            chatActivityEnterView.q0.c.setOnItemLongClickListener(new jy1(chatActivityEnterView));
                            chatActivityEnterView.q0.setClipToPadding(false);
                            chatActivityEnterView.e2.addView(chatActivityEnterView.q0, euh.e(-1, -1, 80));
                            chatActivityEnterView.q0.setVisibility(8);
                            sp6 sp6Var = chatActivityEnterView.V8;
                            if (sp6Var != null) {
                                chatActivityEnterView.r0.E(sp6Var);
                            }
                            chatActivityEnterView.B2();
                        }
                        ty1 ty1Var3 = chatActivityEnterView.q0;
                        if (ty1Var3.getVisibility() != 0) {
                            ty1Var3.setVisibility(0);
                            ty1Var3.c.B0(0);
                            ty1Var3.n = true;
                            ty1Var3.f = false;
                            break;
                        } else if (ty1Var3.f) {
                            ty1Var3.f = false;
                            ty1Var3.a();
                            ty1Var3.d(false);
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
                vy1 vy1Var6 = chatActivityEnterView.I0;
                String obj2 = vy1Var6 != null ? vy1Var6.getText().toString() : "";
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
                qy1 qy1Var = chatActivityEnterView.R0;
                if (qy1Var != null && qy1Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                qk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new hy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                break;
            case 14:
                float f20 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                qy1 qy1Var2 = chatActivityEnterView3.R0;
                if (qy1Var2 != null && qy1Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                break;
            case 15:
                float f21 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                qy1 qy1Var3 = chatActivityEnterView4.R0;
                if (qy1Var3 != null && qy1Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                break;
            case 16:
                float f22 = ChatActivityEnterView.s9;
                be7 be7Var = chatActivityEnterView.P0;
                if (be7Var == null || be7Var.x0) {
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
                    if (!chatActivityEnterView.M1 || chatActivityEnterView.W1 || (xf9Var = chatActivityEnterView.l1) == null || chatActivityEnterView.T3 == null || xf9Var.getVisibility() != 0 || chatActivityEnterView.l1.getWidth() <= 0 || (lc9Var = chatActivityEnterView.k1) == null) {
                        chatActivityEnterView.H1();
                        break;
                    } else if (chatActivityEnterView.l1.V0 == null) {
                        lc9Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.l1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                        chatActivityEnterView.D5 = null;
                        float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - nm.M(3.0f);
                        chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                        wx1 wx1Var = chatActivityEnterView.j2;
                        if (wx1Var != null) {
                            wx1Var.invalidate();
                        }
                        nm.i3(new oj1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                        chatActivityEnterView.I5.setInterpolator(i63.g);
                        chatActivityEnterView.I5.addUpdateListener(new pw1(chatActivityEnterView, b3));
                        chatActivityEnterView.I5.start();
                        sof sofVar = chatActivityEnterView.u1;
                        if (sofVar != null && (iofVar = sofVar.R) != null && iofVar.T) {
                            iofVar.T = false;
                            iofVar.h0 = -1;
                            iofVar.invalidate();
                        }
                        xf9 xf9Var2 = chatActivityEnterView.l1;
                        ky1 ky1Var = new ky1(chatActivityEnterView);
                        RectF rectF = xf9Var2.i0;
                        k5b k5bVar = xf9Var2.L0;
                        if (xf9Var2.V0 == null && !xf9Var2.Z0) {
                            int width2 = xf9Var2.getWidth();
                            int height2 = xf9Var2.getHeight();
                            if (!xf9Var2.g0 || width2 <= 0 || height2 <= 0) {
                                ky1Var.a();
                                break;
                            } else {
                                xf9Var2.setPlaying(false);
                                xf9Var2.s0 = false;
                                xf9Var2.c0 = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f24 = width2;
                                    rectF.set(0.0f, 0.0f, f24, height2);
                                    xf9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i11 = width2;
                                    int i12 = height2;
                                    xf9Var2.c1 = xf9Var2.f();
                                    xf9Var2.b1 = width < f24 / 2.0f;
                                    int max = Math.max(1, Math.round(nm.p * 0.75f));
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < i12; i14 += max) {
                                        for (int i15 = 0; i15 < i11; i15 += max) {
                                            int i16 = iArr4[(i14 * i11) + i15];
                                            if ((i16 >>> 24) > 60) {
                                                if (xf9Var2.e(i16)) {
                                                    i13++;
                                                } else {
                                                    i6++;
                                                }
                                            }
                                        }
                                    }
                                    float f25 = i13 > 1100 ? 1100.0f / i13 : 1.0f;
                                    float min = i6 > 0 ? Math.min(1.0f, 360.0f / i6) : 0.0f;
                                    k5bVar.a();
                                    k5bVar.T = 0.0f;
                                    k5bVar.S = 0.0f;
                                    k5bVar.e(xf9Var2.c1);
                                    k5bVar.b = k5b.l(yle.u0(yle.Je, xf9Var2.a), xf9Var2.c1);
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
                                                if (xf9.c(i23 + 3) <= (xf9Var2.e(i21) ? f27 : min)) {
                                                    float f28 = xf9Var2.b1 ? i20 / f24 : 1.0f - (i20 / f24);
                                                    float c3 = (((xf9.c(i23 + 13) * 0.04f) + (0.42f * f28)) * 760.0f) / 1000.0f;
                                                    float c4 = xf9.c(i23 + 11);
                                                    float c5 = xf9.c(i23 + 12);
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
                                                    float g = oq1.g(c4, 0.25f, 0.25f, width - f31, f31);
                                                    f = height;
                                                    xf9Var2.L0.j(f31, f34, g, Math.min(f34, f) - (((xf9.c(i23 + 14) * 9.0f) + 3.0f) * f26), h50.y(f33, 4.0f, f26, width), h50.y(f29, 4.0f, f26, f), mob.A(f28, 0.3f, 0.8f, (xf9.c(i23 + 15) * 0.2f) + 0.45f), c3);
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
                                    xf9Var2.V0 = createBitmap;
                                    xf9Var2.W0 = i18;
                                    xf9Var2.Y0 = ky1Var;
                                    xf9Var2.X0 = SystemClock.uptimeMillis();
                                    xf9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    ky1Var.a();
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
                    vy1 vy1Var7 = chatActivityEnterView.I0;
                    if (vy1Var7 != null) {
                        vy1Var7.requestFocus();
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
                    vy1 vy1Var8 = chatActivityEnterView.I0;
                    if (vy1Var8 != null) {
                        vy1Var8.requestFocus();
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
                if (chatActivityEnterView.q9 == 3 && (zz1Var = chatActivityEnterView.R3) != null) {
                    zz1Var.K0();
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
                zz1 zz1Var3 = chatActivityEnterView.R3;
                if (zz1Var3 != null && !zz1Var3.d()) {
                    zz1 zz1Var4 = chatActivityEnterView.R3;
                    g02 g02Var = chatActivityEnterView.J0;
                    zz1Var4.E0(g02Var, ((bwa) g02Var.c).getText(), true);
                    break;
                }
                break;
        }
    }
}
