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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ew1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ ew1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.X7;
        SharedPreferences.Editor edit = fg7.s1(chatActivityEnterView.R).Y3.edit();
        if (ak0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (fg7.s1(chatActivityEnterView.R).l4.L0.f && fg7.s1(chatActivityEnterView.R).l4.K0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = fg7.s1(chatActivityEnterView.R).Y1(dgc.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            gl.S3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().t8 != null && ak0.e(chatActivityEnterView.getParentFragment().t8.birthday);
        hd hdVar = new hd(3, null, chatActivityEnterView.getContext());
        hdVar.q(200L);
        hdVar.setOnCancelListener(new st0(chatActivityEnterView, zn0.l(chatActivityEnterView.R, null, new lw1(chatActivityEnterView, hdVar, i2, z)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v110, types: [eu, ub9] */
    /* JADX WARN: Type inference failed for: r0v187, types: [mz1] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r2v28, types: [wra] */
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
        bz1 bz1Var;
        iy1 iy1Var;
        mz1 mz1Var;
        oa9 oa9Var;
        w69 w69Var;
        float f;
        int i3;
        int i4;
        float f2;
        float f3;
        tsc tscVar;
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
                    ho3 ho3Var = chatActivityEnterView.j1;
                    if (ho3Var == null || !ho3Var.s()) {
                        ho3 ho3Var2 = chatActivityEnterView.j1;
                        if (ho3Var2 != null && ho3Var2.r()) {
                            iy1 iy1Var2 = chatActivityEnterView.F0;
                            if (iy1Var2 != null) {
                                iy1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    } else {
                        ho3 ho3Var3 = chatActivityEnterView.j1;
                        if (ho3Var3.p0 && ho3Var3.s()) {
                            ho3Var3.v();
                        }
                    }
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.u3 = false;
                        chatActivityEnterView.X1 = 0L;
                        chatActivityEnterView.E2(2, true);
                        break;
                    }
                }
                break;
            case 1:
                int i7 = ChatActivityEnterView.X7;
                gb gbVar = chatActivityEnterView.V;
                if ((gbVar == null || !gbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.O0();
                    break;
                }
                break;
            case 2:
                int i8 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                ov1 ov1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.T7 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.U0()) {
                    if (chatActivityEnterView2.O3.j() > gl.M(20.0f)) {
                        int B0 = chatActivityEnterView2.O3.B0();
                        int j = chatActivityEnterView2.O3.j();
                        if (j <= gl.M(20.0f)) {
                            B0 += j;
                        }
                        if (chatActivityEnterView2.X0) {
                            B0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (B0 < gl.M(200.0f)) {
                            chatActivityEnterView2.v0 = new bw1(chatActivityEnterView2, (byte) 17);
                            chatActivityEnterView2.V();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.O3.x() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        xx1 xx1Var = chatActivityEnterView2.r0;
                        if (xx1Var != null) {
                            xx1Var.e = false;
                            xx1Var.l(new uua[0]);
                            break;
                        } else {
                            fg7 s1 = fg7.s1(chatActivityEnterView2.R);
                            if (chatActivityEnterView2.T7) {
                                peer = chatActivityEnterView2.O3.k();
                            } else {
                                fg7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                                ?? N0 = fg7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                                r14 = N0;
                                peer = N0 != 0 ? N0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.O3.x() != null && !chatActivityEnterView2.O3.x().peers.isEmpty()) {
                                peer = chatActivityEnterView2.O3.x().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = ae2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                            if (chatActivityEnterView2.T7) {
                            } else {
                                ov1Var.getParentLayout().getOverlayContainerView();
                            }
                            xx1 xx1Var2 = new xx1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer2, chatActivityEnterView2.O3.x(), new he(chatActivityEnterView2, r14, s1, b3), chatActivityEnterView2.K4);
                            chatActivityEnterView2.r0 = xx1Var2;
                            xx1Var2.e = true;
                            xx1Var2.c = (short) 220;
                            xx1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.r0.setClippingEnabled(true);
                            chatActivityEnterView2.r0.setFocusable(true);
                            chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(gl.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.r0.setInputMethodMode(2);
                            chatActivityEnterView2.r0.setSoftInputMode(0);
                            chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.r0.b = false;
                            int i9 = -gl.M(4.0f);
                            int[] iArr = new int[2];
                            if (!gl.P1() || ov1Var == null) {
                                i = i9;
                            } else {
                                ov1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i9;
                            }
                            int B02 = chatActivityEnterView2.O3.B0();
                            int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                            int j2 = chatActivityEnterView2.O3.j();
                            if (j2 <= gl.M(20.0f)) {
                                B02 += j2;
                            }
                            if (chatActivityEnterView2.X0) {
                                B02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i9 << 1) + B02) - ((ov1Var == null || !ov1Var.isInBubbleMode()) ? gl.m : 0)) - chatActivityEnterView2.r0.p.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i9) - gl.M(2.0f);
                            } else {
                                int i10 = (ov1Var == null || !ov1Var.isInBubbleMode()) ? gl.m : 0;
                                chatActivityEnterView2.r0.o.getLayoutParams().height = ((B02 - i10) - gl.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i10;
                            }
                            final xx1 xx1Var3 = chatActivityEnterView2.r0;
                            View view2 = xx1Var3.u;
                            ub9 ub9Var = xx1Var3.v;
                            TLRPC.Peer peer3 = xx1Var3.r;
                            sca scaVar = xx1Var3.o;
                            f56 f56Var = xx1Var3.t;
                            ArrayList arrayList = xx1Var3.z;
                            int size = arrayList.size();
                            int i11 = 0;
                            while (i11 < size) {
                                Object obj = arrayList.get(i11);
                                i11++;
                                ((uua) obj).d();
                            }
                            arrayList.clear();
                            f56Var.setPivotX(gl.M(8.0f));
                            f56Var.setPivotY(f56Var.getMeasuredHeight() - gl.M(8.0f));
                            scaVar.setPivotX(0.0f);
                            scaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = xx1Var3.s.peers;
                            if (peer3 != null) {
                                int M = gl.M(54.0f);
                                r17 = 3;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                r16 = 2;
                                int i12 = 0;
                                while (i12 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i12).peer;
                                    View view3 = view2;
                                    ub9 ub9Var2 = ub9Var;
                                    long j3 = peer4.channel_id;
                                    if (j3 == 0 || j3 != peer3.channel_id) {
                                        long j4 = peer4.user_id;
                                        if (j4 == 0 || j4 != peer3.user_id) {
                                            long j5 = peer4.chat_id;
                                            if (j5 == 0 || j5 != peer3.chat_id) {
                                                i12++;
                                                view2 = view3;
                                                ub9Var = ub9Var2;
                                            }
                                        }
                                    }
                                    xx1Var3.w.g1(i12, (size2 - ((arrayList2.size() - 2) * M)) + gl.M(7.0f) + ((i12 == arrayList2.size() + (-1) || ub9Var2.getMeasuredHeight() >= size2) ? 0 : ub9Var2.getMeasuredHeight() % M));
                                    if (ub9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                r17 = 3;
                                r16 = 2;
                            }
                            f56Var.setScaleX(0.25f);
                            f56Var.setScaleY(0.25f);
                            scaVar.setAlpha(0.25f);
                            uua uuaVar = new uua(f56Var, uua.q);
                            uuaVar.m = pp1.j(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            uuaVar.b(new yt3() { // from class: qca
                                @Override // yt3
                                public final void a(uua uuaVar2, float f4, float f5) {
                                    byte b6 = b5;
                                    xx1 xx1Var4 = xx1Var3;
                                    switch (b6) {
                                        case 0:
                                            xx1Var4.o.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            xx1Var4.o.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            uua uuaVar2 = new uua(f56Var, uua.r);
                            uuaVar2.m = pp1.j(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            uuaVar2.b(new yt3() { // from class: qca
                                @Override // yt3
                                public final void a(uua uuaVar22, float f4, float f5) {
                                    byte b62 = b6;
                                    xx1 xx1Var4 = xx1Var3;
                                    switch (b62) {
                                        case 0:
                                            xx1Var4.o.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            xx1Var4.o.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            wt3 wt3Var = uua.v;
                            uua uuaVar3 = new uua(f56Var, wt3Var);
                            uuaVar3.m = pp1.j(1.0f, 750.0f, 1.0f);
                            uua uuaVar4 = new uua(scaVar, wt3Var);
                            uuaVar4.m = pp1.j(1.0f, 750.0f, 1.0f);
                            uua[] uuaVarArr = new uua[4];
                            uuaVarArr[0] = uuaVar;
                            uuaVarArr[1] = uuaVar2;
                            uuaVarArr[r16] = uuaVar3;
                            uuaVarArr[r17] = uuaVar4;
                            for (uua uuaVar5 : Arrays.asList(uuaVarArr)) {
                                arrayList.add(uuaVar5);
                                uuaVar5.a(new j21(xx1Var3, uuaVar5, (byte) 6));
                                uuaVar5.h();
                            }
                            xx1 xx1Var4 = chatActivityEnterView2.r0;
                            chatActivityEnterView2.t0 = i;
                            chatActivityEnterView2.u0 = i2;
                            xx1Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.q0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.s0 = new bw1(chatActivityEnterView2, (byte) 16);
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
                ov1 ov1Var2 = chatActivityEnterView.E3;
                ix1 ix1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f4 = chatActivityEnterView.B0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new en1(chatActivityEnterView, f4, b4));
                        chatActivityEnterView.b7.addListener(new t7(chatActivityEnterView, f4, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(q53.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    gb gbVar2 = chatActivityEnterView.V;
                    if (gbVar2 == null || !gbVar2.f) {
                        if (ix1Var.x) {
                            hx5 hx5Var = chatActivityEnterView.x7;
                            if (hx5Var != null) {
                                hx5Var.v();
                                chatActivityEnterView.x7 = null;
                                break;
                            } else {
                                iy1 iy1Var3 = chatActivityEnterView.F0;
                                if (iy1Var3 != null && ov1Var2 != null) {
                                    iy1Var3.m();
                                    ?? r2 = chatActivityEnterView.b2;
                                    hx5 hx5Var2 = new hx5(r2 != null ? r2 : chatActivityEnterView, chatActivityEnterView.K4, ix1Var, false, false, true);
                                    hx5Var2.i0 = gl.M(280.0f);
                                    ov1.E6(new e67(hx5Var2, chatActivityEnterView.F0), ov1Var2.h, true, true, true, true);
                                    hx5Var2.f0 = true;
                                    hx5Var2.p = new xj1(chatActivityEnterView, hx5Var2, (byte) 27);
                                    chatActivityEnterView.x7 = hx5Var2;
                                    hx5Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.B0) {
                            chatActivityEnterView.k2();
                            break;
                        } else if (chatActivityEnterView.U0() && chatActivityEnterView.U2 == 0) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Z1(0, true);
                                bz1 bz1Var2 = chatActivityEnterView.V0;
                                if (bz1Var2 != null) {
                                    bz1Var2.r(false);
                                }
                                iy1 iy1Var4 = chatActivityEnterView.F0;
                                if (iy1Var4 != null) {
                                    iy1Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.o4) {
                                chatActivityEnterView.b2(false, true, false, true);
                                chatActivityEnterView.a4 = true;
                                gl.e3(new uw1(chatActivityEnterView, (byte) 4), 200L);
                                break;
                            } else {
                                chatActivityEnterView.p1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.j2(1, 0, true, true);
                            bz1 bz1Var3 = chatActivityEnterView.V0;
                            iy1 iy1Var5 = chatActivityEnterView.F0;
                            boolean z3 = iy1Var5 != null && iy1Var5.length() > 0;
                            if (ov1Var2 != null) {
                                kj5 kj5Var = ov1Var2.N1;
                                if (kj5Var != null) {
                                    if (kj5Var.W) {
                                        kj5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                ov1Var2.N1 = null;
                                if (z2) {
                                    z = true;
                                    bz1Var3.B(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            bz1Var3.B(z3, z);
                        }
                    }
                }
                break;
            case 4:
                int i14 = ChatActivityEnterView.X7;
                gb gbVar3 = chatActivityEnterView.V;
                if ((gbVar3 == null || !gbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.R1();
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
                mz1 mz1Var2 = chatActivityEnterView.O3;
                if (mz1Var2 != null) {
                    mz1Var2.f0();
                    break;
                }
                break;
            case 8:
                int i18 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 >= 0) {
                        hz1 C = chatActivityEnterView.C();
                        chatActivityEnterView.R2 = C;
                        d51 d = d51.d(chatActivityEnterView.R);
                        String str = chatActivityEnterView.Q2.link;
                        String str2 = C.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                        uw1 uw1Var = new uw1(chatActivityEnterView, (byte) 5);
                        TL_account.TL_businessChatLink c = d.c(str);
                        if (c != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList3;
                            tL_inputBusinessChatLink.title = c.title;
                            d.b(c, tL_inputBusinessChatLink, uw1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            gl.B3(3.5f, numberTextView, null);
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
                    if (!chatActivityEnterView.o3 || (iy1Var = chatActivityEnterView.F0) == null || !iy1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Z1(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.z();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (bz1Var = chatActivityEnterView.V0) != null) {
                                bz1Var.O(false);
                            }
                        } else if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.V0.O(true);
                        }
                        if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.b2(!chatActivityEnterView.o4, true, false, true);
                            break;
                        }
                    }
                }
                break;
            case 10:
                int i20 = ChatActivityEnterView.X7;
                pp0 pp0Var = chatActivityEnterView.m0;
                boolean z4 = pp0Var.w;
                pp0Var.setOpened(!z4);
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
                            gl.e3(new uw1(chatActivityEnterView, (byte) 19), 275L);
                            chatActivityEnterView.N0(false);
                            break;
                        }
                    }
                } else {
                    fy1 fy1Var = chatActivityEnterView.n0;
                    if (z4) {
                        if (fy1Var != null) {
                            fy1Var.c();
                            break;
                        }
                    } else {
                        if (fy1Var == null) {
                            fy1 fy1Var2 = new fy1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.n0 = fy1Var2;
                            eu euVar = fy1Var2.c;
                            chatActivityEnterView.getContext();
                            euVar.setLayoutManager(new a86());
                            ?? r0 = chatActivityEnterView.n0.c;
                            op0 op0Var = new op0();
                            op0Var.c = new ArrayList();
                            op0Var.d = new ArrayList();
                            op0Var.e = new ArrayList();
                            chatActivityEnterView.o0 = op0Var;
                            r0.setAdapter(op0Var);
                            chatActivityEnterView.n0.c.setOnItemClickListener(new hy1(chatActivityEnterView));
                            chatActivityEnterView.n0.c.setOnItemLongClickListener(new vx1(chatActivityEnterView));
                            chatActivityEnterView.n0.setClipToPadding(false);
                            chatActivityEnterView.b2.addView(chatActivityEnterView.n0, vxe.e(-1, -1, 80));
                            chatActivityEnterView.n0.setVisibility(8);
                            fl6 fl6Var = chatActivityEnterView.A7;
                            if (fl6Var != null) {
                                chatActivityEnterView.o0.E(fl6Var);
                            }
                            chatActivityEnterView.v2();
                        }
                        fy1 fy1Var3 = chatActivityEnterView.n0;
                        if (fy1Var3.getVisibility() != 0) {
                            fy1Var3.setVisibility(0);
                            fy1Var3.c.z0(0);
                            fy1Var3.n = true;
                            fy1Var3.f = false;
                            break;
                        } else if (fy1Var3.f) {
                            fy1Var3.f = false;
                            fy1Var3.a();
                            fy1Var3.d(false);
                            break;
                        }
                    }
                }
                break;
            case 11:
                int i21 = ChatActivityEnterView.X7;
                iy1 iy1Var6 = chatActivityEnterView.F0;
                String obj2 = iy1Var6 != null ? iy1Var6.getText().toString() : "";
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
                z97 z97Var = chatActivityEnterView.M0;
                if (z97Var == null || z97Var.u0) {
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
                cy1 cy1Var = chatActivityEnterView.O0;
                if (cy1Var != null && cy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                ij.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new tx1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                break;
            case 15:
                int i25 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                cy1 cy1Var2 = chatActivityEnterView3.O0;
                if (cy1Var2 != null && cy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.F1(true, 2147483646, 0, 0L, true);
                break;
            case 16:
                int i26 = ChatActivityEnterView.X7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                cy1 cy1Var3 = chatActivityEnterView4.O0;
                if (cy1Var3 != null && cy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.F1(false, 0, 0, 0L, true);
                break;
            case 17:
                int i27 = ChatActivityEnterView.X7;
                if (chatActivityEnterView.V7 == 3 && (mz1Var = chatActivityEnterView.O3) != null) {
                    mz1Var.e1();
                    break;
                }
                break;
            case 18:
                int i28 = ChatActivityEnterView.X7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (!chatActivityEnterView.J1 || chatActivityEnterView.T1 || (oa9Var = chatActivityEnterView.i1) == null || chatActivityEnterView.Q3 == null || oa9Var.getVisibility() != 0 || chatActivityEnterView.i1.getWidth() <= 0 || (w69Var = chatActivityEnterView.h1) == null) {
                        chatActivityEnterView.B1();
                        break;
                    } else if (chatActivityEnterView.i1.S0 == null) {
                        w69Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.i1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                        chatActivityEnterView.A5 = null;
                        float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - gl.M(3.0f);
                        chatActivityEnterView.B7 = SystemClock.uptimeMillis() + 380;
                        kx1 kx1Var = chatActivityEnterView.g2;
                        if (kx1Var != null) {
                            kx1Var.invalidate();
                        }
                        gl.e3(new xj1(chatActivityEnterView, tL_document, (byte) 25), 100L);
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
                        chatActivityEnterView.F5.setInterpolator(q53.g);
                        chatActivityEnterView.F5.addUpdateListener(new fw1(chatActivityEnterView, r3 == true ? 1 : 0));
                        chatActivityEnterView.F5.start();
                        btc btcVar = chatActivityEnterView.r1;
                        if (btcVar != null && (tscVar = btcVar.L) != null && tscVar.R) {
                            tscVar.R = false;
                            tscVar.f0 = -1;
                            tscVar.invalidate();
                        }
                        oa9 oa9Var2 = chatActivityEnterView.i1;
                        wx1 wx1Var = new wx1(chatActivityEnterView);
                        RectF rectF = oa9Var2.f0;
                        m0b m0bVar = oa9Var2.I0;
                        if (oa9Var2.S0 == null && !oa9Var2.W0) {
                            int width2 = oa9Var2.getWidth();
                            int height2 = oa9Var2.getHeight();
                            if (!oa9Var2.d0 || width2 <= 0 || height2 <= 0) {
                                wx1Var.a();
                                break;
                            } else {
                                oa9Var2.setPlaying(false);
                                oa9Var2.p0 = false;
                                oa9Var2.W = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f5 = width2;
                                    rectF.set(0.0f, 0.0f, f5, height2);
                                    oa9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i29 = width2;
                                    int i30 = height2;
                                    oa9Var2.Z0 = oa9Var2.f();
                                    oa9Var2.Y0 = width < f5 / 2.0f;
                                    int max = Math.max(1, Math.round(gl.p * 0.75f));
                                    int i31 = 0;
                                    for (int i32 = 0; i32 < i30; i32 += max) {
                                        for (int i33 = 0; i33 < i29; i33 += max) {
                                            int i34 = iArr4[(i32 * i29) + i33];
                                            if ((i34 >>> 24) > 60) {
                                                if (oa9Var2.e(i34)) {
                                                    i31++;
                                                } else {
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                    float f6 = i31 > 1100 ? 1100.0f / i31 : 1.0f;
                                    float min = i5 > 0 ? Math.min(1.0f, 360.0f / i5) : 0.0f;
                                    m0bVar.a();
                                    m0bVar.T = 0.0f;
                                    m0bVar.S = 0.0f;
                                    m0bVar.e(oa9Var2.Z0);
                                    m0bVar.b = m0b.l(etb.v0(etb.Pe, oa9Var2.a), oa9Var2.Z0);
                                    float f7 = gl.p;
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
                                                if (oa9.c(i42 + 3) <= (oa9Var2.e(i39) ? f6 : min)) {
                                                    float f8 = oa9Var2.Y0 ? i38 / f5 : 1.0f - (i38 / f5);
                                                    float c2 = (((oa9.c(i42 + 13) * 0.04f) + (0.42f * f8)) * 760.0f) / 1000.0f;
                                                    float c3 = oa9.c(i42 + 11);
                                                    float c4 = oa9.c(i42 + 12);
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
                                                    float g = pp1.g(c3, 0.25f, 0.25f, width - f11, f11);
                                                    f = height;
                                                    oa9Var2.I0.j(f11, f14, g, Math.min(f14, f) - (((oa9.c(i42 + 14) * 9.0f) + 3.0f) * f7), m00.x(f13, 4.0f, f7, width), m00.x(f9, 4.0f, f7, f), psb.A(f8, 0.3f, 0.8f, (oa9.c(i42 + 15) * 0.2f) + 0.45f), c2);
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
                                    oa9Var2.S0 = createBitmap;
                                    oa9Var2.T0 = i36;
                                    oa9Var2.V0 = wx1Var;
                                    oa9Var2.U0 = SystemClock.uptimeMillis();
                                    oa9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    wx1Var.a();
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
                    iy1 iy1Var7 = chatActivityEnterView.F0;
                    if (iy1Var7 != null) {
                        iy1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.c3 != null) {
                    if (!chatActivityEnterView.U0() || chatActivityEnterView.U2 != 1) {
                        chatActivityEnterView.j2(1, 1, true, true);
                    } else if (chatActivityEnterView.U0() && chatActivityEnterView.U2 == 1) {
                        chatActivityEnterView.j2(0, 1, true, false);
                    }
                } else if (chatActivityEnterView.e3) {
                    chatActivityEnterView.setFieldText("/");
                    iy1 iy1Var8 = chatActivityEnterView.F0;
                    if (iy1Var8 != null) {
                        iy1Var8.requestFocus();
                    }
                    chatActivityEnterView.o1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.b2(false, false, false, true);
                    break;
                }
                break;
            case 20:
                int i44 = ChatActivityEnterView.X7;
                mz1 mz1Var3 = chatActivityEnterView.O3;
                if (mz1Var3 != null && !mz1Var3.i()) {
                    ?? r02 = chatActivityEnterView.O3;
                    qz1 qz1Var = chatActivityEnterView.G0;
                    r02.a1(qz1Var, ((era) qz1Var.c).getText(), true);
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
