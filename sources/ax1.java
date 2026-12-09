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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ax1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ax1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.W7;
        SharedPreferences.Editor edit = xi7.s1(chatActivityEnterView.R).a4.edit();
        if (yk0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (xi7.s1(chatActivityEnterView.R).n4.N0.f && xi7.s1(chatActivityEnterView.R).n4.M0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = xi7.s1(chatActivityEnterView.R).Y1(njc.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            bm.U3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().t8 != null && yk0.e(chatActivityEnterView.getParentFragment().t8.birthday);
        de deVar = new de(3, null, chatActivityEnterView.getContext());
        deVar.r(200L);
        deVar.setOnCancelListener(new pu0(chatActivityEnterView, wo0.l(chatActivityEnterView.R, null, new hx1(chatActivityEnterView, deVar, i2, z)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v110, types: [cv, hf9] */
    /* JADX WARN: Type inference failed for: r0v187, types: [i02] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r2v28, types: [hva] */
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
        xz1 xz1Var;
        ez1 ez1Var;
        i02 i02Var;
        be9 be9Var;
        la9 la9Var;
        float f;
        int i3;
        int i4;
        float f2;
        float f3;
        dwc dwcVar;
        byte b2 = this.a;
        byte b3 = 19;
        int i5 = 0;
        ?? r3 = 0;
        byte b4 = 1;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i6 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    lp3 lp3Var = chatActivityEnterView.j1;
                    if (lp3Var == null || !lp3Var.s()) {
                        lp3 lp3Var2 = chatActivityEnterView.j1;
                        if (lp3Var2 != null && lp3Var2.r()) {
                            ez1 ez1Var2 = chatActivityEnterView.F0;
                            if (ez1Var2 != null) {
                                ez1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    } else {
                        lp3 lp3Var3 = chatActivityEnterView.j1;
                        if (lp3Var3.p0 && lp3Var3.s()) {
                            lp3Var3.v();
                        }
                    }
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.u3 = false;
                        chatActivityEnterView.X1 = 0L;
                        chatActivityEnterView.B2(2, true);
                        break;
                    }
                }
                break;
            case 1:
                int i7 = ChatActivityEnterView.W7;
                kb kbVar = chatActivityEnterView.V;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.Y0();
                    break;
                }
                break;
            case 2:
                int i8 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                kw1 kw1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.S7 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.T0()) {
                    if (chatActivityEnterView2.O3.i() > bm.M(20.0f)) {
                        int E0 = chatActivityEnterView2.O3.E0();
                        int i9 = chatActivityEnterView2.O3.i();
                        if (i9 <= bm.M(20.0f)) {
                            E0 += i9;
                        }
                        if (chatActivityEnterView2.X0) {
                            E0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (E0 < bm.M(200.0f)) {
                            chatActivityEnterView2.v0 = new xw1(chatActivityEnterView2, (byte) 17);
                            chatActivityEnterView2.V();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.O3.w() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        uy1 uy1Var = chatActivityEnterView2.r0;
                        if (uy1Var != null) {
                            uy1Var.e = false;
                            uy1Var.l(new fya[0]);
                            break;
                        } else {
                            xi7 s1 = xi7.s1(chatActivityEnterView2.R);
                            if (chatActivityEnterView2.S7) {
                                peer = chatActivityEnterView2.O3.j();
                            } else {
                                xi7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                                ?? N0 = xi7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                                r14 = N0;
                                peer = N0 != 0 ? N0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.O3.w() != null && !chatActivityEnterView2.O3.w().peers.isEmpty()) {
                                peer = chatActivityEnterView2.O3.w().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = we2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                            if (chatActivityEnterView2.S7) {
                            } else {
                                kw1Var.getParentLayout().getOverlayContainerView();
                            }
                            uy1 uy1Var2 = new uy1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer2, chatActivityEnterView2.O3.w(), new cf(chatActivityEnterView2, r14, s1, b3), chatActivityEnterView2.K4);
                            chatActivityEnterView2.r0 = uy1Var2;
                            uy1Var2.e = true;
                            uy1Var2.c = (short) 220;
                            uy1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.r0.setClippingEnabled(true);
                            chatActivityEnterView2.r0.setFocusable(true);
                            chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.r0.setInputMethodMode(2);
                            chatActivityEnterView2.r0.setSoftInputMode(0);
                            chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.r0.b = false;
                            int i10 = -bm.M(4.0f);
                            int[] iArr = new int[2];
                            if (!bm.R1() || kw1Var == null) {
                                i = i10;
                            } else {
                                kw1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i10;
                            }
                            int E02 = chatActivityEnterView2.O3.E0();
                            int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                            int i11 = chatActivityEnterView2.O3.i();
                            if (i11 <= bm.M(20.0f)) {
                                E02 += i11;
                            }
                            if (chatActivityEnterView2.X0) {
                                E02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i10 << 1) + E02) - ((kw1Var == null || !kw1Var.isInBubbleMode()) ? bm.m : 0)) - chatActivityEnterView2.r0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i10) - bm.M(2.0f);
                            } else {
                                int i12 = (kw1Var == null || !kw1Var.isInBubbleMode()) ? bm.m : 0;
                                chatActivityEnterView2.r0.p.getLayoutParams().height = ((E02 - i12) - bm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i12;
                            }
                            final uy1 uy1Var3 = chatActivityEnterView2.r0;
                            View view2 = uy1Var3.v;
                            hf9 hf9Var = uy1Var3.w;
                            TLRPC.Peer peer3 = uy1Var3.s;
                            ufa ufaVar = uy1Var3.p;
                            i46 i46Var = uy1Var3.u;
                            ArrayList arrayList = uy1Var3.A;
                            int size = arrayList.size();
                            int i13 = 0;
                            while (i13 < size) {
                                Object obj = arrayList.get(i13);
                                i13++;
                                ((fya) obj).d();
                            }
                            arrayList.clear();
                            i46Var.setPivotX(bm.M(8.0f));
                            i46Var.setPivotY(i46Var.getMeasuredHeight() - bm.M(8.0f));
                            ufaVar.setPivotX(0.0f);
                            ufaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = uy1Var3.t.peers;
                            if (peer3 != null) {
                                int M = bm.M(54.0f);
                                r17 = 3;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                r16 = 2;
                                int i14 = 0;
                                while (i14 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i14).peer;
                                    View view3 = view2;
                                    hf9 hf9Var2 = hf9Var;
                                    long j = peer4.channel_id;
                                    if (j == 0 || j != peer3.channel_id) {
                                        long j2 = peer4.user_id;
                                        if (j2 == 0 || j2 != peer3.user_id) {
                                            long j3 = peer4.chat_id;
                                            if (j3 == 0 || j3 != peer3.chat_id) {
                                                i14++;
                                                view2 = view3;
                                                hf9Var = hf9Var2;
                                            }
                                        }
                                    }
                                    uy1Var3.x.g1(i14, (size2 - ((arrayList2.size() - 2) * M)) + bm.M(7.0f) + ((i14 == arrayList2.size() + (-1) || hf9Var2.getMeasuredHeight() >= size2) ? 0 : hf9Var2.getMeasuredHeight() % M));
                                    if (hf9Var2.computeVerticalScrollOffset() > 0) {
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
                            ufaVar.setAlpha(0.25f);
                            fya fyaVar = new fya(i46Var, fya.q);
                            fyaVar.m = nq1.l(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            fyaVar.b(new cv3() { // from class: sfa
                                @Override // cv3
                                public final void a(fya fyaVar2, float f4, float f5) {
                                    byte b6 = b5;
                                    uy1 uy1Var4 = uy1Var3;
                                    switch (b6) {
                                        case 0:
                                            uy1Var4.p.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            uy1Var4.p.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            fya fyaVar2 = new fya(i46Var, fya.r);
                            fyaVar2.m = nq1.l(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            fyaVar2.b(new cv3() { // from class: sfa
                                @Override // cv3
                                public final void a(fya fyaVar22, float f4, float f5) {
                                    byte b62 = b6;
                                    uy1 uy1Var4 = uy1Var3;
                                    switch (b62) {
                                        case 0:
                                            uy1Var4.p.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            uy1Var4.p.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            av3 av3Var = fya.v;
                            fya fyaVar3 = new fya(i46Var, av3Var);
                            fyaVar3.m = nq1.l(1.0f, 750.0f, 1.0f);
                            fya fyaVar4 = new fya(ufaVar, av3Var);
                            fyaVar4.m = nq1.l(1.0f, 750.0f, 1.0f);
                            fya[] fyaVarArr = new fya[4];
                            fyaVarArr[0] = fyaVar;
                            fyaVarArr[1] = fyaVar2;
                            fyaVarArr[r16] = fyaVar3;
                            fyaVarArr[r17] = fyaVar4;
                            for (fya fyaVar5 : Arrays.asList(fyaVarArr)) {
                                arrayList.add(fyaVar5);
                                fyaVar5.a(new g31(uy1Var3, fyaVar5, (byte) 6));
                                fyaVar5.h();
                            }
                            uy1 uy1Var4 = chatActivityEnterView2.r0;
                            chatActivityEnterView2.t0 = i;
                            chatActivityEnterView2.u0 = i2;
                            uy1Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.q0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.s0 = new xw1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.S7) {
                        chatActivityEnterView2.N0(true, false, true);
                        break;
                    } else {
                        chatActivityEnterView2.N0(true, true, true);
                        break;
                    }
                }
                break;
            case 3:
                int i15 = ChatActivityEnterView.W7;
                kw1 kw1Var2 = chatActivityEnterView.E3;
                fy1 fy1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.a7 == null) {
                        chatActivityEnterView.b7 = true;
                        float f4 = chatActivityEnterView.B0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.a7 = ofFloat;
                        ofFloat.addUpdateListener(new co1(chatActivityEnterView, f4, b4));
                        chatActivityEnterView.a7.addListener(new v7(chatActivityEnterView, f4, (byte) 3));
                        chatActivityEnterView.a7.setDuration(180L);
                        chatActivityEnterView.a7.setInterpolator(t63.i);
                        chatActivityEnterView.a7.start();
                        break;
                    }
                } else {
                    kb kbVar2 = chatActivityEnterView.V;
                    if (kbVar2 == null || !kbVar2.f) {
                        if (fy1Var.x) {
                            wz5 wz5Var = chatActivityEnterView.w7;
                            if (wz5Var != null) {
                                wz5Var.v();
                                chatActivityEnterView.w7 = null;
                                break;
                            } else {
                                ez1 ez1Var3 = chatActivityEnterView.F0;
                                if (ez1Var3 != null && kw1Var2 != null) {
                                    ez1Var3.m();
                                    ?? r2 = chatActivityEnterView.b2;
                                    wz5 wz5Var2 = new wz5(r2 != null ? r2 : chatActivityEnterView, chatActivityEnterView.K4, fy1Var, false, false, true);
                                    wz5Var2.p0 = bm.M(280.0f);
                                    kw1.E6(new t87(wz5Var2, chatActivityEnterView.F0), kw1Var2.h, true, true, true, true);
                                    wz5Var2.l0 = true;
                                    wz5Var2.p = new hk1(chatActivityEnterView, wz5Var2, (byte) 28);
                                    chatActivityEnterView.w7 = wz5Var2;
                                    wz5Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.B0) {
                            chatActivityEnterView.i2();
                            break;
                        } else if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 0) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Y1(0, true);
                                xz1 xz1Var2 = chatActivityEnterView.V0;
                                if (xz1Var2 != null) {
                                    xz1Var2.r(false);
                                }
                                ez1 ez1Var4 = chatActivityEnterView.F0;
                                if (ez1Var4 != null) {
                                    ez1Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.o4) {
                                chatActivityEnterView.Z1(false, true, false, true);
                                chatActivityEnterView.a4 = true;
                                bm.g3(new qx1(chatActivityEnterView, (byte) 4), 200L);
                                break;
                            } else {
                                chatActivityEnterView.o1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.h2(1, 0, true, true);
                            xz1 xz1Var3 = chatActivityEnterView.V0;
                            ez1 ez1Var5 = chatActivityEnterView.F0;
                            boolean z3 = ez1Var5 != null && ez1Var5.length() > 0;
                            if (kw1Var2 != null) {
                                yl5 yl5Var = kw1Var2.N1;
                                if (yl5Var != null) {
                                    if (yl5Var.W) {
                                        yl5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                kw1Var2.N1 = null;
                                if (z2) {
                                    z = true;
                                    xz1Var3.B(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            xz1Var3.B(z3, z);
                        }
                    }
                }
                break;
            case 4:
                int i16 = ChatActivityEnterView.W7;
                kb kbVar3 = chatActivityEnterView.V;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.a2();
                    break;
                }
                break;
            case 5:
                int i17 = ChatActivityEnterView.W7;
                chatActivityEnterView.l1();
                break;
            case 6:
                int i18 = ChatActivityEnterView.W7;
                chatActivityEnterView.p1();
                break;
            case 7:
                int i19 = ChatActivityEnterView.W7;
                i02 i02Var2 = chatActivityEnterView.O3;
                if (i02Var2 != null) {
                    i02Var2.m0();
                    break;
                }
                break;
            case 8:
                int i20 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 >= 0) {
                        d02 C = chatActivityEnterView.C();
                        chatActivityEnterView.R2 = C;
                        a61 d = a61.d(chatActivityEnterView.R);
                        String str = chatActivityEnterView.Q2.link;
                        String str2 = C.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                        qx1 qx1Var = new qx1(chatActivityEnterView, (byte) 5);
                        TL_account.TL_businessChatLink c = d.c(str);
                        if (c != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList3;
                            tL_inputBusinessChatLink.title = c.title;
                            d.b(c, tL_inputBusinessChatLink, qx1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            bm.D3(3.5f, numberTextView, null);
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
                int i21 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (ez1Var = chatActivityEnterView.F0) == null || !ez1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Y1(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.z();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (xz1Var = chatActivityEnterView.V0) != null) {
                                xz1Var.O(false);
                            }
                        } else if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.V0.O(true);
                        }
                        if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.Z1(!chatActivityEnterView.o4, true, false, true);
                            break;
                        }
                    }
                }
                break;
            case 10:
                int i22 = ChatActivityEnterView.W7;
                mq0 mq0Var = chatActivityEnterView.m0;
                boolean z4 = mq0Var.w;
                mq0Var.setOpened(!z4);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.J0()) {
                    if (!z4) {
                        if (!chatActivityEnterView.X0 && !chatActivityEnterView.Y0) {
                            chatActivityEnterView.r1();
                            break;
                        } else {
                            bm.g3(new qx1(chatActivityEnterView, (byte) 19), 275L);
                            chatActivityEnterView.M0(false);
                            break;
                        }
                    }
                } else {
                    cz1 cz1Var = chatActivityEnterView.n0;
                    if (z4) {
                        if (cz1Var != null) {
                            cz1Var.c();
                            break;
                        }
                    } else {
                        if (cz1Var == null) {
                            cz1 cz1Var2 = new cz1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.n0 = cz1Var2;
                            cv cvVar = cz1Var2.c;
                            chatActivityEnterView.getContext();
                            cvVar.setLayoutManager(new ra6());
                            ?? r0 = chatActivityEnterView.n0.c;
                            lq0 lq0Var = new lq0();
                            lq0Var.c = new ArrayList();
                            lq0Var.d = new ArrayList();
                            lq0Var.e = new ArrayList();
                            chatActivityEnterView.o0 = lq0Var;
                            r0.setAdapter(lq0Var);
                            chatActivityEnterView.n0.c.setOnItemClickListener(new dz1(chatActivityEnterView));
                            chatActivityEnterView.n0.c.setOnItemLongClickListener(new sy1(chatActivityEnterView));
                            chatActivityEnterView.n0.setClipToPadding(false);
                            chatActivityEnterView.b2.addView(chatActivityEnterView.n0, k1f.e(-1, -1, 80));
                            chatActivityEnterView.n0.setVisibility(8);
                            wn6 wn6Var = chatActivityEnterView.z7;
                            if (wn6Var != null) {
                                chatActivityEnterView.o0.E(wn6Var);
                            }
                            chatActivityEnterView.s2();
                        }
                        cz1 cz1Var3 = chatActivityEnterView.n0;
                        if (cz1Var3.getVisibility() != 0) {
                            cz1Var3.setVisibility(0);
                            cz1Var3.c.z0(0);
                            cz1Var3.n = true;
                            cz1Var3.f = false;
                            break;
                        } else if (cz1Var3.f) {
                            cz1Var3.f = false;
                            cz1Var3.a();
                            cz1Var3.d(false);
                            break;
                        }
                    }
                }
                break;
            case 11:
                int i23 = ChatActivityEnterView.W7;
                ez1 ez1Var6 = chatActivityEnterView.F0;
                String obj2 = ez1Var6 != null ? ez1Var6.getText().toString() : "";
                int indexOf = obj2.indexOf(32);
                if (indexOf != -1 && indexOf != obj2.length() - 1) {
                    chatActivityEnterView.setFieldText(obj2.substring(0, indexOf + 1));
                    break;
                } else {
                    chatActivityEnterView.setFieldText("");
                    break;
                }
            case 12:
                int i24 = ChatActivityEnterView.W7;
                pc7 pc7Var = chatActivityEnterView.M0;
                if (pc7Var == null || pc7Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.D1();
                        break;
                    }
                }
                break;
            case 13:
                int i25 = ChatActivityEnterView.W7;
                chatActivityEnterView.p1();
                break;
            case 14:
                int i26 = ChatActivityEnterView.W7;
                zy1 zy1Var = chatActivityEnterView.O0;
                if (zy1Var != null && zy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                dk.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new qy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                break;
            case 15:
                int i27 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                zy1 zy1Var2 = chatActivityEnterView3.O0;
                if (zy1Var2 != null && zy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.E1(true, 2147483646, 0, 0L, true);
                break;
            case 16:
                int i28 = ChatActivityEnterView.W7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                zy1 zy1Var3 = chatActivityEnterView4.O0;
                if (zy1Var3 != null && zy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.E1(false, 0, 0, 0L, true);
                break;
            case 17:
                int i29 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.U7 == 3 && (i02Var = chatActivityEnterView.O3) != null) {
                    i02Var.k1();
                    break;
                }
                break;
            case 18:
                int i30 = ChatActivityEnterView.W7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (!chatActivityEnterView.J1 || chatActivityEnterView.T1 || (be9Var = chatActivityEnterView.i1) == null || chatActivityEnterView.Q3 == null || be9Var.getVisibility() != 0 || chatActivityEnterView.i1.getWidth() <= 0 || (la9Var = chatActivityEnterView.h1) == null) {
                        chatActivityEnterView.A1();
                        break;
                    } else if (chatActivityEnterView.i1.S0 == null) {
                        la9Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.i1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                        chatActivityEnterView.A5 = null;
                        float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - bm.M(3.0f);
                        chatActivityEnterView.A7 = SystemClock.uptimeMillis() + 380;
                        hy1 hy1Var = chatActivityEnterView.g2;
                        if (hy1Var != null) {
                            hy1Var.invalidate();
                        }
                        bm.g3(new hk1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                        chatActivityEnterView.F5.setInterpolator(t63.g);
                        chatActivityEnterView.F5.addUpdateListener(new bx1(chatActivityEnterView, r3 == true ? 1 : 0));
                        chatActivityEnterView.F5.start();
                        mwc mwcVar = chatActivityEnterView.r1;
                        if (mwcVar != null && (dwcVar = mwcVar.L) != null && dwcVar.R) {
                            dwcVar.R = false;
                            dwcVar.f0 = -1;
                            dwcVar.invalidate();
                        }
                        be9 be9Var2 = chatActivityEnterView.i1;
                        ty1 ty1Var = new ty1(chatActivityEnterView);
                        RectF rectF = be9Var2.f0;
                        w3b w3bVar = be9Var2.I0;
                        if (be9Var2.S0 == null && !be9Var2.W0) {
                            int width2 = be9Var2.getWidth();
                            int height2 = be9Var2.getHeight();
                            if (!be9Var2.d0 || width2 <= 0 || height2 <= 0) {
                                ty1Var.a();
                                break;
                            } else {
                                be9Var2.setPlaying(false);
                                be9Var2.p0 = false;
                                be9Var2.W = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f5 = width2;
                                    rectF.set(0.0f, 0.0f, f5, height2);
                                    be9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i31 = width2;
                                    int i32 = height2;
                                    be9Var2.Z0 = be9Var2.f();
                                    be9Var2.Y0 = width < f5 / 2.0f;
                                    int max = Math.max(1, Math.round(bm.p * 0.75f));
                                    int i33 = 0;
                                    for (int i34 = 0; i34 < i32; i34 += max) {
                                        for (int i35 = 0; i35 < i31; i35 += max) {
                                            int i36 = iArr4[(i34 * i31) + i35];
                                            if ((i36 >>> 24) > 60) {
                                                if (be9Var2.e(i36)) {
                                                    i33++;
                                                } else {
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                    float f6 = i33 > 1100 ? 1100.0f / i33 : 1.0f;
                                    float min = i5 > 0 ? Math.min(1.0f, 360.0f / i5) : 0.0f;
                                    w3bVar.a();
                                    w3bVar.T = 0.0f;
                                    w3bVar.S = 0.0f;
                                    w3bVar.e(be9Var2.Z0);
                                    w3bVar.b = w3b.l(nwb.w0(nwb.Pe, be9Var2.a), be9Var2.Z0);
                                    float f7 = bm.p;
                                    int i37 = 0;
                                    int i38 = 0;
                                    int i39 = 0;
                                    while (i37 < i32) {
                                        int i40 = 0;
                                        while (i40 < i31) {
                                            int i41 = iArr4[(i37 * i31) + i40];
                                            int i42 = i31;
                                            int i43 = i32;
                                            if ((i41 >>> 24) > 60) {
                                                i39++;
                                                int i44 = i39 * 7;
                                                if (be9.c(i44 + 3) <= (be9Var2.e(i41) ? f6 : min)) {
                                                    float f8 = be9Var2.Y0 ? i40 / f5 : 1.0f - (i40 / f5);
                                                    float c2 = (((be9.c(i44 + 13) * 0.04f) + (0.42f * f8)) * 760.0f) / 1000.0f;
                                                    float c3 = be9.c(i44 + 11);
                                                    float c4 = be9.c(i44 + 12);
                                                    float f9 = c3 - 0.5f;
                                                    f2 = f6;
                                                    float f10 = max;
                                                    i3 = max;
                                                    float f11 = (f9 * f10) + i40;
                                                    float f12 = i37;
                                                    i4 = i37;
                                                    float f13 = c4 - 0.5f;
                                                    float f14 = (f13 * f10) + f12;
                                                    f3 = min;
                                                    float i45 = nq1.i(c3, 0.25f, 0.25f, width - f11, f11);
                                                    f = height;
                                                    be9Var2.I0.j(f11, f14, i45, Math.min(f14, f) - (((be9.c(i44 + 14) * 9.0f) + 3.0f) * f7), k10.x(f13, 4.0f, f7, width), k10.x(f9, 4.0f, f7, f), kwb.z(f8, 0.3f, 0.8f, (be9.c(i44 + 15) * 0.2f) + 0.45f), c2);
                                                    i38++;
                                                    i40 += i3;
                                                    height = f;
                                                    min = f3;
                                                    i31 = i42;
                                                    i32 = i43;
                                                    f6 = f2;
                                                    max = i3;
                                                    i37 = i4;
                                                }
                                            }
                                            f = height;
                                            i3 = max;
                                            i4 = i37;
                                            f2 = f6;
                                            f3 = min;
                                            i40 += i3;
                                            height = f;
                                            min = f3;
                                            i31 = i42;
                                            i32 = i43;
                                            f6 = f2;
                                            max = i3;
                                            i37 = i4;
                                        }
                                        i37 += max;
                                        i32 = i32;
                                    }
                                    be9Var2.S0 = createBitmap;
                                    be9Var2.T0 = i38;
                                    be9Var2.V0 = ty1Var;
                                    be9Var2.U0 = SystemClock.uptimeMillis();
                                    be9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    ty1Var.a();
                                    return;
                                }
                            }
                        }
                    }
                }
                break;
            case 19:
                int i46 = ChatActivityEnterView.W7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.r(false);
                    ez1 ez1Var7 = chatActivityEnterView.F0;
                    if (ez1Var7 != null) {
                        ez1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.c3 != null) {
                    if (!chatActivityEnterView.T0() || chatActivityEnterView.U2 != 1) {
                        chatActivityEnterView.h2(1, 1, true, true);
                    } else if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 1) {
                        chatActivityEnterView.h2(0, 1, true, false);
                    }
                } else if (chatActivityEnterView.e3) {
                    chatActivityEnterView.setFieldText("/");
                    ez1 ez1Var8 = chatActivityEnterView.F0;
                    if (ez1Var8 != null) {
                        ez1Var8.requestFocus();
                    }
                    chatActivityEnterView.n1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.Z1(false, false, false, true);
                    break;
                }
                break;
            case 20:
                int i47 = ChatActivityEnterView.W7;
                i02 i02Var3 = chatActivityEnterView.O3;
                if (i02Var3 != null && !i02Var3.e()) {
                    ?? r02 = chatActivityEnterView.O3;
                    m02 m02Var = chatActivityEnterView.G0;
                    r02.d1(m02Var, ((qua) m02Var.c).getText(), true);
                    break;
                }
                break;
            case 21:
                a(view);
                break;
            default:
                int i48 = ChatActivityEnterView.W7;
                chatActivityEnterView.v0();
                break;
        }
    }
}
