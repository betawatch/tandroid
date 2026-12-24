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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ uy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = pq7.v1(chatActivityEnterView.U).d4.edit();
        if (km0.d(chatActivityEnterView.H3.y8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (pq7.v1(chatActivityEnterView.U).r4.R0.f && pq7.v1(chatActivityEnterView.U).r4.Q0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull b2 = pq7.v1(chatActivityEnterView.U).b2(hwc.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().y8 == null || !chatActivityEnterView.getParentFragment().y8.display_gifts_button) && (b2 == null || !b2.display_gifts_button)) {
            cn.V3(chatActivityEnterView.C2, false);
        }
        TLRPC.User j = chatActivityEnterView.getParentFragment().j();
        if (j == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().y8 != null && km0.e(chatActivityEnterView.getParentFragment().y8.birthday);
        ef efVar = new ef(3, null, chatActivityEnterView.getContext());
        efVar.r(200L);
        efVar.setOnCancelListener(new cw0(chatActivityEnterView, nq0.l(chatActivityEnterView.U, null, new yy1(chatActivityEnterView, efVar, j, z, (byte) 0)), (byte) 3));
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
        q12 q12Var;
        w02 w02Var;
        pn9 pn9Var;
        yj9 yj9Var;
        float f;
        int i3;
        int i4;
        int i5;
        float f2;
        vad vadVar;
        a22 a22Var;
        byte b2 = this.a;
        byte b3 = 6;
        int i6 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f3 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.l0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.k0();
                    ut3 ut3Var = chatActivityEnterView.m1;
                    if (ut3Var == null || !ut3Var.s()) {
                        ut3 ut3Var2 = chatActivityEnterView.m1;
                        if (ut3Var2 != null && ut3Var2.r()) {
                            w02 w02Var2 = chatActivityEnterView.I0;
                            if (w02Var2 != null) {
                                w02Var2.setText("");
                            }
                            chatActivityEnterView.m1.n();
                        }
                    } else {
                        ut3 ut3Var3 = chatActivityEnterView.m1;
                        if (ut3Var3.s0 && ut3Var3.s()) {
                            ut3Var3.v();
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
                    chatActivityEnterView.R3.H0();
                    break;
                }
                break;
            case 2:
                float f5 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                yx1 yx1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.Z0()) {
                    byte b4 = 19;
                    if (chatActivityEnterView2.R3.e() > cn.M(20.0f)) {
                        int w0 = chatActivityEnterView2.R3.w0();
                        int e = chatActivityEnterView2.R3.e();
                        if (e <= cn.M(20.0f)) {
                            w0 += e;
                        }
                        if (chatActivityEnterView2.a1) {
                            w0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (w0 < cn.M(200.0f)) {
                            chatActivityEnterView2.y0 = new my1(chatActivityEnterView2, b4);
                            chatActivityEnterView2.W();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.R3.r() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        m02 m02Var = chatActivityEnterView2.u0;
                        if (m02Var != null) {
                            m02Var.e = false;
                            m02Var.l(new g9b[0]);
                            break;
                        } else {
                            pq7 v1 = pq7.v1(chatActivityEnterView2.U);
                            if (chatActivityEnterView2.o9) {
                                peer = chatActivityEnterView2.R3.g();
                            } else {
                                pq7.v1(chatActivityEnterView2.U).N0(Long.valueOf(-chatActivityEnterView2.I3));
                                TLRPC.ChatFull O0 = pq7.v1(chatActivityEnterView2.U).O0(-chatActivityEnterView2.I3);
                                r14 = O0;
                                peer = O0 != 0 ? O0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.R3.r() != null && !chatActivityEnterView2.R3.r().peers.isEmpty()) {
                                peer = chatActivityEnterView2.R3.r().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = hh2.V(v1.N0(Long.valueOf(-chatActivityEnterView2.I3)));
                            if (chatActivityEnterView2.o9) {
                            } else {
                                yx1Var.getParentLayout().getOverlayContainerView();
                            }
                            m02 m02Var2 = new m02(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, v1, V, peer2, chatActivityEnterView2.R3.r(), new eg(chatActivityEnterView2, r14, v1, b4), chatActivityEnterView2.N4);
                            chatActivityEnterView2.u0 = m02Var2;
                            m02Var2.e = true;
                            m02Var2.c = (short) 220;
                            m02Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.u0.setClippingEnabled(true);
                            chatActivityEnterView2.u0.setFocusable(true);
                            chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.u0.setInputMethodMode(2);
                            chatActivityEnterView2.u0.setSoftInputMode(0);
                            chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.u0.b = false;
                            int i7 = -cn.M(4.0f);
                            int[] iArr = new int[2];
                            if (!cn.S1() || yx1Var == null) {
                                i = i7;
                            } else {
                                yx1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i7;
                            }
                            int w02 = chatActivityEnterView2.R3.w0();
                            int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                            int e2 = chatActivityEnterView2.R3.e();
                            if (e2 <= cn.M(20.0f)) {
                                w02 += e2;
                            }
                            if (chatActivityEnterView2.a1) {
                                w02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i7 << 1) + w02) - ((yx1Var == null || !yx1Var.isInBubbleMode()) ? cn.m : 0)) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i7) - cn.M(2.0f);
                            } else {
                                int i8 = (yx1Var == null || !yx1Var.isInBubbleMode()) ? cn.m : 0;
                                chatActivityEnterView2.u0.p.getLayoutParams().height = ((w02 - i8) - cn.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i8;
                            }
                            final m02 m02Var3 = chatActivityEnterView2.u0;
                            View view2 = m02Var3.v;
                            uo9 uo9Var = m02Var3.w;
                            TLRPC.Peer peer3 = m02Var3.s;
                            iqa iqaVar = m02Var3.p;
                            if6 if6Var = m02Var3.u;
                            ArrayList arrayList = m02Var3.A;
                            int size = arrayList.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object obj = arrayList.get(i9);
                                i9++;
                                ((g9b) obj).d();
                            }
                            arrayList.clear();
                            if6Var.setPivotX(cn.M(8.0f));
                            if6Var.setPivotY(if6Var.getMeasuredHeight() - cn.M(8.0f));
                            iqaVar.setPivotX(0.0f);
                            iqaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = m02Var3.t.peers;
                            if (peer3 != null) {
                                int M = cn.M(54.0f);
                                c = 2;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                int i10 = 0;
                                while (i10 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i10).peer;
                                    View view3 = view2;
                                    uo9 uo9Var2 = uo9Var;
                                    long j = peer4.channel_id;
                                    if (j == 0 || j != peer3.channel_id) {
                                        long j2 = peer4.user_id;
                                        if (j2 == 0 || j2 != peer3.user_id) {
                                            long j3 = peer4.chat_id;
                                            if (j3 == 0 || j3 != peer3.chat_id) {
                                                i10++;
                                                view2 = view3;
                                                uo9Var = uo9Var2;
                                            }
                                        }
                                    }
                                    m02Var3.x.g1(i10, (size2 - ((arrayList2.size() - 2) * M)) + cn.M(7.0f) + ((i10 == arrayList2.size() + (-1) || uo9Var2.getMeasuredHeight() >= size2) ? 0 : uo9Var2.getMeasuredHeight() % M));
                                    if (uo9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                c = 2;
                            }
                            if6Var.setScaleX(0.25f);
                            if6Var.setScaleY(0.25f);
                            iqaVar.setAlpha(0.25f);
                            g9b g9bVar = new g9b(if6Var, g9b.q);
                            g9bVar.m = ds1.k(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            g9bVar.b(new mz3() { // from class: gqa
                                @Override // mz3
                                public final void a(g9b g9bVar2, float f6, float f7) {
                                    byte b6 = b5;
                                    m02 m02Var4 = m02Var3;
                                    switch (b6) {
                                        case 0:
                                            m02Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            m02Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            g9b g9bVar2 = new g9b(if6Var, g9b.r);
                            g9bVar2.m = ds1.k(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            g9bVar2.b(new mz3() { // from class: gqa
                                @Override // mz3
                                public final void a(g9b g9bVar22, float f6, float f7) {
                                    byte b62 = b6;
                                    m02 m02Var4 = m02Var3;
                                    switch (b62) {
                                        case 0:
                                            m02Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            m02Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            kz3 kz3Var = g9b.v;
                            g9b g9bVar3 = new g9b(if6Var, kz3Var);
                            g9bVar3.m = ds1.k(1.0f, 750.0f, 1.0f);
                            g9b g9bVar4 = new g9b(iqaVar, kz3Var);
                            g9bVar4.m = ds1.k(1.0f, 750.0f, 1.0f);
                            g9b[] g9bVarArr = new g9b[4];
                            g9bVarArr[0] = g9bVar;
                            g9bVarArr[1] = g9bVar2;
                            g9bVarArr[c] = g9bVar3;
                            g9bVarArr[3] = g9bVar4;
                            for (g9b g9bVar5 : Arrays.asList(g9bVarArr)) {
                                arrayList.add(g9bVar5);
                                g9bVar5.a(new y41(m02Var3, g9bVar5, (byte) 6));
                                g9bVar5.h();
                            }
                            m02 m02Var4 = chatActivityEnterView2.u0;
                            chatActivityEnterView2.w0 = i;
                            chatActivityEnterView2.x0 = i2;
                            m02Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.t0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.v0 = new my1(chatActivityEnterView2, (byte) 18);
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
                yx1 yx1Var2 = chatActivityEnterView.H3;
                vz1 vz1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.s0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f7 = chatActivityEnterView.E0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new rp1(chatActivityEnterView, f7, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f7, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(m93.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    kb kbVar2 = chatActivityEnterView.b0;
                    if (kbVar2 == null || !kbVar2.f) {
                        if (vz1Var.x) {
                            g76 g76Var = chatActivityEnterView.Q8;
                            if (g76Var != null) {
                                g76Var.v();
                                chatActivityEnterView.Q8 = null;
                                break;
                            } else {
                                w02 w02Var3 = chatActivityEnterView.I0;
                                if (w02Var3 != null && yx1Var2 != null) {
                                    w02Var3.m();
                                    FrameLayout frameLayout = chatActivityEnterView.e2;
                                    g76 g76Var2 = new g76(frameLayout != null ? frameLayout : chatActivityEnterView, chatActivityEnterView.N4, vz1Var, false, false, true);
                                    g76Var2.p0 = cn.M(280.0f);
                                    yx1.L6(new lg7(g76Var2, chatActivityEnterView.I0), yx1Var2.h, true, true, true, true);
                                    g76Var2.l0 = true;
                                    g76Var2.p = new dl1(chatActivityEnterView, g76Var2, (byte) 28);
                                    chatActivityEnterView.Q8 = g76Var2;
                                    g76Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.E0) {
                            chatActivityEnterView.p2();
                            break;
                        } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                q12 q12Var2 = chatActivityEnterView.Y0;
                                if (q12Var2 != null) {
                                    q12Var2.r(false);
                                }
                                w02 w02Var4 = chatActivityEnterView.I0;
                                if (w02Var4 != null) {
                                    w02Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.r4) {
                                chatActivityEnterView.g2(false, true, false, true);
                                chatActivityEnterView.d4 = true;
                                cn.h3(new iz1(chatActivityEnterView, (byte) 7), 200L);
                                break;
                            } else {
                                chatActivityEnterView.v1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.o2(1, 0, true, true);
                            q12 q12Var3 = chatActivityEnterView.Y0;
                            w02 w02Var5 = chatActivityEnterView.I0;
                            boolean z3 = w02Var5 != null && w02Var5.length() > 0;
                            if (yx1Var2 != null) {
                                ws5 ws5Var = yx1Var2.R1;
                                if (ws5Var != null) {
                                    if (ws5Var.c0) {
                                        ws5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                yx1Var2.R1 = null;
                                if (z2) {
                                    z = true;
                                    q12Var3.B(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            q12Var3.B(z3, z);
                        }
                    }
                }
                break;
            case 4:
                float f8 = ChatActivityEnterView.s9;
                kb kbVar3 = chatActivityEnterView.b0;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.B1();
                    break;
                }
                break;
            case 5:
                float f9 = ChatActivityEnterView.s9;
                a22 a22Var2 = chatActivityEnterView.R3;
                if (a22Var2 != null) {
                    a22Var2.h0();
                    break;
                }
                break;
            case 6:
                float f10 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 >= 0) {
                        v12 E = chatActivityEnterView.E();
                        chatActivityEnterView.U2 = E;
                        r71 d = r71.d(chatActivityEnterView.U);
                        String str = chatActivityEnterView.T2.link;
                        String str2 = E.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = E.b;
                        iz1 iz1Var = new iz1(chatActivityEnterView, (byte) 8);
                        TL_account.TL_businessChatLink c2 = d.c(str);
                        if (c2 != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList3;
                            tL_inputBusinessChatLink.title = c2.title;
                            d.b(c2, tL_inputBusinessChatLink, iz1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.f0;
                        if (numberTextView != null) {
                            cn.E3(3.5f, numberTextView, null);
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
                    if (!chatActivityEnterView.r3 || (w02Var = chatActivityEnterView.I0) == null || !w02Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.z();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.R(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (q12Var = chatActivityEnterView.Y0) != null) {
                                q12Var.N(false);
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
                float f12 = ChatActivityEnterView.s9;
                chatActivityEnterView.s1();
                break;
            case 9:
                float f13 = ChatActivityEnterView.s9;
                ds0 ds0Var = chatActivityEnterView.p0;
                boolean z4 = ds0Var.w;
                ds0Var.setOpened(!z4);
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
                            cn.h3(new iz1(chatActivityEnterView, (byte) 22), 275L);
                            chatActivityEnterView.Q0(false);
                            break;
                        }
                    }
                } else {
                    u02 u02Var = chatActivityEnterView.q0;
                    if (z4) {
                        if (u02Var != null) {
                            u02Var.c();
                            break;
                        }
                    } else {
                        if (u02Var == null) {
                            u02 u02Var2 = new u02(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.q0 = u02Var2;
                            ew ewVar = u02Var2.c;
                            chatActivityEnterView.getContext();
                            ewVar.setLayoutManager(new di6());
                            ew ewVar2 = chatActivityEnterView.q0.c;
                            cs0 cs0Var = new cs0();
                            cs0Var.c = new ArrayList();
                            cs0Var.d = new ArrayList();
                            cs0Var.e = new ArrayList();
                            chatActivityEnterView.r0 = cs0Var;
                            ewVar2.setAdapter(cs0Var);
                            chatActivityEnterView.q0.c.setOnItemClickListener(new v02(chatActivityEnterView));
                            chatActivityEnterView.q0.c.setOnItemLongClickListener(new k02(chatActivityEnterView));
                            chatActivityEnterView.q0.setClipToPadding(false);
                            chatActivityEnterView.e2.addView(chatActivityEnterView.q0, mgf.e(-1, -1, 80));
                            chatActivityEnterView.q0.setVisibility(8);
                            mv6 mv6Var = chatActivityEnterView.V8;
                            if (mv6Var != null) {
                                chatActivityEnterView.r0.E(mv6Var);
                            }
                            chatActivityEnterView.B2();
                        }
                        u02 u02Var3 = chatActivityEnterView.q0;
                        if (u02Var3.getVisibility() != 0) {
                            u02Var3.setVisibility(0);
                            u02Var3.c.B0(0);
                            u02Var3.n = true;
                            u02Var3.f = false;
                            break;
                        } else if (u02Var3.f) {
                            u02Var3.f = false;
                            u02Var3.a();
                            u02Var3.d(false);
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
                w02 w02Var6 = chatActivityEnterView.I0;
                String obj2 = w02Var6 != null ? w02Var6.getText().toString() : "";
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
                r02 r02Var = chatActivityEnterView.R0;
                if (r02Var != null && r02Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                el.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new i02(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                break;
            case 14:
                float f18 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                r02 r02Var2 = chatActivityEnterView3.R0;
                if (r02Var2 != null && r02Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                break;
            case 15:
                float f19 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                r02 r02Var3 = chatActivityEnterView4.R0;
                if (r02Var3 != null && r02Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                break;
            case 16:
                float f20 = ChatActivityEnterView.s9;
                fk7 fk7Var = chatActivityEnterView.P0;
                if (fk7Var == null || fk7Var.x0) {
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
                    if (!chatActivityEnterView.M1 || chatActivityEnterView.W1 || (pn9Var = chatActivityEnterView.l1) == null || chatActivityEnterView.T3 == null || pn9Var.getVisibility() != 0 || chatActivityEnterView.l1.getWidth() <= 0 || (yj9Var = chatActivityEnterView.k1) == null) {
                        chatActivityEnterView.H1();
                        break;
                    } else if (chatActivityEnterView.l1.V0 == null) {
                        yj9Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.l1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                        chatActivityEnterView.D5 = null;
                        float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - cn.M(3.0f);
                        chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                        xz1 xz1Var = chatActivityEnterView.j2;
                        if (xz1Var != null) {
                            xz1Var.invalidate();
                        }
                        cn.h3(new dl1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                        chatActivityEnterView.I5.setInterpolator(m93.g);
                        chatActivityEnterView.I5.addUpdateListener(new qy1(chatActivityEnterView, b3));
                        chatActivityEnterView.I5.start();
                        ebd ebdVar = chatActivityEnterView.u1;
                        if (ebdVar != null && (vadVar = ebdVar.R) != null && vadVar.T) {
                            vadVar.T = false;
                            vadVar.h0 = -1;
                            vadVar.invalidate();
                        }
                        pn9 pn9Var2 = chatActivityEnterView.l1;
                        l02 l02Var = new l02(chatActivityEnterView);
                        RectF rectF = pn9Var2.i0;
                        bfb bfbVar = pn9Var2.L0;
                        if (pn9Var2.V0 == null && !pn9Var2.Z0) {
                            int width2 = pn9Var2.getWidth();
                            int height2 = pn9Var2.getHeight();
                            if (!pn9Var2.g0 || width2 <= 0 || height2 <= 0) {
                                l02Var.a();
                                break;
                            } else {
                                pn9Var2.setPlaying(false);
                                pn9Var2.s0 = false;
                                pn9Var2.c0 = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f22 = width2;
                                    rectF.set(0.0f, 0.0f, f22, height2);
                                    pn9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i11 = width2;
                                    int i12 = height2;
                                    pn9Var2.c1 = pn9Var2.f();
                                    pn9Var2.b1 = width < f22 / 2.0f;
                                    int max = Math.max(1, Math.round(cn.p * 0.75f));
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < i12; i14 += max) {
                                        for (int i15 = 0; i15 < i11; i15 += max) {
                                            int i16 = iArr4[(i14 * i11) + i15];
                                            if ((i16 >>> 24) > 60) {
                                                if (pn9Var2.e(i16)) {
                                                    i13++;
                                                } else {
                                                    i6++;
                                                }
                                            }
                                        }
                                    }
                                    float f23 = i13 > 1100 ? 1100.0f / i13 : 1.0f;
                                    float min = i6 > 0 ? Math.min(1.0f, 360.0f / i6) : 0.0f;
                                    bfbVar.a();
                                    bfbVar.T = 0.0f;
                                    bfbVar.S = 0.0f;
                                    bfbVar.e(pn9Var2.c1);
                                    bfbVar.b = bfb.l(l8c.u0(l8c.Je, pn9Var2.a), pn9Var2.c1);
                                    float f24 = cn.p;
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
                                                if (pn9.c(i23 + 3) <= (pn9Var2.e(i21) ? f25 : min)) {
                                                    float f26 = pn9Var2.b1 ? i20 / f22 : 1.0f - (i20 / f22);
                                                    float c3 = (((pn9.c(i23 + 13) * 0.04f) + (0.42f * f26)) * 760.0f) / 1000.0f;
                                                    float c4 = pn9.c(i23 + 11);
                                                    float c5 = pn9.c(i23 + 12);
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
                                                    float g = ds1.g(c4, 0.25f, 0.25f, width - f29, f29);
                                                    f = height;
                                                    pn9Var2.L0.j(f29, f32, g, Math.min(f32, f) - (((pn9.c(i23 + 14) * 9.0f) + 3.0f) * f24), y50.y(f31, 4.0f, f24, width), y50.y(f27, 4.0f, f24, f), xyb.A(f26, 0.3f, 0.8f, (pn9.c(i23 + 15) * 0.2f) + 0.45f), c3);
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
                                    pn9Var2.V0 = createBitmap;
                                    pn9Var2.W0 = i18;
                                    pn9Var2.Y0 = l02Var;
                                    pn9Var2.X0 = SystemClock.uptimeMillis();
                                    pn9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    l02Var.a();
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
                    w02 w02Var7 = chatActivityEnterView.I0;
                    if (w02Var7 != null) {
                        w02Var7.requestFocus();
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
                    w02 w02Var8 = chatActivityEnterView.I0;
                    if (w02Var8 != null) {
                        w02Var8.requestFocus();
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
                if (chatActivityEnterView.q9 == 3 && (a22Var = chatActivityEnterView.R3) != null) {
                    a22Var.a1();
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
                a22 a22Var3 = chatActivityEnterView.R3;
                if (a22Var3 != null && !a22Var3.d()) {
                    a22 a22Var4 = chatActivityEnterView.R3;
                    h22 h22Var = chatActivityEnterView.J0;
                    a22Var4.N0(h22Var, ((p5b) h22Var.c).getText(), true);
                    break;
                }
                break;
        }
    }
}
