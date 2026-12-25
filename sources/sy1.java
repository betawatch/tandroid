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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ sy1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = cq7.w1(chatActivityEnterView.U).d4.edit();
        if (km0.d(chatActivityEnterView.H3.y8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (cq7.w1(chatActivityEnterView.U).r4.R0.f && cq7.w1(chatActivityEnterView.U).r4.Q0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull c2 = cq7.w1(chatActivityEnterView.U).c2(yuc.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().y8 == null || !chatActivityEnterView.getParentFragment().y8.display_gifts_button) && (c2 == null || !c2.display_gifts_button)) {
            cn.V3(chatActivityEnterView.C2, false);
        }
        TLRPC.User j = chatActivityEnterView.getParentFragment().j();
        if (j == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().y8 != null && km0.e(chatActivityEnterView.getParentFragment().y8.birthday);
        ef efVar = new ef(3, null, chatActivityEnterView.getContext());
        efVar.r(200L);
        efVar.setOnCancelListener(new bw0(chatActivityEnterView, mq0.l(chatActivityEnterView.U, null, new wy1(chatActivityEnterView, efVar, j, z, (byte) 0)), (byte) 3));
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
        o12 o12Var;
        u02 u02Var;
        pm9 pm9Var;
        yi9 yi9Var;
        float f;
        int i3;
        int i4;
        int i5;
        float f2;
        j9d j9dVar;
        y12 y12Var;
        byte b2 = this.a;
        byte b3 = 6;
        int i6 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f3 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.l0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.k0();
                    st3 st3Var = chatActivityEnterView.m1;
                    if (st3Var == null || !st3Var.s()) {
                        st3 st3Var2 = chatActivityEnterView.m1;
                        if (st3Var2 != null && st3Var2.r()) {
                            u02 u02Var2 = chatActivityEnterView.I0;
                            if (u02Var2 != null) {
                                u02Var2.setText("");
                            }
                            chatActivityEnterView.m1.n();
                        }
                    } else {
                        st3 st3Var3 = chatActivityEnterView.m1;
                        if (st3Var3.s0 && st3Var3.s()) {
                            st3Var3.v();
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
                    chatActivityEnterView.R3.G0();
                    break;
                }
                break;
            case 2:
                float f5 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                wx1 wx1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.Z0()) {
                    byte b4 = 19;
                    if (chatActivityEnterView2.R3.e() > cn.M(20.0f)) {
                        int v0 = chatActivityEnterView2.R3.v0();
                        int e = chatActivityEnterView2.R3.e();
                        if (e <= cn.M(20.0f)) {
                            v0 += e;
                        }
                        if (chatActivityEnterView2.a1) {
                            v0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (v0 < cn.M(200.0f)) {
                            chatActivityEnterView2.y0 = new ky1(chatActivityEnterView2, b4);
                            chatActivityEnterView2.W();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.R3.r() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        k02 k02Var = chatActivityEnterView2.u0;
                        if (k02Var != null) {
                            k02Var.e = false;
                            k02Var.l(new h8b[0]);
                            break;
                        } else {
                            cq7 w1 = cq7.w1(chatActivityEnterView2.U);
                            if (chatActivityEnterView2.o9) {
                                peer = chatActivityEnterView2.R3.g();
                            } else {
                                cq7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                                TLRPC.ChatFull P0 = cq7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                                r14 = P0;
                                peer = P0 != 0 ? P0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.R3.r() != null && !chatActivityEnterView2.R3.r().peers.isEmpty()) {
                                peer = chatActivityEnterView2.R3.r().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = fh2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                            if (chatActivityEnterView2.o9) {
                            } else {
                                wx1Var.getParentLayout().getOverlayContainerView();
                            }
                            k02 k02Var2 = new k02(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, peer2, chatActivityEnterView2.R3.r(), new eg(chatActivityEnterView2, r14, w1, b4), chatActivityEnterView2.N4);
                            chatActivityEnterView2.u0 = k02Var2;
                            k02Var2.e = true;
                            k02Var2.c = (short) 220;
                            k02Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.u0.setClippingEnabled(true);
                            chatActivityEnterView2.u0.setFocusable(true);
                            chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cn.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.u0.setInputMethodMode(2);
                            chatActivityEnterView2.u0.setSoftInputMode(0);
                            chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.u0.b = false;
                            int i7 = -cn.M(4.0f);
                            int[] iArr = new int[2];
                            if (!cn.S1() || wx1Var == null) {
                                i = i7;
                            } else {
                                wx1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i7;
                            }
                            int v02 = chatActivityEnterView2.R3.v0();
                            int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                            int e2 = chatActivityEnterView2.R3.e();
                            if (e2 <= cn.M(20.0f)) {
                                v02 += e2;
                            }
                            if (chatActivityEnterView2.a1) {
                                v02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i7 << 1) + v02) - ((wx1Var == null || !wx1Var.isInBubbleMode()) ? cn.m : 0)) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i7) - cn.M(2.0f);
                            } else {
                                int i8 = (wx1Var == null || !wx1Var.isInBubbleMode()) ? cn.m : 0;
                                chatActivityEnterView2.u0.p.getLayoutParams().height = ((v02 - i8) - cn.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i8;
                            }
                            final k02 k02Var3 = chatActivityEnterView2.u0;
                            View view2 = k02Var3.v;
                            un9 un9Var = k02Var3.w;
                            TLRPC.Peer peer3 = k02Var3.s;
                            ipa ipaVar = k02Var3.p;
                            ff6 ff6Var = k02Var3.u;
                            ArrayList arrayList = k02Var3.A;
                            int size = arrayList.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object obj = arrayList.get(i9);
                                i9++;
                                ((h8b) obj).d();
                            }
                            arrayList.clear();
                            ff6Var.setPivotX(cn.M(8.0f));
                            ff6Var.setPivotY(ff6Var.getMeasuredHeight() - cn.M(8.0f));
                            ipaVar.setPivotX(0.0f);
                            ipaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = k02Var3.t.peers;
                            if (peer3 != null) {
                                int M = cn.M(54.0f);
                                c = 2;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                int i10 = 0;
                                while (i10 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i10).peer;
                                    View view3 = view2;
                                    un9 un9Var2 = un9Var;
                                    long j = peer4.channel_id;
                                    if (j == 0 || j != peer3.channel_id) {
                                        long j2 = peer4.user_id;
                                        if (j2 == 0 || j2 != peer3.user_id) {
                                            long j3 = peer4.chat_id;
                                            if (j3 == 0 || j3 != peer3.chat_id) {
                                                i10++;
                                                view2 = view3;
                                                un9Var = un9Var2;
                                            }
                                        }
                                    }
                                    k02Var3.x.g1(i10, (size2 - ((arrayList2.size() - 2) * M)) + cn.M(7.0f) + ((i10 == arrayList2.size() + (-1) || un9Var2.getMeasuredHeight() >= size2) ? 0 : un9Var2.getMeasuredHeight() % M));
                                    if (un9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                c = 2;
                            }
                            ff6Var.setScaleX(0.25f);
                            ff6Var.setScaleY(0.25f);
                            ipaVar.setAlpha(0.25f);
                            h8b h8bVar = new h8b(ff6Var, h8b.q);
                            h8bVar.m = bs1.k(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            h8bVar.b(new kz3() { // from class: gpa
                                @Override // kz3
                                public final void a(h8b h8bVar2, float f6, float f7) {
                                    byte b6 = b5;
                                    k02 k02Var4 = k02Var3;
                                    switch (b6) {
                                        case 0:
                                            k02Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            k02Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            h8b h8bVar2 = new h8b(ff6Var, h8b.r);
                            h8bVar2.m = bs1.k(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            h8bVar2.b(new kz3() { // from class: gpa
                                @Override // kz3
                                public final void a(h8b h8bVar22, float f6, float f7) {
                                    byte b62 = b6;
                                    k02 k02Var4 = k02Var3;
                                    switch (b62) {
                                        case 0:
                                            k02Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            k02Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            iz3 iz3Var = h8b.v;
                            h8b h8bVar3 = new h8b(ff6Var, iz3Var);
                            h8bVar3.m = bs1.k(1.0f, 750.0f, 1.0f);
                            h8b h8bVar4 = new h8b(ipaVar, iz3Var);
                            h8bVar4.m = bs1.k(1.0f, 750.0f, 1.0f);
                            h8b[] h8bVarArr = new h8b[4];
                            h8bVarArr[0] = h8bVar;
                            h8bVarArr[1] = h8bVar2;
                            h8bVarArr[c] = h8bVar3;
                            h8bVarArr[3] = h8bVar4;
                            for (h8b h8bVar5 : Arrays.asList(h8bVarArr)) {
                                arrayList.add(h8bVar5);
                                h8bVar5.a(new w41(k02Var3, h8bVar5, (byte) 6));
                                h8bVar5.h();
                            }
                            k02 k02Var4 = chatActivityEnterView2.u0;
                            chatActivityEnterView2.w0 = i;
                            chatActivityEnterView2.x0 = i2;
                            k02Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.t0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.v0 = new ky1(chatActivityEnterView2, (byte) 18);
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
                wx1 wx1Var2 = chatActivityEnterView.H3;
                tz1 tz1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.s0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f7 = chatActivityEnterView.E0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new pp1(chatActivityEnterView, f7, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f7, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(k93.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    kb kbVar2 = chatActivityEnterView.b0;
                    if (kbVar2 == null || !kbVar2.f) {
                        if (tz1Var.x) {
                            d76 d76Var = chatActivityEnterView.Q8;
                            if (d76Var != null) {
                                d76Var.v();
                                chatActivityEnterView.Q8 = null;
                                break;
                            } else {
                                u02 u02Var3 = chatActivityEnterView.I0;
                                if (u02Var3 != null && wx1Var2 != null) {
                                    u02Var3.m();
                                    FrameLayout frameLayout = chatActivityEnterView.e2;
                                    d76 d76Var2 = new d76(frameLayout != null ? frameLayout : chatActivityEnterView, chatActivityEnterView.N4, tz1Var, false, false, true);
                                    d76Var2.p0 = cn.M(280.0f);
                                    wx1.L6(new wf7(d76Var2, chatActivityEnterView.I0), wx1Var2.h, true, true, true, true);
                                    d76Var2.l0 = true;
                                    d76Var2.p = new bl1(chatActivityEnterView, d76Var2, (byte) 28);
                                    chatActivityEnterView.Q8 = d76Var2;
                                    d76Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.E0) {
                            chatActivityEnterView.p2();
                            break;
                        } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                o12 o12Var2 = chatActivityEnterView.Y0;
                                if (o12Var2 != null) {
                                    o12Var2.r(false);
                                }
                                u02 u02Var4 = chatActivityEnterView.I0;
                                if (u02Var4 != null) {
                                    u02Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.r4) {
                                chatActivityEnterView.g2(false, true, false, true);
                                chatActivityEnterView.d4 = true;
                                cn.h3(new gz1(chatActivityEnterView, (byte) 7), 200L);
                                break;
                            } else {
                                chatActivityEnterView.v1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.o2(1, 0, true, true);
                            o12 o12Var3 = chatActivityEnterView.Y0;
                            u02 u02Var5 = chatActivityEnterView.I0;
                            boolean z3 = u02Var5 != null && u02Var5.length() > 0;
                            if (wx1Var2 != null) {
                                ss5 ss5Var = wx1Var2.R1;
                                if (ss5Var != null) {
                                    if (ss5Var.c0) {
                                        ss5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                wx1Var2.R1 = null;
                                if (z2) {
                                    z = true;
                                    o12Var3.B(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            o12Var3.B(z3, z);
                        }
                    }
                }
                break;
            case 4:
                float f8 = ChatActivityEnterView.s9;
                kb kbVar3 = chatActivityEnterView.b0;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.A1();
                    break;
                }
                break;
            case 5:
                float f9 = ChatActivityEnterView.s9;
                y12 y12Var2 = chatActivityEnterView.R3;
                if (y12Var2 != null) {
                    y12Var2.g0();
                    break;
                }
                break;
            case 6:
                float f10 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 >= 0) {
                        t12 E = chatActivityEnterView.E();
                        chatActivityEnterView.U2 = E;
                        p71 d = p71.d(chatActivityEnterView.U);
                        String str = chatActivityEnterView.T2.link;
                        String str2 = E.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = E.b;
                        gz1 gz1Var = new gz1(chatActivityEnterView, (byte) 8);
                        TL_account.TL_businessChatLink c2 = d.c(str);
                        if (c2 != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList3;
                            tL_inputBusinessChatLink.title = c2.title;
                            d.b(c2, tL_inputBusinessChatLink, gz1Var);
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
                    if (!chatActivityEnterView.r3 || (u02Var = chatActivityEnterView.I0) == null || !u02Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.z();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.R(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (o12Var = chatActivityEnterView.Y0) != null) {
                                o12Var.N(false);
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
                cs0 cs0Var = chatActivityEnterView.p0;
                boolean z4 = cs0Var.w;
                cs0Var.setOpened(!z4);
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
                            cn.h3(new gz1(chatActivityEnterView, (byte) 22), 275L);
                            chatActivityEnterView.Q0(false);
                            break;
                        }
                    }
                } else {
                    s02 s02Var = chatActivityEnterView.q0;
                    if (z4) {
                        if (s02Var != null) {
                            s02Var.c();
                            break;
                        }
                    } else {
                        if (s02Var == null) {
                            s02 s02Var2 = new s02(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.q0 = s02Var2;
                            ew ewVar = s02Var2.c;
                            chatActivityEnterView.getContext();
                            ewVar.setLayoutManager(new bi6());
                            ew ewVar2 = chatActivityEnterView.q0.c;
                            bs0 bs0Var = new bs0();
                            bs0Var.c = new ArrayList();
                            bs0Var.d = new ArrayList();
                            bs0Var.e = new ArrayList();
                            chatActivityEnterView.r0 = bs0Var;
                            ewVar2.setAdapter(bs0Var);
                            chatActivityEnterView.q0.c.setOnItemClickListener(new t02(chatActivityEnterView));
                            chatActivityEnterView.q0.c.setOnItemLongClickListener(new i02(chatActivityEnterView));
                            chatActivityEnterView.q0.setClipToPadding(false);
                            chatActivityEnterView.e2.addView(chatActivityEnterView.q0, eff.e(-1, -1, 80));
                            chatActivityEnterView.q0.setVisibility(8);
                            jv6 jv6Var = chatActivityEnterView.V8;
                            if (jv6Var != null) {
                                chatActivityEnterView.r0.E(jv6Var);
                            }
                            chatActivityEnterView.B2();
                        }
                        s02 s02Var3 = chatActivityEnterView.q0;
                        if (s02Var3.getVisibility() != 0) {
                            s02Var3.setVisibility(0);
                            s02Var3.c.B0(0);
                            s02Var3.n = true;
                            s02Var3.f = false;
                            break;
                        } else if (s02Var3.f) {
                            s02Var3.f = false;
                            s02Var3.a();
                            s02Var3.d(false);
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
                u02 u02Var6 = chatActivityEnterView.I0;
                String obj2 = u02Var6 != null ? u02Var6.getText().toString() : "";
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
                p02 p02Var = chatActivityEnterView.R0;
                if (p02Var != null && p02Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                el.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new g02(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                break;
            case 14:
                float f18 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                p02 p02Var2 = chatActivityEnterView3.R0;
                if (p02Var2 != null && p02Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                break;
            case 15:
                float f19 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                p02 p02Var3 = chatActivityEnterView4.R0;
                if (p02Var3 != null && p02Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                break;
            case 16:
                float f20 = ChatActivityEnterView.s9;
                qj7 qj7Var = chatActivityEnterView.P0;
                if (qj7Var == null || qj7Var.x0) {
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
                    if (!chatActivityEnterView.M1 || chatActivityEnterView.W1 || (pm9Var = chatActivityEnterView.l1) == null || chatActivityEnterView.T3 == null || pm9Var.getVisibility() != 0 || chatActivityEnterView.l1.getWidth() <= 0 || (yi9Var = chatActivityEnterView.k1) == null) {
                        chatActivityEnterView.H1();
                        break;
                    } else if (chatActivityEnterView.l1.V0 == null) {
                        yi9Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.l1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                        chatActivityEnterView.D5 = null;
                        float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - cn.M(3.0f);
                        chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                        vz1 vz1Var = chatActivityEnterView.j2;
                        if (vz1Var != null) {
                            vz1Var.invalidate();
                        }
                        cn.h3(new bl1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                        chatActivityEnterView.I5.setInterpolator(k93.g);
                        chatActivityEnterView.I5.addUpdateListener(new oy1(chatActivityEnterView, b3));
                        chatActivityEnterView.I5.start();
                        u9d u9dVar = chatActivityEnterView.u1;
                        if (u9dVar != null && (j9dVar = u9dVar.R) != null && j9dVar.T) {
                            j9dVar.T = false;
                            j9dVar.h0 = -1;
                            j9dVar.invalidate();
                        }
                        pm9 pm9Var2 = chatActivityEnterView.l1;
                        j02 j02Var = new j02(chatActivityEnterView);
                        RectF rectF = pm9Var2.i0;
                        ceb cebVar = pm9Var2.L0;
                        if (pm9Var2.V0 == null && !pm9Var2.Z0) {
                            int width2 = pm9Var2.getWidth();
                            int height2 = pm9Var2.getHeight();
                            if (!pm9Var2.g0 || width2 <= 0 || height2 <= 0) {
                                j02Var.a();
                                break;
                            } else {
                                pm9Var2.setPlaying(false);
                                pm9Var2.s0 = false;
                                pm9Var2.c0 = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f22 = width2;
                                    rectF.set(0.0f, 0.0f, f22, height2);
                                    pm9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i11 = width2;
                                    int i12 = height2;
                                    pm9Var2.c1 = pm9Var2.f();
                                    pm9Var2.b1 = width < f22 / 2.0f;
                                    int max = Math.max(1, Math.round(cn.p * 0.75f));
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < i12; i14 += max) {
                                        for (int i15 = 0; i15 < i11; i15 += max) {
                                            int i16 = iArr4[(i14 * i11) + i15];
                                            if ((i16 >>> 24) > 60) {
                                                if (pm9Var2.e(i16)) {
                                                    i13++;
                                                } else {
                                                    i6++;
                                                }
                                            }
                                        }
                                    }
                                    float f23 = i13 > 1100 ? 1100.0f / i13 : 1.0f;
                                    float min = i6 > 0 ? Math.min(1.0f, 360.0f / i6) : 0.0f;
                                    cebVar.a();
                                    cebVar.T = 0.0f;
                                    cebVar.S = 0.0f;
                                    cebVar.e(pm9Var2.c1);
                                    cebVar.b = ceb.l(d7c.u0(d7c.Je, pm9Var2.a), pm9Var2.c1);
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
                                                if (pm9.c(i23 + 3) <= (pm9Var2.e(i21) ? f25 : min)) {
                                                    float f26 = pm9Var2.b1 ? i20 / f22 : 1.0f - (i20 / f22);
                                                    float c3 = (((pm9.c(i23 + 13) * 0.04f) + (0.42f * f26)) * 760.0f) / 1000.0f;
                                                    float c4 = pm9.c(i23 + 11);
                                                    float c5 = pm9.c(i23 + 12);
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
                                                    float g = bs1.g(c4, 0.25f, 0.25f, width - f29, f29);
                                                    f = height;
                                                    pm9Var2.L0.j(f29, f32, g, Math.min(f32, f) - (((pm9.c(i23 + 14) * 9.0f) + 3.0f) * f24), y50.y(f31, 4.0f, f24, width), y50.y(f27, 4.0f, f24, f), bxb.A(f26, 0.3f, 0.8f, (pm9.c(i23 + 15) * 0.2f) + 0.45f), c3);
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
                                    pm9Var2.V0 = createBitmap;
                                    pm9Var2.W0 = i18;
                                    pm9Var2.Y0 = j02Var;
                                    pm9Var2.X0 = SystemClock.uptimeMillis();
                                    pm9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    j02Var.a();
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
                    u02 u02Var7 = chatActivityEnterView.I0;
                    if (u02Var7 != null) {
                        u02Var7.requestFocus();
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
                    u02 u02Var8 = chatActivityEnterView.I0;
                    if (u02Var8 != null) {
                        u02Var8.requestFocus();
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
                if (chatActivityEnterView.q9 == 3 && (y12Var = chatActivityEnterView.R3) != null) {
                    y12Var.Z0();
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
                y12 y12Var3 = chatActivityEnterView.R3;
                if (y12Var3 != null && !y12Var3.d()) {
                    y12 y12Var4 = chatActivityEnterView.R3;
                    f22 f22Var = chatActivityEnterView.J0;
                    y12Var4.M0(f22Var, ((q4b) f22Var.c).getText(), true);
                    break;
                }
                break;
        }
    }
}
