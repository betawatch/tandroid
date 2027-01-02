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
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.NumberTextView;
import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fv1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ fv1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = rd7.w1(chatActivityEnterView.U).d4.edit();
        if (el0.e(chatActivityEnterView.H3.z8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (rd7.w1(chatActivityEnterView.U).r4.U0.f && rd7.w1(chatActivityEnterView.U).r4.T0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        x8d c2 = rd7.w1(chatActivityEnterView.U).c2(yhf.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().z8 == null || !chatActivityEnterView.getParentFragment().z8.display_gifts_button) && (c2 == null || !c2.display_gifts_button)) {
            pm.W3(chatActivityEnterView.C2, false);
        }
        w8d l = chatActivityEnterView.getParentFragment().l();
        if (l == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().z8 != null && el0.d(chatActivityEnterView.getParentFragment().z8.birthday);
        bf bfVar = new bf(3, null, chatActivityEnterView.getContext());
        bfVar.r(200L);
        bfVar.setOnCancelListener(new ju0(chatActivityEnterView, cp0.l(chatActivityEnterView.U, null, new jv1(chatActivityEnterView, bfVar, l, z, (byte) 0)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        ylc ylcVar;
        int i;
        int i2;
        byte b;
        char c;
        boolean z;
        boolean z2;
        ay1 ay1Var;
        hx1 hx1Var;
        w69 w69Var;
        p39 p39Var;
        float f;
        int i3;
        int i4;
        int i5;
        float f2;
        jwf jwfVar;
        iy1 iy1Var;
        byte b2 = this.a;
        byte b3 = 6;
        int i6 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f3 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.m0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.l0();
                    on3 on3Var = chatActivityEnterView.m1;
                    if (on3Var == null || !on3Var.s()) {
                        on3 on3Var2 = chatActivityEnterView.m1;
                        if (on3Var2 != null && on3Var2.r()) {
                            hx1 hx1Var2 = chatActivityEnterView.I0;
                            if (hx1Var2 != null) {
                                hx1Var2.setText("");
                            }
                            chatActivityEnterView.m1.n();
                        }
                    } else {
                        on3 on3Var3 = chatActivityEnterView.m1;
                        if (on3Var3.s0 && on3Var3.s()) {
                            on3Var3.w();
                        }
                    }
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.x3 = false;
                        chatActivityEnterView.a2 = 0L;
                        chatActivityEnterView.L2(2, true);
                        break;
                    }
                }
                break;
            case 1:
                float f4 = ChatActivityEnterView.s9;
                kb kbVar = chatActivityEnterView.b0;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.H0();
                    break;
                }
                break;
            case 2:
                float f5 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                ku1 ku1Var = chatActivityEnterView2.H3;
                byte b4 = 19;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.a1()) {
                    if (chatActivityEnterView2.R3.w() > pm.M(20.0f)) {
                        int v0 = chatActivityEnterView2.R3.v0();
                        int w = chatActivityEnterView2.R3.w();
                        if (w <= pm.M(20.0f)) {
                            v0 += w;
                        }
                        if (chatActivityEnterView2.a1) {
                            v0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (v0 < pm.M(200.0f)) {
                            chatActivityEnterView2.y0 = new xu1(chatActivityEnterView2, (byte) 20);
                            chatActivityEnterView2.W();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.R3.S() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        yw1 yw1Var = chatActivityEnterView2.u0;
                        if (yw1Var != null) {
                            yw1Var.e = false;
                            yw1Var.l(new eoa[0]);
                            break;
                        } else {
                            rd7 w1 = rd7.w1(chatActivityEnterView2.U);
                            if (chatActivityEnterView2.o9) {
                                ylcVar = chatActivityEnterView2.R3.z();
                            } else {
                                rd7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                                nlb P0 = rd7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                                r14 = P0;
                                ylcVar = P0 != 0 ? P0.default_send_as : null;
                            }
                            if (ylcVar == null && chatActivityEnterView2.R3.S() != null && !chatActivityEnterView2.R3.S().peers.isEmpty()) {
                                ylcVar = chatActivityEnterView2.R3.S().peers.get(0).peer;
                            }
                            ylc ylcVar2 = ylcVar;
                            boolean V = lc2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                            if (chatActivityEnterView2.o9) {
                            } else {
                                ku1Var.getParentLayout().getOverlayContainerView();
                            }
                            yw1 yw1Var2 = new yw1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, ylcVar2, chatActivityEnterView2.R3.S(), new eg(chatActivityEnterView2, r14, w1, b4), chatActivityEnterView2.N4);
                            chatActivityEnterView2.u0 = yw1Var2;
                            yw1Var2.e = true;
                            yw1Var2.c = (short) 220;
                            yw1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.u0.setClippingEnabled(true);
                            chatActivityEnterView2.u0.setFocusable(true);
                            chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.u0.setInputMethodMode(2);
                            chatActivityEnterView2.u0.setSoftInputMode(0);
                            chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.u0.b = false;
                            int i7 = -pm.M(4.0f);
                            int[] iArr = new int[2];
                            if (!pm.S1() || ku1Var == null) {
                                i = i7;
                            } else {
                                ku1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i7;
                            }
                            int v02 = chatActivityEnterView2.R3.v0();
                            int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                            int w2 = chatActivityEnterView2.R3.w();
                            if (w2 <= pm.M(20.0f)) {
                                v02 += w2;
                            }
                            if (chatActivityEnterView2.a1) {
                                v02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i7 << 1) + v02) - ((ku1Var == null || !ku1Var.isInBubbleMode()) ? pm.m : 0)) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i7) - pm.M(2.0f);
                            } else {
                                int i8 = (ku1Var == null || !ku1Var.isInBubbleMode()) ? pm.m : 0;
                                chatActivityEnterView2.u0.p.getLayoutParams().height = ((v02 - i8) - pm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i8;
                            }
                            final yw1 yw1Var3 = chatActivityEnterView2.u0;
                            View view2 = yw1Var3.v;
                            a89 a89Var = yw1Var3.w;
                            ylc ylcVar3 = yw1Var3.s;
                            y6a y6aVar = yw1Var3.p;
                            ks5 ks5Var = yw1Var3.u;
                            ArrayList arrayList = yw1Var3.A;
                            int size = arrayList.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object obj = arrayList.get(i9);
                                i9++;
                                ((eoa) obj).d();
                            }
                            arrayList.clear();
                            ks5Var.setPivotX(pm.M(8.0f));
                            ks5Var.setPivotY(ks5Var.getMeasuredHeight() - pm.M(8.0f));
                            y6aVar.setPivotX(0.0f);
                            y6aVar.setPivotY(0.0f);
                            ArrayList<luc> arrayList2 = yw1Var3.t.peers;
                            if (ylcVar3 != null) {
                                int M = pm.M(54.0f);
                                c = 2;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                int i10 = 0;
                                while (i10 < arrayList2.size()) {
                                    ylc ylcVar4 = arrayList2.get(i10).peer;
                                    View view3 = view2;
                                    a89 a89Var2 = a89Var;
                                    long j = ylcVar4.channel_id;
                                    if (j == 0 || j != ylcVar3.channel_id) {
                                        long j2 = ylcVar4.user_id;
                                        if (j2 == 0 || j2 != ylcVar3.user_id) {
                                            long j3 = ylcVar4.chat_id;
                                            if (j3 == 0 || j3 != ylcVar3.chat_id) {
                                                i10++;
                                                view2 = view3;
                                                a89Var = a89Var2;
                                            }
                                        }
                                    }
                                    yw1Var3.x.g1(i10, (size2 - ((arrayList2.size() - 2) * M)) + pm.M(7.0f) + ((i10 == arrayList2.size() + (-1) || a89Var2.getMeasuredHeight() >= size2) ? 0 : a89Var2.getMeasuredHeight() % M));
                                    if (a89Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                c = 2;
                            }
                            ks5Var.setScaleX(0.25f);
                            ks5Var.setScaleY(0.25f);
                            y6aVar.setAlpha(0.25f);
                            eoa eoaVar = new eoa(ks5Var, eoa.q);
                            eoaVar.m = op1.k(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            eoaVar.b(new gt3() { // from class: w6a
                                @Override // gt3
                                public final void a(eoa eoaVar2, float f6, float f7) {
                                    byte b6 = b5;
                                    yw1 yw1Var4 = yw1Var3;
                                    switch (b6) {
                                        case 0:
                                            yw1Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            yw1Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            eoa eoaVar2 = new eoa(ks5Var, eoa.r);
                            eoaVar2.m = op1.k(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            eoaVar2.b(new gt3() { // from class: w6a
                                @Override // gt3
                                public final void a(eoa eoaVar22, float f6, float f7) {
                                    byte b62 = b6;
                                    yw1 yw1Var4 = yw1Var3;
                                    switch (b62) {
                                        case 0:
                                            yw1Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            yw1Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            et3 et3Var = eoa.v;
                            eoa eoaVar3 = new eoa(ks5Var, et3Var);
                            eoaVar3.m = op1.k(1.0f, 750.0f, 1.0f);
                            eoa eoaVar4 = new eoa(y6aVar, et3Var);
                            eoaVar4.m = op1.k(1.0f, 750.0f, 1.0f);
                            eoa[] eoaVarArr = new eoa[4];
                            eoaVarArr[0] = eoaVar;
                            eoaVarArr[1] = eoaVar2;
                            eoaVarArr[c] = eoaVar3;
                            eoaVarArr[3] = eoaVar4;
                            for (eoa eoaVar5 : Arrays.asList(eoaVarArr)) {
                                arrayList.add(eoaVar5);
                                eoaVar5.a(new a31(yw1Var3, eoaVar5, (byte) 6));
                                eoaVar5.h();
                            }
                            yw1 yw1Var4 = chatActivityEnterView2.u0;
                            chatActivityEnterView2.w0 = i;
                            chatActivityEnterView2.x0 = i2;
                            yw1Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.t0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.v0 = new xu1(chatActivityEnterView2, (byte) 19);
                    if (chatActivityEnterView2.o9) {
                        chatActivityEnterView2.S0(true, false, true);
                        break;
                    } else {
                        chatActivityEnterView2.S0(true, true, true);
                        break;
                    }
                }
                break;
            case 3:
                float f6 = ChatActivityEnterView.s9;
                ku1 ku1Var2 = chatActivityEnterView.H3;
                hw1 hw1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.t0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f7 = chatActivityEnterView.E0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new zm1(chatActivityEnterView, f7, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f7, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(q33.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    kb kbVar2 = chatActivityEnterView.b0;
                    if (kbVar2 == null || !kbVar2.f) {
                        if (hw1Var.x) {
                            uv5 uv5Var = chatActivityEnterView.Q8;
                            if (uv5Var != null) {
                                uv5Var.v();
                                chatActivityEnterView.Q8 = null;
                                break;
                            } else {
                                hx1 hx1Var3 = chatActivityEnterView.I0;
                                if (hx1Var3 != null && ku1Var2 != null) {
                                    hx1Var3.m();
                                    FrameLayout frameLayout = chatActivityEnterView.e2;
                                    uv5 uv5Var2 = new uv5(frameLayout != null ? frameLayout : chatActivityEnterView, chatActivityEnterView.N4, hw1Var, false, false, true);
                                    uv5Var2.p0 = pm.M(280.0f);
                                    ku1.M6(new a47(uv5Var2, chatActivityEnterView.I0), ku1Var2.h, true, true, true, true);
                                    uv5Var2.l0 = true;
                                    uv5Var2.p = new qi1(chatActivityEnterView, uv5Var2, (byte) 28);
                                    chatActivityEnterView.Q8 = uv5Var2;
                                    uv5Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.E0) {
                            chatActivityEnterView.q2();
                            break;
                        } else if (chatActivityEnterView.a1() && chatActivityEnterView.X2 == 0) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.g2(0, true);
                                ay1 ay1Var2 = chatActivityEnterView.Y0;
                                if (ay1Var2 != null) {
                                    ay1Var2.r(false);
                                }
                                hx1 hx1Var4 = chatActivityEnterView.I0;
                                if (hx1Var4 != null) {
                                    hx1Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.r4) {
                                chatActivityEnterView.h2(false, true, false, true);
                                chatActivityEnterView.d4 = true;
                                pm.i3(new tv1(chatActivityEnterView, (byte) 7), 200L);
                                break;
                            } else {
                                chatActivityEnterView.w1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.p2(1, 0, true, true);
                            ay1 ay1Var3 = chatActivityEnterView.Y0;
                            hx1 hx1Var5 = chatActivityEnterView.I0;
                            boolean z3 = hx1Var5 != null && hx1Var5.length() > 0;
                            if (ku1Var2 != null) {
                                yh5 yh5Var = ku1Var2.R1;
                                if (yh5Var != null) {
                                    if (yh5Var.c0) {
                                        yh5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ku1Var2.R1 = null;
                                if (z2) {
                                    z = true;
                                    ay1Var3.A(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            ay1Var3.A(z3, z);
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
                iy1 iy1Var2 = chatActivityEnterView.R3;
                if (iy1Var2 != null) {
                    iy1Var2.n0();
                    break;
                }
                break;
            case 6:
                float f10 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 >= 0) {
                        yg2 D = chatActivityEnterView.D();
                        chatActivityEnterView.U2 = D;
                        r51 d = r51.d(chatActivityEnterView.U);
                        String str = chatActivityEnterView.T2.link;
                        String str2 = (String) D.b;
                        ArrayList<wcc> arrayList3 = (ArrayList) D.c;
                        tv1 tv1Var = new tv1(chatActivityEnterView, (byte) 8);
                        cib c2 = d.c(str);
                        if (c2 != null) {
                            dyb dybVar = new dyb();
                            dybVar.message = str2;
                            dybVar.entities = arrayList3;
                            dybVar.title = c2.title;
                            d.b(c2, dybVar, tv1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.f0;
                        if (numberTextView != null) {
                            pm.F3(3.5f, numberTextView, null);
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
                    if (!chatActivityEnterView.r3 || (hx1Var = chatActivityEnterView.I0) == null || !hx1Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.g2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (ay1Var = chatActivityEnterView.Y0) != null) {
                                ay1Var.N(false);
                            }
                        } else if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.Y0.N(true);
                        }
                        if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.h2(!chatActivityEnterView.r4, true, false, true);
                            break;
                        }
                    }
                }
                break;
            case 8:
                float f12 = ChatActivityEnterView.s9;
                chatActivityEnterView.t1();
                break;
            case 9:
                float f13 = ChatActivityEnterView.s9;
                pq0 pq0Var = chatActivityEnterView.p0;
                boolean z4 = pq0Var.w;
                pq0Var.setOpened(!z4);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.N0()) {
                    if (!z4) {
                        if (!chatActivityEnterView.a1 && !chatActivityEnterView.b1) {
                            chatActivityEnterView.z1();
                            break;
                        } else {
                            pm.i3(new tv1(chatActivityEnterView, (byte) 22), 275L);
                            chatActivityEnterView.R0(false);
                            break;
                        }
                    }
                } else {
                    gx1 gx1Var = chatActivityEnterView.q0;
                    if (z4) {
                        if (gx1Var != null) {
                            gx1Var.c();
                            break;
                        }
                    } else {
                        if (gx1Var == null) {
                            gx1 gx1Var2 = new gx1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.q0 = gx1Var2;
                            pv pvVar = gx1Var2.c;
                            chatActivityEnterView.getContext();
                            pvVar.setLayoutManager(new h66());
                            pv pvVar2 = chatActivityEnterView.q0.c;
                            oq0 oq0Var = new oq0();
                            oq0Var.d = new ArrayList();
                            oq0Var.e = new ArrayList();
                            oq0Var.f = new ArrayList();
                            chatActivityEnterView.r0 = oq0Var;
                            pvVar2.setAdapter(oq0Var);
                            chatActivityEnterView.q0.c.setOnItemClickListener(new kf1(chatActivityEnterView, (byte) 1));
                            chatActivityEnterView.q0.c.setOnItemLongClickListener(new ww1(chatActivityEnterView));
                            chatActivityEnterView.q0.setClipToPadding(false);
                            chatActivityEnterView.e2.addView(chatActivityEnterView.q0, f2i.e(-1, -1, 80));
                            chatActivityEnterView.q0.setVisibility(8);
                            xj6 xj6Var = chatActivityEnterView.V8;
                            if (xj6Var != null) {
                                chatActivityEnterView.r0.F(xj6Var);
                            }
                            chatActivityEnterView.C2();
                        }
                        gx1 gx1Var3 = chatActivityEnterView.q0;
                        if (gx1Var3.getVisibility() != 0) {
                            gx1Var3.setVisibility(0);
                            gx1Var3.c.B0(0);
                            gx1Var3.n = true;
                            gx1Var3.f = false;
                            break;
                        } else if (gx1Var3.f) {
                            gx1Var3.f = false;
                            gx1Var3.a();
                            gx1Var3.d(false);
                            break;
                        }
                    }
                }
                break;
            case 10:
                float f14 = ChatActivityEnterView.s9;
                chatActivityEnterView.x1();
                break;
            case 11:
                float f15 = ChatActivityEnterView.s9;
                chatActivityEnterView.x1();
                break;
            case 12:
                float f16 = ChatActivityEnterView.s9;
                hx1 hx1Var6 = chatActivityEnterView.I0;
                String obj2 = hx1Var6 != null ? hx1Var6.getText().toString() : "";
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
                dx1 dx1Var = chatActivityEnterView.R0;
                if (dx1Var != null && dx1Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                sk.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new uw1(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                break;
            case 14:
                float f18 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                dx1 dx1Var2 = chatActivityEnterView3.R0;
                if (dx1Var2 != null && dx1Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.M1(true, 2147483646, 0, 0L, true);
                break;
            case 15:
                float f19 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                dx1 dx1Var3 = chatActivityEnterView4.R0;
                if (dx1Var3 != null && dx1Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.M1(false, 0, 0, 0L, true);
                break;
            case 16:
                float f20 = ChatActivityEnterView.s9;
                h77 h77Var = chatActivityEnterView.P0;
                if (h77Var == null || h77Var.x0) {
                    AnimatorSet animatorSet = chatActivityEnterView.l3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.j0 == null) {
                        chatActivityEnterView.L1();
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
                    if (!chatActivityEnterView.M1 || chatActivityEnterView.W1 || (w69Var = chatActivityEnterView.l1) == null || chatActivityEnterView.T3 == null || w69Var.getVisibility() != 0 || chatActivityEnterView.l1.getWidth() <= 0 || (p39Var = chatActivityEnterView.k1) == null) {
                        chatActivityEnterView.I1();
                        break;
                    } else if (chatActivityEnterView.l1.V0 == null) {
                        p39Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.l1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        rsb rsbVar = chatActivityEnterView.T3;
                        chatActivityEnterView.D5 = null;
                        float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - pm.M(3.0f);
                        chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                        jw1 jw1Var = chatActivityEnterView.j2;
                        if (jw1Var != null) {
                            jw1Var.invalidate();
                        }
                        pm.i3(new qi1(chatActivityEnterView, rsbVar, (byte) 26), 100L);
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
                        chatActivityEnterView.I5.setInterpolator(q33.g);
                        chatActivityEnterView.I5.addUpdateListener(new zu1(chatActivityEnterView, b3));
                        chatActivityEnterView.I5.start();
                        twf twfVar = chatActivityEnterView.u1;
                        if (twfVar != null && (jwfVar = twfVar.R) != null && jwfVar.T) {
                            jwfVar.T = false;
                            jwfVar.h0 = -1;
                            jwfVar.invalidate();
                        }
                        w69 w69Var2 = chatActivityEnterView.l1;
                        xw1 xw1Var = new xw1(chatActivityEnterView);
                        RectF rectF = w69Var2.i0;
                        qta qtaVar = w69Var2.L0;
                        if (w69Var2.V0 == null && !w69Var2.Z0) {
                            int width2 = w69Var2.getWidth();
                            int height2 = w69Var2.getHeight();
                            if (!w69Var2.g0 || width2 <= 0 || height2 <= 0) {
                                xw1Var.a();
                                break;
                            } else {
                                w69Var2.setPlaying(false);
                                w69Var2.s0 = false;
                                w69Var2.c0 = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f22 = width2;
                                    rectF.set(0.0f, 0.0f, f22, height2);
                                    w69Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i11 = width2;
                                    int i12 = height2;
                                    w69Var2.c1 = w69Var2.f();
                                    w69Var2.b1 = width < f22 / 2.0f;
                                    int max = Math.max(1, Math.round(pm.p * 0.75f));
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < i12; i14 += max) {
                                        for (int i15 = 0; i15 < i11; i15 += max) {
                                            int i16 = iArr4[(i14 * i11) + i15];
                                            if ((i16 >>> 24) > 60) {
                                                if (w69Var2.e(i16)) {
                                                    i13++;
                                                } else {
                                                    i6++;
                                                }
                                            }
                                        }
                                    }
                                    float f23 = i13 > 1100 ? 1100.0f / i13 : 1.0f;
                                    float min = i6 > 0 ? Math.min(1.0f, 360.0f / i6) : 0.0f;
                                    qtaVar.a();
                                    qtaVar.T = 0.0f;
                                    qtaVar.S = 0.0f;
                                    qtaVar.e(w69Var2.c1);
                                    qtaVar.b = qta.l(eve.u0(eve.Je, w69Var2.a), w69Var2.c1);
                                    float f24 = pm.p;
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
                                                if (w69.c(i23 + 3) <= (w69Var2.e(i21) ? f25 : min)) {
                                                    float f26 = w69Var2.b1 ? i20 / f22 : 1.0f - (i20 / f22);
                                                    float c3 = (((w69.c(i23 + 13) * 0.04f) + (0.42f * f26)) * 760.0f) / 1000.0f;
                                                    float c4 = w69.c(i23 + 11);
                                                    float c5 = w69.c(i23 + 12);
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
                                                    float g = op1.g(c4, 0.25f, 0.25f, width - f29, f29);
                                                    f = height;
                                                    w69Var2.L0.j(f29, f32, g, Math.min(f32, f) - (((w69.c(i23 + 14) * 9.0f) + 3.0f) * f24), b50.y(f31, 4.0f, f24, width), b50.y(f27, 4.0f, f24, f), dja.z(f26, 0.3f, 0.8f, (w69.c(i23 + 15) * 0.2f) + 0.45f), c3);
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
                                    w69Var2.V0 = createBitmap;
                                    w69Var2.W0 = i18;
                                    w69Var2.Y0 = xw1Var;
                                    w69Var2.X0 = SystemClock.uptimeMillis();
                                    w69Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    xw1Var.a();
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
                    chatActivityEnterView.g2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    hx1 hx1Var7 = chatActivityEnterView.I0;
                    if (hx1Var7 != null) {
                        hx1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.f3 != null) {
                    if (!chatActivityEnterView.a1() || chatActivityEnterView.X2 != 1) {
                        chatActivityEnterView.p2(1, 1, true, true);
                    } else if (chatActivityEnterView.a1() && chatActivityEnterView.X2 == 1) {
                        chatActivityEnterView.p2(0, 1, true, false);
                    }
                } else if (chatActivityEnterView.h3) {
                    chatActivityEnterView.setFieldText("/");
                    hx1 hx1Var8 = chatActivityEnterView.I0;
                    if (hx1Var8 != null) {
                        hx1Var8.requestFocus();
                    }
                    chatActivityEnterView.v1();
                }
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.h2(false, false, false, true);
                    break;
                }
                break;
            case 19:
                float f34 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.q9 == 3 && (iy1Var = chatActivityEnterView.R3) != null) {
                    iy1Var.X0();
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
                iy1 iy1Var3 = chatActivityEnterView.R3;
                if (iy1Var3 != null && !iy1Var3.s()) {
                    iy1 iy1Var4 = chatActivityEnterView.R3;
                    py1 py1Var = chatActivityEnterView.J0;
                    iy1Var4.R0(py1Var, ((nka) py1Var.c).getText(), true);
                    break;
                }
                break;
        }
    }
}
