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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ny1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ny1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.s9;
        SharedPreferences.Editor edit = kq7.w1(chatActivityEnterView.U).d4.edit();
        if (hm0.d(chatActivityEnterView.H3.z8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (kq7.w1(chatActivityEnterView.U).r4.T0.f && kq7.w1(chatActivityEnterView.U).r4.S0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull c2 = kq7.w1(chatActivityEnterView.U).c2(mfe.h(chatActivityEnterView.U).e());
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
        dfVar.setOnCancelListener(new xv0(chatActivityEnterView, jq0.l(chatActivityEnterView.U, null, new ry1(chatActivityEnterView, dfVar, j, z, (byte) 0)), (byte) 3));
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
        j12 j12Var;
        p02 p02Var;
        jn9 jn9Var;
        tj9 tj9Var;
        float f;
        int i3;
        int i4;
        int i5;
        float f2;
        bue bueVar;
        t12 t12Var;
        byte b2 = this.a;
        byte b3 = 6;
        int i6 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f3 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.m0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.l0();
                    nt3 nt3Var = chatActivityEnterView.m1;
                    if (nt3Var == null || !nt3Var.s()) {
                        nt3 nt3Var2 = chatActivityEnterView.m1;
                        if (nt3Var2 != null && nt3Var2.r()) {
                            p02 p02Var2 = chatActivityEnterView.I0;
                            if (p02Var2 != null) {
                                p02Var2.setText("");
                            }
                            chatActivityEnterView.m1.o();
                        }
                    } else {
                        nt3 nt3Var3 = chatActivityEnterView.m1;
                        if (nt3Var3.s0 && nt3Var3.s()) {
                            nt3Var3.v();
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
                    chatActivityEnterView.R3.F0();
                    break;
                }
                break;
            case 2:
                float f5 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                rx1 rx1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.o9 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.Z0()) {
                    byte b4 = 19;
                    if (chatActivityEnterView2.R3.e() > an.M(20.0f)) {
                        int s0 = chatActivityEnterView2.R3.s0();
                        int e = chatActivityEnterView2.R3.e();
                        if (e <= an.M(20.0f)) {
                            s0 += e;
                        }
                        if (chatActivityEnterView2.a1) {
                            s0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (s0 < an.M(200.0f)) {
                            chatActivityEnterView2.y0 = new fy1(chatActivityEnterView2, b4);
                            chatActivityEnterView2.W();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.R3.p() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        f02 f02Var = chatActivityEnterView2.u0;
                        if (f02Var != null) {
                            f02Var.e = false;
                            f02Var.l(new z8b[0]);
                            break;
                        } else {
                            kq7 w1 = kq7.w1(chatActivityEnterView2.U);
                            if (chatActivityEnterView2.o9) {
                                peer = chatActivityEnterView2.R3.f();
                            } else {
                                kq7.w1(chatActivityEnterView2.U).O0(Long.valueOf(-chatActivityEnterView2.I3));
                                TLRPC.ChatFull P0 = kq7.w1(chatActivityEnterView2.U).P0(-chatActivityEnterView2.I3);
                                r14 = P0;
                                peer = P0 != 0 ? P0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.R3.p() != null && !chatActivityEnterView2.R3.p().peers.isEmpty()) {
                                peer = chatActivityEnterView2.R3.p().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = yg2.V(w1.O0(Long.valueOf(-chatActivityEnterView2.I3)));
                            if (chatActivityEnterView2.o9) {
                            } else {
                                rx1Var.getParentLayout().getOverlayContainerView();
                            }
                            f02 f02Var2 = new f02(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, w1, V, peer2, chatActivityEnterView2.R3.p(), new dg(chatActivityEnterView2, r14, w1, b4), chatActivityEnterView2.N4);
                            chatActivityEnterView2.u0 = f02Var2;
                            f02Var2.e = true;
                            f02Var2.c = (short) 220;
                            f02Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.u0.setClippingEnabled(true);
                            chatActivityEnterView2.u0.setFocusable(true);
                            chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(an.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.u0.setInputMethodMode(2);
                            chatActivityEnterView2.u0.setSoftInputMode(0);
                            chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.u0.b = false;
                            int i7 = -an.M(4.0f);
                            int[] iArr = new int[2];
                            if (!an.S1() || rx1Var == null) {
                                i = i7;
                            } else {
                                rx1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i7;
                            }
                            int s02 = chatActivityEnterView2.R3.s0();
                            int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                            int e2 = chatActivityEnterView2.R3.e();
                            if (e2 <= an.M(20.0f)) {
                                s02 += e2;
                            }
                            if (chatActivityEnterView2.a1) {
                                s02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i7 << 1) + s02) - ((rx1Var == null || !rx1Var.isInBubbleMode()) ? an.m : 0)) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i7) - an.M(2.0f);
                            } else {
                                int i8 = (rx1Var == null || !rx1Var.isInBubbleMode()) ? an.m : 0;
                                chatActivityEnterView2.u0.p.getLayoutParams().height = ((s02 - i8) - an.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i8;
                            }
                            final f02 f02Var3 = chatActivityEnterView2.u0;
                            View view2 = f02Var3.v;
                            oo9 oo9Var = f02Var3.w;
                            TLRPC.Peer peer3 = f02Var3.s;
                            aqa aqaVar = f02Var3.p;
                            af6 af6Var = f02Var3.u;
                            ArrayList arrayList = f02Var3.A;
                            int size = arrayList.size();
                            int i9 = 0;
                            while (i9 < size) {
                                Object obj = arrayList.get(i9);
                                i9++;
                                ((z8b) obj).d();
                            }
                            arrayList.clear();
                            af6Var.setPivotX(an.M(8.0f));
                            af6Var.setPivotY(af6Var.getMeasuredHeight() - an.M(8.0f));
                            aqaVar.setPivotX(0.0f);
                            aqaVar.setPivotY(0.0f);
                            ArrayList<s8c> arrayList2 = f02Var3.t.peers;
                            if (peer3 != null) {
                                int M = an.M(54.0f);
                                c = 2;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                int i10 = 0;
                                while (i10 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i10).peer;
                                    View view3 = view2;
                                    oo9 oo9Var2 = oo9Var;
                                    long j = peer4.channel_id;
                                    if (j == 0 || j != peer3.channel_id) {
                                        long j2 = peer4.user_id;
                                        if (j2 == 0 || j2 != peer3.user_id) {
                                            long j3 = peer4.chat_id;
                                            if (j3 == 0 || j3 != peer3.chat_id) {
                                                i10++;
                                                view2 = view3;
                                                oo9Var = oo9Var2;
                                            }
                                        }
                                    }
                                    f02Var3.x.g1(i10, (size2 - ((arrayList2.size() - 2) * M)) + an.M(7.0f) + ((i10 == arrayList2.size() + (-1) || oo9Var2.getMeasuredHeight() >= size2) ? 0 : oo9Var2.getMeasuredHeight() % M));
                                    if (oo9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                c = 2;
                            }
                            af6Var.setScaleX(0.25f);
                            af6Var.setScaleY(0.25f);
                            aqaVar.setAlpha(0.25f);
                            z8b z8bVar = new z8b(af6Var, z8b.q);
                            z8bVar.m = xr1.k(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            z8bVar.b(new gz3() { // from class: ypa
                                @Override // gz3
                                public final void a(z8b z8bVar2, float f6, float f7) {
                                    byte b6 = b5;
                                    f02 f02Var4 = f02Var3;
                                    switch (b6) {
                                        case 0:
                                            f02Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            f02Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            z8b z8bVar2 = new z8b(af6Var, z8b.r);
                            z8bVar2.m = xr1.k(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            z8bVar2.b(new gz3() { // from class: ypa
                                @Override // gz3
                                public final void a(z8b z8bVar22, float f6, float f7) {
                                    byte b62 = b6;
                                    f02 f02Var4 = f02Var3;
                                    switch (b62) {
                                        case 0:
                                            f02Var4.p.setScaleX(1.0f / f6);
                                            break;
                                        default:
                                            f02Var4.p.setScaleY(1.0f / f6);
                                            break;
                                    }
                                }
                            });
                            ez3 ez3Var = z8b.v;
                            z8b z8bVar3 = new z8b(af6Var, ez3Var);
                            z8bVar3.m = xr1.k(1.0f, 750.0f, 1.0f);
                            z8b z8bVar4 = new z8b(aqaVar, ez3Var);
                            z8bVar4.m = xr1.k(1.0f, 750.0f, 1.0f);
                            z8b[] z8bVarArr = new z8b[4];
                            z8bVarArr[0] = z8bVar;
                            z8bVarArr[1] = z8bVar2;
                            z8bVarArr[c] = z8bVar3;
                            z8bVarArr[3] = z8bVar4;
                            for (z8b z8bVar5 : Arrays.asList(z8bVarArr)) {
                                arrayList.add(z8bVar5);
                                z8bVar5.a(new s41(f02Var3, z8bVar5, (byte) 6));
                                z8bVar5.h();
                            }
                            f02 f02Var4 = chatActivityEnterView2.u0;
                            chatActivityEnterView2.w0 = i;
                            chatActivityEnterView2.x0 = i2;
                            f02Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.t0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.v0 = new fy1(chatActivityEnterView2, (byte) 18);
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
                rx1 rx1Var2 = chatActivityEnterView.H3;
                oz1 oz1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.t0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f7 = chatActivityEnterView.E0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new lp1(chatActivityEnterView, f7, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f7, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(d93.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    kb kbVar2 = chatActivityEnterView.b0;
                    if (kbVar2 == null || !kbVar2.f) {
                        if (oz1Var.x) {
                            y66 y66Var = chatActivityEnterView.Q8;
                            if (y66Var != null) {
                                y66Var.v();
                                chatActivityEnterView.Q8 = null;
                                break;
                            } else {
                                p02 p02Var3 = chatActivityEnterView.I0;
                                if (p02Var3 != null && rx1Var2 != null) {
                                    p02Var3.m();
                                    FrameLayout frameLayout = chatActivityEnterView.e2;
                                    y66 y66Var2 = new y66(frameLayout != null ? frameLayout : chatActivityEnterView, chatActivityEnterView.N4, oz1Var, false, false, true);
                                    y66Var2.p0 = an.M(280.0f);
                                    rx1.M6(new cg7(y66Var2, chatActivityEnterView.I0), rx1Var2.h, true, true, true, true);
                                    y66Var2.l0 = true;
                                    y66Var2.p = new xk1(chatActivityEnterView, y66Var2, (byte) 28);
                                    chatActivityEnterView.Q8 = y66Var2;
                                    y66Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.E0) {
                            chatActivityEnterView.p2();
                            break;
                        } else if (chatActivityEnterView.Z0() && chatActivityEnterView.X2 == 0) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                j12 j12Var2 = chatActivityEnterView.Y0;
                                if (j12Var2 != null) {
                                    j12Var2.r(false);
                                }
                                p02 p02Var4 = chatActivityEnterView.I0;
                                if (p02Var4 != null) {
                                    p02Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.r4) {
                                chatActivityEnterView.g2(false, true, false, true);
                                chatActivityEnterView.d4 = true;
                                an.i3(new bz1(chatActivityEnterView, (byte) 7), 200L);
                                break;
                            } else {
                                chatActivityEnterView.v1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.o2(1, 0, true, true);
                            j12 j12Var3 = chatActivityEnterView.Y0;
                            p02 p02Var5 = chatActivityEnterView.I0;
                            boolean z3 = p02Var5 != null && p02Var5.length() > 0;
                            if (rx1Var2 != null) {
                                ns5 ns5Var = rx1Var2.R1;
                                if (ns5Var != null) {
                                    if (ns5Var.c0) {
                                        ns5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                rx1Var2.R1 = null;
                                if (z2) {
                                    z = true;
                                    j12Var3.A(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            j12Var3.A(z3, z);
                        }
                    }
                }
                break;
            case 4:
                float f8 = ChatActivityEnterView.s9;
                kb kbVar3 = chatActivityEnterView.b0;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.z1();
                    break;
                }
                break;
            case 5:
                float f9 = ChatActivityEnterView.s9;
                t12 t12Var2 = chatActivityEnterView.R3;
                if (t12Var2 != null) {
                    t12Var2.Y();
                    break;
                }
                break;
            case 6:
                float f10 = ChatActivityEnterView.s9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 >= 0) {
                        o12 D = chatActivityEnterView.D();
                        chatActivityEnterView.U2 = D;
                        l71 d = l71.d(chatActivityEnterView.U);
                        String str = chatActivityEnterView.T2.link;
                        String str2 = D.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = D.b;
                        bz1 bz1Var = new bz1(chatActivityEnterView, (byte) 8);
                        TL_account.TL_businessChatLink c2 = d.c(str);
                        if (c2 != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList3;
                            tL_inputBusinessChatLink.title = c2.title;
                            d.b(c2, tL_inputBusinessChatLink, bz1Var);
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
                    if (!chatActivityEnterView.r3 || (p02Var = chatActivityEnterView.I0) == null || !p02Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.f2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.R(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (j12Var = chatActivityEnterView.Y0) != null) {
                                j12Var.M(false);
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
                            an.i3(new bz1(chatActivityEnterView, (byte) 22), 275L);
                            chatActivityEnterView.Q0(false);
                            break;
                        }
                    }
                } else {
                    n02 n02Var = chatActivityEnterView.q0;
                    if (z4) {
                        if (n02Var != null) {
                            n02Var.c();
                            break;
                        }
                    } else {
                        if (n02Var == null) {
                            n02 n02Var2 = new n02(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.q0 = n02Var2;
                            cw cwVar = n02Var2.c;
                            chatActivityEnterView.getContext();
                            cwVar.setLayoutManager(new xh6());
                            cw cwVar2 = chatActivityEnterView.q0.c;
                            xr0 xr0Var = new xr0();
                            xr0Var.c = new ArrayList();
                            xr0Var.d = new ArrayList();
                            xr0Var.e = new ArrayList();
                            chatActivityEnterView.r0 = xr0Var;
                            cwVar2.setAdapter(xr0Var);
                            chatActivityEnterView.q0.c.setOnItemClickListener(new o02(chatActivityEnterView));
                            chatActivityEnterView.q0.c.setOnItemLongClickListener(new d02(chatActivityEnterView));
                            chatActivityEnterView.q0.setClipToPadding(false);
                            chatActivityEnterView.e2.addView(chatActivityEnterView.q0, tzg.e(-1, -1, 80));
                            chatActivityEnterView.q0.setVisibility(8);
                            fv6 fv6Var = chatActivityEnterView.V8;
                            if (fv6Var != null) {
                                chatActivityEnterView.r0.E(fv6Var);
                            }
                            chatActivityEnterView.B2();
                        }
                        n02 n02Var3 = chatActivityEnterView.q0;
                        if (n02Var3.getVisibility() != 0) {
                            n02Var3.setVisibility(0);
                            n02Var3.c.B0(0);
                            n02Var3.n = true;
                            n02Var3.f = false;
                            break;
                        } else if (n02Var3.f) {
                            n02Var3.f = false;
                            n02Var3.a();
                            n02Var3.d(false);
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
                p02 p02Var6 = chatActivityEnterView.I0;
                String obj2 = p02Var6 != null ? p02Var6.getText().toString() : "";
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
                k02 k02Var = chatActivityEnterView.R0;
                if (k02Var != null && k02Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                dl.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new b02(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                break;
            case 14:
                float f18 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                k02 k02Var2 = chatActivityEnterView3.R0;
                if (k02Var2 != null && k02Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.L1(true, 2147483646, 0, 0L, true);
                break;
            case 15:
                float f19 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                k02 k02Var3 = chatActivityEnterView4.R0;
                if (k02Var3 != null && k02Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.L1(false, 0, 0, 0L, true);
                break;
            case 16:
                float f20 = ChatActivityEnterView.s9;
                vj7 vj7Var = chatActivityEnterView.P0;
                if (vj7Var == null || vj7Var.x0) {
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
                    if (!chatActivityEnterView.M1 || chatActivityEnterView.W1 || (jn9Var = chatActivityEnterView.l1) == null || chatActivityEnterView.T3 == null || jn9Var.getVisibility() != 0 || chatActivityEnterView.l1.getWidth() <= 0 || (tj9Var = chatActivityEnterView.k1) == null) {
                        chatActivityEnterView.H1();
                        break;
                    } else if (chatActivityEnterView.l1.V0 == null) {
                        tj9Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.l1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                        chatActivityEnterView.D5 = null;
                        float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - an.M(3.0f);
                        chatActivityEnterView.W8 = SystemClock.uptimeMillis() + 380;
                        qz1 qz1Var = chatActivityEnterView.j2;
                        if (qz1Var != null) {
                            qz1Var.invalidate();
                        }
                        an.i3(new xk1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                        chatActivityEnterView.I5.setInterpolator(d93.g);
                        chatActivityEnterView.I5.addUpdateListener(new jy1(chatActivityEnterView, b3));
                        chatActivityEnterView.I5.start();
                        lue lueVar = chatActivityEnterView.u1;
                        if (lueVar != null && (bueVar = lueVar.R) != null && bueVar.T) {
                            bueVar.T = false;
                            bueVar.h0 = -1;
                            bueVar.invalidate();
                        }
                        jn9 jn9Var2 = chatActivityEnterView.l1;
                        e02 e02Var = new e02(chatActivityEnterView);
                        RectF rectF = jn9Var2.i0;
                        veb vebVar = jn9Var2.L0;
                        if (jn9Var2.V0 == null && !jn9Var2.Z0) {
                            int width2 = jn9Var2.getWidth();
                            int height2 = jn9Var2.getHeight();
                            if (!jn9Var2.g0 || width2 <= 0 || height2 <= 0) {
                                e02Var.a();
                                break;
                            } else {
                                jn9Var2.setPlaying(false);
                                jn9Var2.s0 = false;
                                jn9Var2.c0 = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f22 = width2;
                                    rectF.set(0.0f, 0.0f, f22, height2);
                                    jn9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i11 = width2;
                                    int i12 = height2;
                                    jn9Var2.c1 = jn9Var2.f();
                                    jn9Var2.b1 = width < f22 / 2.0f;
                                    int max = Math.max(1, Math.round(an.p * 0.75f));
                                    int i13 = 0;
                                    for (int i14 = 0; i14 < i12; i14 += max) {
                                        for (int i15 = 0; i15 < i11; i15 += max) {
                                            int i16 = iArr4[(i14 * i11) + i15];
                                            if ((i16 >>> 24) > 60) {
                                                if (jn9Var2.e(i16)) {
                                                    i13++;
                                                } else {
                                                    i6++;
                                                }
                                            }
                                        }
                                    }
                                    float f23 = i13 > 1100 ? 1100.0f / i13 : 1.0f;
                                    float min = i6 > 0 ? Math.min(1.0f, 360.0f / i6) : 0.0f;
                                    vebVar.a();
                                    vebVar.T = 0.0f;
                                    vebVar.S = 0.0f;
                                    vebVar.e(jn9Var2.c1);
                                    vebVar.b = veb.l(ord.u0(ord.Je, jn9Var2.a), jn9Var2.c1);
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
                                                if (jn9.c(i23 + 3) <= (jn9Var2.e(i21) ? f25 : min)) {
                                                    float f26 = jn9Var2.b1 ? i20 / f22 : 1.0f - (i20 / f22);
                                                    float c3 = (((jn9.c(i23 + 13) * 0.04f) + (0.42f * f26)) * 760.0f) / 1000.0f;
                                                    float c4 = jn9.c(i23 + 11);
                                                    float c5 = jn9.c(i23 + 12);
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
                                                    float g = xr1.g(c4, 0.25f, 0.25f, width - f29, f29);
                                                    f = height;
                                                    jn9Var2.L0.j(f29, f32, g, Math.min(f32, f) - (((jn9.c(i23 + 14) * 9.0f) + 3.0f) * f24), w50.y(f31, 4.0f, f24, width), w50.y(f27, 4.0f, f24, f), ayb.A(f26, 0.3f, 0.8f, (jn9.c(i23 + 15) * 0.2f) + 0.45f), c3);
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
                                    jn9Var2.V0 = createBitmap;
                                    jn9Var2.W0 = i18;
                                    jn9Var2.Y0 = e02Var;
                                    jn9Var2.X0 = SystemClock.uptimeMillis();
                                    jn9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    e02Var.a();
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
                    p02 p02Var7 = chatActivityEnterView.I0;
                    if (p02Var7 != null) {
                        p02Var7.requestFocus();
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
                    p02 p02Var8 = chatActivityEnterView.I0;
                    if (p02Var8 != null) {
                        p02Var8.requestFocus();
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
                if (chatActivityEnterView.q9 == 3 && (t12Var = chatActivityEnterView.R3) != null) {
                    t12Var.X0();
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
                t12 t12Var3 = chatActivityEnterView.R3;
                if (t12Var3 != null && !t12Var3.d()) {
                    t12 t12Var4 = chatActivityEnterView.R3;
                    a22 a22Var = chatActivityEnterView.J0;
                    t12Var4.J0(a22Var, ((i5b) a22Var.c).getText(), true);
                    break;
                }
                break;
        }
    }
}
