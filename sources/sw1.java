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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sw1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ sw1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        int i = ChatActivityEnterView.f8;
        SharedPreferences.Editor edit = ye7.t1(chatActivityEnterView.R).Y3.edit();
        if (pk0.d(chatActivityEnterView.E3.s8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (ye7.t1(chatActivityEnterView.R).m4.K0.f && ye7.t1(chatActivityEnterView.R).m4.J0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Z1 = ye7.t1(chatActivityEnterView.R).Z1(aec.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().s8 == null || !chatActivityEnterView.getParentFragment().s8.display_gifts_button) && (Z1 == null || !Z1.display_gifts_button)) {
            hm.R3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().s8 != null && pk0.e(chatActivityEnterView.getParentFragment().s8.birthday);
        ie ieVar = new ie(3, null, chatActivityEnterView.getContext());
        ieVar.q(200L);
        ieVar.setOnCancelListener(new gu0(chatActivityEnterView, oo0.l(chatActivityEnterView.R, null, new xw1(chatActivityEnterView, ieVar, i2, z)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v109, types: [fv, u99] */
    /* JADX WARN: Type inference failed for: r0v188, types: [xz1] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r2v28, types: [rpa] */
    /* JADX WARN: Type inference failed for: r5v7, types: [org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ChatActivityEnterView.RecordCircle recordCircle;
        TLRPC.Peer peer;
        int i;
        int i2;
        ?? r16;
        byte b;
        ?? r17;
        boolean z;
        boolean z2;
        mz1 mz1Var;
        ty1 ty1Var;
        m89 m89Var;
        t49 t49Var;
        float f;
        int i3;
        float f2;
        int i4;
        float f3;
        float f4;
        oqc oqcVar;
        xz1 xz1Var;
        byte b2 = this.a;
        int i5 = 0;
        ?? r7 = 0;
        byte b3 = 1;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i6 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    io3 io3Var = chatActivityEnterView.j1;
                    if (io3Var == null || !io3Var.s()) {
                        io3 io3Var2 = chatActivityEnterView.j1;
                        if (io3Var2 != null && io3Var2.r()) {
                            ty1 ty1Var2 = chatActivityEnterView.F0;
                            if (ty1Var2 != null) {
                                ty1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    } else {
                        io3 io3Var3 = chatActivityEnterView.j1;
                        if (io3Var3.p0 && io3Var3.s()) {
                            io3Var3.v();
                        }
                    }
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.u3 = false;
                        chatActivityEnterView.X1 = 0L;
                        chatActivityEnterView.H2(2, true);
                        break;
                    }
                }
                break;
            case 1:
                int i7 = ChatActivityEnterView.f8;
                hb hbVar = chatActivityEnterView.V;
                if ((hbVar == null || !hbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.V0();
                    break;
                }
                break;
            case 2:
                int i8 = ChatActivityEnterView.f8;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                zv1 zv1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.b8 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.V0()) {
                    if (chatActivityEnterView2.O3.j() > hm.L(20.0f)) {
                        int z0 = chatActivityEnterView2.O3.z0();
                        int j = chatActivityEnterView2.O3.j();
                        if (j <= hm.L(20.0f)) {
                            z0 += j;
                        }
                        if (chatActivityEnterView2.X0) {
                            z0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (z0 < hm.L(200.0f)) {
                            chatActivityEnterView2.v0 = new ow1(chatActivityEnterView2, (byte) 16);
                            chatActivityEnterView2.U();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.O3.x() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        jy1 jy1Var = chatActivityEnterView2.r0;
                        if (jy1Var != null) {
                            jy1Var.e = false;
                            jy1Var.l(new qsa[0]);
                            break;
                        } else {
                            ye7 t1 = ye7.t1(chatActivityEnterView2.R);
                            if (chatActivityEnterView2.b8) {
                                peer = chatActivityEnterView2.O3.l();
                            } else {
                                ye7.t1(chatActivityEnterView2.R).N0(Long.valueOf(-chatActivityEnterView2.F3));
                                ?? O0 = ye7.t1(chatActivityEnterView2.R).O0(-chatActivityEnterView2.F3);
                                r12 = O0;
                                peer = O0 != 0 ? O0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.O3.x() != null && !chatActivityEnterView2.O3.x().peers.isEmpty()) {
                                peer = chatActivityEnterView2.O3.x().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = de2.V(t1.N0(Long.valueOf(-chatActivityEnterView2.F3)));
                            if (chatActivityEnterView2.b8) {
                            } else {
                                zv1Var.getParentLayout().getOverlayContainerView();
                            }
                            jy1 jy1Var2 = new jy1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, t1, V, peer2, chatActivityEnterView2.O3.x(), new jf((Object) chatActivityEnterView2, (Object) r12, (Object) t1, (byte) 19), chatActivityEnterView2.K4);
                            chatActivityEnterView2.r0 = jy1Var2;
                            jy1Var2.e = true;
                            jy1Var2.c = (short) 220;
                            jy1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.r0.setClippingEnabled(true);
                            chatActivityEnterView2.r0.setFocusable(true);
                            chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(hm.L(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.r0.setInputMethodMode(2);
                            chatActivityEnterView2.r0.setSoftInputMode(0);
                            chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.r0.b = false;
                            int i9 = -hm.L(4.0f);
                            int[] iArr = new int[2];
                            if (!hm.O1() || zv1Var == null) {
                                i = i9;
                            } else {
                                zv1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i9;
                            }
                            int z02 = chatActivityEnterView2.O3.z0();
                            int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                            int j2 = chatActivityEnterView2.O3.j();
                            if (j2 <= hm.L(20.0f)) {
                                z02 += j2;
                            }
                            if (chatActivityEnterView2.X0) {
                                z02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i9 << 1) + z02) - ((zv1Var == null || !zv1Var.isInBubbleMode()) ? hm.m : 0)) - chatActivityEnterView2.r0.p.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i9) - hm.L(2.0f);
                            } else {
                                int i10 = (zv1Var == null || !zv1Var.isInBubbleMode()) ? hm.m : 0;
                                chatActivityEnterView2.r0.o.getLayoutParams().height = ((z02 - i10) - hm.L(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i10;
                            }
                            final jy1 jy1Var3 = chatActivityEnterView2.r0;
                            View view2 = jy1Var3.u;
                            u99 u99Var = jy1Var3.v;
                            TLRPC.Peer peer3 = jy1Var3.r;
                            oaa oaaVar = jy1Var3.o;
                            a46 a46Var = jy1Var3.t;
                            ArrayList arrayList = jy1Var3.z;
                            int size = arrayList.size();
                            int i11 = 0;
                            while (i11 < size) {
                                Object obj = arrayList.get(i11);
                                i11++;
                                ((qsa) obj).d();
                            }
                            arrayList.clear();
                            a46Var.setPivotX(hm.L(8.0f));
                            a46Var.setPivotY(a46Var.getMeasuredHeight() - hm.L(8.0f));
                            oaaVar.setPivotX(0.0f);
                            oaaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = jy1Var3.s.peers;
                            if (peer3 != null) {
                                int L = hm.L(54.0f);
                                r17 = 3;
                                int size2 = arrayList2.size() * L;
                                r16 = 2;
                                b = 1;
                                int i12 = 0;
                                while (i12 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i12).peer;
                                    View view3 = view2;
                                    u99 u99Var2 = u99Var;
                                    long j3 = peer4.channel_id;
                                    if (j3 == 0 || j3 != peer3.channel_id) {
                                        long j4 = peer4.user_id;
                                        if (j4 == 0 || j4 != peer3.user_id) {
                                            long j5 = peer4.chat_id;
                                            if (j5 == 0 || j5 != peer3.chat_id) {
                                                i12++;
                                                view2 = view3;
                                                u99Var = u99Var2;
                                            }
                                        }
                                    }
                                    jy1Var3.w.g1(i12, (size2 - ((arrayList2.size() - 2) * L)) + hm.L(7.0f) + ((i12 == arrayList2.size() + (-1) || u99Var2.getMeasuredHeight() >= size2) ? 0 : u99Var2.getMeasuredHeight() % L));
                                    if (u99Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                r16 = 2;
                                b = 1;
                                r17 = 3;
                            }
                            a46Var.setScaleX(0.25f);
                            a46Var.setScaleY(0.25f);
                            oaaVar.setAlpha(0.25f);
                            qsa qsaVar = new qsa(a46Var, qsa.q);
                            qsaVar.m = bq1.j(1.0f, 750.0f, 1.0f);
                            final byte b4 = 0;
                            qsaVar.b(new zt3() { // from class: laa
                                @Override // zt3
                                public final void a(qsa qsaVar2, float f5, float f6) {
                                    byte b5 = b4;
                                    jy1 jy1Var4 = jy1Var3;
                                    switch (b5) {
                                        case 0:
                                            jy1Var4.o.setScaleX(1.0f / f5);
                                            break;
                                        default:
                                            jy1Var4.o.setScaleY(1.0f / f5);
                                            break;
                                    }
                                }
                            });
                            qsa qsaVar2 = new qsa(a46Var, qsa.r);
                            qsaVar2.m = bq1.j(1.0f, 750.0f, 1.0f);
                            final byte b5 = b;
                            qsaVar2.b(new zt3() { // from class: laa
                                @Override // zt3
                                public final void a(qsa qsaVar22, float f5, float f6) {
                                    byte b52 = b5;
                                    jy1 jy1Var4 = jy1Var3;
                                    switch (b52) {
                                        case 0:
                                            jy1Var4.o.setScaleX(1.0f / f5);
                                            break;
                                        default:
                                            jy1Var4.o.setScaleY(1.0f / f5);
                                            break;
                                    }
                                }
                            });
                            xt3 xt3Var = qsa.v;
                            qsa qsaVar3 = new qsa(a46Var, xt3Var);
                            qsaVar3.m = bq1.j(1.0f, 750.0f, 1.0f);
                            qsa qsaVar4 = new qsa(oaaVar, xt3Var);
                            qsaVar4.m = bq1.j(1.0f, 750.0f, 1.0f);
                            qsa[] qsaVarArr = new qsa[4];
                            qsaVarArr[0] = qsaVar;
                            qsaVarArr[1] = qsaVar2;
                            qsaVarArr[r16] = qsaVar3;
                            qsaVarArr[r17] = qsaVar4;
                            for (qsa qsaVar5 : Arrays.asList(qsaVarArr)) {
                                arrayList.add(qsaVar5);
                                qsaVar5.a(new x21(jy1Var3, qsaVar5, (byte) 7));
                                qsaVar5.h();
                            }
                            jy1 jy1Var4 = chatActivityEnterView2.r0;
                            chatActivityEnterView2.t0 = i;
                            chatActivityEnterView2.u0 = i2;
                            jy1Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.q0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.s0 = new ow1(chatActivityEnterView2, (byte) 15);
                    if (chatActivityEnterView2.b8) {
                        chatActivityEnterView2.O0(true, false, true);
                        break;
                    } else {
                        chatActivityEnterView2.O0(true, true, true);
                        break;
                    }
                }
                break;
            case 3:
                int i13 = ChatActivityEnterView.f8;
                zv1 zv1Var2 = chatActivityEnterView.E3;
                ux1 ux1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f5 = chatActivityEnterView.B0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new qn1(chatActivityEnterView, f5, b3));
                        chatActivityEnterView.b7.addListener(new t7(chatActivityEnterView, f5, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(r53.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    hb hbVar2 = chatActivityEnterView.V;
                    if (hbVar2 == null || !hbVar2.f) {
                        if (ux1Var.x) {
                            bw5 bw5Var = chatActivityEnterView.F7;
                            if (bw5Var != null) {
                                bw5Var.u();
                                chatActivityEnterView.F7 = null;
                                break;
                            } else {
                                ty1 ty1Var3 = chatActivityEnterView.F0;
                                if (ty1Var3 != null && zv1Var2 != null) {
                                    ty1Var3.m();
                                    ?? r2 = chatActivityEnterView.b2;
                                    bw5 bw5Var2 = new bw5(r2 != null ? r2 : chatActivityEnterView, chatActivityEnterView.K4, ux1Var, false, false, true);
                                    bw5Var2.d0 = hm.L(280.0f);
                                    zv1.E6(new y47(bw5Var2, chatActivityEnterView.F0), zv1Var2.h, true, true, true, true);
                                    bw5Var2.a0 = true;
                                    bw5Var2.p = new vj1(chatActivityEnterView, bw5Var2, (byte) 28);
                                    chatActivityEnterView.F7 = bw5Var2;
                                    bw5Var2.a0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.B0) {
                            chatActivityEnterView.l2();
                            break;
                        } else if (chatActivityEnterView.V0() && chatActivityEnterView.U2 == 0) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.b2(0, true);
                                mz1 mz1Var2 = chatActivityEnterView.V0;
                                if (mz1Var2 != null) {
                                    mz1Var2.r(false);
                                }
                                ty1 ty1Var4 = chatActivityEnterView.F0;
                                if (ty1Var4 != null) {
                                    ty1Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.o4) {
                                chatActivityEnterView.c2(false, true, false, true);
                                chatActivityEnterView.a4 = true;
                                hm.d3(new ix1(chatActivityEnterView, (byte) 5), 200L);
                                break;
                            } else {
                                chatActivityEnterView.r1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.k2(1, 0, true, true);
                            mz1 mz1Var3 = chatActivityEnterView.V0;
                            ty1 ty1Var5 = chatActivityEnterView.F0;
                            boolean z3 = ty1Var5 != null && ty1Var5.length() > 0;
                            if (zv1Var2 != null) {
                                ei5 ei5Var = zv1Var2.N1;
                                if (ei5Var != null) {
                                    if (ei5Var.W) {
                                        ei5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                zv1Var2.N1 = null;
                                if (z2) {
                                    z = true;
                                    mz1Var3.A(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            mz1Var3.A(z3, z);
                        }
                    }
                }
                break;
            case 4:
                int i14 = ChatActivityEnterView.f8;
                hb hbVar3 = chatActivityEnterView.V;
                if ((hbVar3 == null || !hbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.S1();
                    break;
                }
                break;
            case 5:
                int i15 = ChatActivityEnterView.f8;
                xz1 xz1Var2 = chatActivityEnterView.O3;
                if (xz1Var2 != null) {
                    xz1Var2.f0();
                    break;
                }
                break;
            case 6:
                int i16 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 >= 0) {
                        sz1 C = chatActivityEnterView.C();
                        chatActivityEnterView.R2 = C;
                        r51 d = r51.d(chatActivityEnterView.R);
                        String str = chatActivityEnterView.Q2.link;
                        String str2 = C.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = C.b;
                        ix1 ix1Var = new ix1(chatActivityEnterView, (byte) 6);
                        TL_account.TL_businessChatLink c = d.c(str);
                        if (c != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList3;
                            tL_inputBusinessChatLink.title = c.title;
                            d.b(c, tL_inputBusinessChatLink, ix1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.c0;
                        if (numberTextView != null) {
                            hm.A3(3.5f, numberTextView, null);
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
            case 7:
                int i17 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (ty1Var = chatActivityEnterView.F0) == null || !ty1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.b2(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.y();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.P(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (mz1Var = chatActivityEnterView.V0) != null) {
                                mz1Var.N(false);
                            }
                        } else if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.V0.N(true);
                        }
                        if (!chatActivityEnterView.t4) {
                            chatActivityEnterView.c2(!chatActivityEnterView.o4, true, false, true);
                            break;
                        }
                    }
                }
                break;
            case 8:
                int i18 = ChatActivityEnterView.f8;
                chatActivityEnterView.o1();
                break;
            case 9:
                int i19 = ChatActivityEnterView.f8;
                eq0 eq0Var = chatActivityEnterView.m0;
                boolean z4 = eq0Var.w;
                eq0Var.setOpened(!z4);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.K0()) {
                    if (!z4) {
                        if (!chatActivityEnterView.X0 && !chatActivityEnterView.Y0) {
                            chatActivityEnterView.u1();
                            break;
                        } else {
                            hm.d3(new ix1(chatActivityEnterView, (byte) 20), 275L);
                            chatActivityEnterView.N0(false);
                            break;
                        }
                    }
                } else {
                    ry1 ry1Var = chatActivityEnterView.n0;
                    if (z4) {
                        if (ry1Var != null) {
                            ry1Var.c();
                            break;
                        }
                    } else {
                        if (ry1Var == null) {
                            ry1 ry1Var2 = new ry1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.n0 = ry1Var2;
                            fv fvVar = ry1Var2.c;
                            chatActivityEnterView.getContext();
                            fvVar.setLayoutManager(new v66());
                            ?? r0 = chatActivityEnterView.n0.c;
                            dq0 dq0Var = new dq0();
                            dq0Var.c = new ArrayList();
                            dq0Var.d = new ArrayList();
                            dq0Var.e = new ArrayList();
                            chatActivityEnterView.o0 = dq0Var;
                            r0.setAdapter(dq0Var);
                            chatActivityEnterView.n0.c.setOnItemClickListener(new sy1(chatActivityEnterView));
                            chatActivityEnterView.n0.c.setOnItemLongClickListener(new hy1(chatActivityEnterView));
                            chatActivityEnterView.n0.setClipToPadding(false);
                            chatActivityEnterView.b2.addView(chatActivityEnterView.n0, dve.e(-1, -1, 80));
                            chatActivityEnterView.n0.setVisibility(8);
                            zj6 zj6Var = chatActivityEnterView.I7;
                            if (zj6Var != null) {
                                chatActivityEnterView.o0.E(zj6Var);
                            }
                            chatActivityEnterView.y2();
                        }
                        ry1 ry1Var3 = chatActivityEnterView.n0;
                        if (ry1Var3.getVisibility() != 0) {
                            ry1Var3.setVisibility(0);
                            ry1Var3.c.x0(0);
                            ry1Var3.n = true;
                            ry1Var3.f = false;
                            break;
                        } else if (ry1Var3.f) {
                            ry1Var3.f = false;
                            ry1Var3.a();
                            ry1Var3.d(false);
                            break;
                        }
                    }
                }
                break;
            case 10:
                int i20 = ChatActivityEnterView.f8;
                chatActivityEnterView.s1();
                break;
            case 11:
                int i21 = ChatActivityEnterView.f8;
                chatActivityEnterView.s1();
                break;
            case 12:
                int i22 = ChatActivityEnterView.f8;
                ty1 ty1Var6 = chatActivityEnterView.F0;
                String obj2 = ty1Var6 != null ? ty1Var6.getText().toString() : "";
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
                int i23 = ChatActivityEnterView.f8;
                oy1 oy1Var = chatActivityEnterView.O0;
                if (oy1Var != null && oy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                jk.J(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new fy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                break;
            case 14:
                int i24 = ChatActivityEnterView.f8;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                oy1 oy1Var2 = chatActivityEnterView3.O0;
                if (oy1Var2 != null && oy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.H1(true, 2147483646, 0, 0L, true);
                break;
            case 15:
                int i25 = ChatActivityEnterView.f8;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                oy1 oy1Var3 = chatActivityEnterView4.O0;
                if (oy1Var3 != null && oy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.H1(false, 0, 0, 0L, true);
                break;
            case 16:
                int i26 = ChatActivityEnterView.f8;
                r87 r87Var = chatActivityEnterView.M0;
                if (r87Var == null || r87Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.G1();
                        break;
                    }
                }
                break;
            case 17:
                int i27 = ChatActivityEnterView.f8;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (!chatActivityEnterView.J1 || chatActivityEnterView.T1 || (m89Var = chatActivityEnterView.i1) == null || chatActivityEnterView.Q3 == null || m89Var.getVisibility() != 0 || chatActivityEnterView.i1.getWidth() <= 0 || (t49Var = chatActivityEnterView.h1) == null) {
                        chatActivityEnterView.D1();
                        break;
                    } else if (chatActivityEnterView.i1.S0 == null) {
                        t49Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.i1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                        chatActivityEnterView.A5 = null;
                        float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - hm.L(3.0f);
                        chatActivityEnterView.J7 = SystemClock.uptimeMillis() + 380;
                        wx1 wx1Var = chatActivityEnterView.g2;
                        if (wx1Var != null) {
                            wx1Var.invalidate();
                        }
                        hm.d3(new vj1(chatActivityEnterView, tL_document, (byte) 26), 100L);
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
                        chatActivityEnterView.F5.setInterpolator(r53.g);
                        chatActivityEnterView.F5.addUpdateListener(new tw1(chatActivityEnterView, r7 == true ? 1 : 0));
                        chatActivityEnterView.F5.start();
                        wqc wqcVar = chatActivityEnterView.r1;
                        if (wqcVar != null && (oqcVar = wqcVar.L) != null && oqcVar.R) {
                            oqcVar.R = false;
                            oqcVar.f0 = -1;
                            oqcVar.invalidate();
                        }
                        m89 m89Var2 = chatActivityEnterView.i1;
                        iy1 iy1Var = new iy1(chatActivityEnterView);
                        RectF rectF = m89Var2.f0;
                        hya hyaVar = m89Var2.I0;
                        if (m89Var2.S0 == null && !m89Var2.W0) {
                            int width2 = m89Var2.getWidth();
                            int height2 = m89Var2.getHeight();
                            if (!m89Var2.d0 || width2 <= 0 || height2 <= 0) {
                                iy1Var.a();
                                break;
                            } else {
                                m89Var2.setPlaying(false);
                                m89Var2.p0 = false;
                                m89Var2.W = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f6 = width2;
                                    rectF.set(0.0f, 0.0f, f6, height2);
                                    m89Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i28 = width2;
                                    int i29 = height2;
                                    m89Var2.Z0 = m89Var2.f();
                                    m89Var2.Y0 = width < f6 / 2.0f;
                                    int max = Math.max(1, Math.round(hm.p * 0.75f));
                                    int i30 = 0;
                                    for (int i31 = 0; i31 < i29; i31 += max) {
                                        for (int i32 = 0; i32 < i28; i32 += max) {
                                            int i33 = iArr4[(i31 * i28) + i32];
                                            if ((i33 >>> 24) > 60) {
                                                if (m89Var2.e(i33)) {
                                                    i30++;
                                                } else {
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                    float f7 = i30 > 1100 ? 1100.0f / i30 : 1.0f;
                                    float min = i5 > 0 ? Math.min(1.0f, 360.0f / i5) : 0.0f;
                                    hyaVar.a();
                                    hyaVar.T = 0.0f;
                                    hyaVar.S = 0.0f;
                                    hyaVar.e(m89Var2.Z0);
                                    hyaVar.b = hya.l(brb.v0(brb.Pe, m89Var2.a), m89Var2.Z0);
                                    float f8 = hm.p;
                                    int i34 = 0;
                                    int i35 = 0;
                                    int i36 = 0;
                                    while (i34 < i29) {
                                        int i37 = 0;
                                        while (i37 < i28) {
                                            int i38 = iArr4[(i34 * i28) + i37];
                                            int i39 = i28;
                                            int i40 = i29;
                                            if ((i38 >>> 24) > 60) {
                                                i36++;
                                                int i41 = i36 * 7;
                                                if (m89.c(i41 + 3) <= (m89Var2.e(i38) ? f7 : min)) {
                                                    float f9 = m89Var2.Y0 ? i37 / f6 : 1.0f - (i37 / f6);
                                                    float c2 = (((m89.c(i41 + 13) * 0.04f) + (0.42f * f9)) * 760.0f) / 1000.0f;
                                                    float c3 = m89.c(i41 + 11);
                                                    float c4 = m89.c(i41 + 12);
                                                    float f10 = c3 - 0.5f;
                                                    f2 = f7;
                                                    float f11 = max;
                                                    float f12 = (f10 * f11) + i37;
                                                    i4 = max;
                                                    float f13 = i34;
                                                    i3 = i34;
                                                    float f14 = c4 - 0.5f;
                                                    float f15 = (f14 * f11) + f13;
                                                    f3 = min;
                                                    f4 = f6;
                                                    float g = bq1.g(c3, 0.25f, 0.25f, width - f12, f12);
                                                    f = height;
                                                    m89Var2.I0.j(f12, f15, g, Math.min(f15, f) - (((m89.c(i41 + 14) * 9.0f) + 3.0f) * f8), b10.x(f14, 4.0f, f8, width), b10.x(f10, 4.0f, f8, f), yqb.z(f9, 0.3f, 0.8f, (m89.c(i41 + 15) * 0.2f) + 0.45f), c2);
                                                    i35++;
                                                    i37 += i4;
                                                    height = f;
                                                    min = f3;
                                                    i28 = i39;
                                                    i29 = i40;
                                                    f7 = f2;
                                                    max = i4;
                                                    i34 = i3;
                                                    f6 = f4;
                                                }
                                            }
                                            f = height;
                                            i3 = i34;
                                            f2 = f7;
                                            i4 = max;
                                            f3 = min;
                                            f4 = f6;
                                            i37 += i4;
                                            height = f;
                                            min = f3;
                                            i28 = i39;
                                            i29 = i40;
                                            f7 = f2;
                                            max = i4;
                                            i34 = i3;
                                            f6 = f4;
                                        }
                                        i34 += max;
                                        i29 = i29;
                                    }
                                    m89Var2.S0 = createBitmap;
                                    m89Var2.T0 = i35;
                                    m89Var2.V0 = iy1Var;
                                    m89Var2.U0 = SystemClock.uptimeMillis();
                                    m89Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    iy1Var.a();
                                    return;
                                }
                            }
                        }
                    }
                }
                break;
            case 18:
                int i42 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.b2(0, false);
                    chatActivityEnterView.V0.r(false);
                    ty1 ty1Var7 = chatActivityEnterView.F0;
                    if (ty1Var7 != null) {
                        ty1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.c3 != null) {
                    if (!chatActivityEnterView.V0() || chatActivityEnterView.U2 != 1) {
                        chatActivityEnterView.k2(1, 1, true, true);
                    } else if (chatActivityEnterView.V0() && chatActivityEnterView.U2 == 1) {
                        chatActivityEnterView.k2(0, 1, true, false);
                    }
                } else if (chatActivityEnterView.e3) {
                    chatActivityEnterView.setFieldText("/");
                    ty1 ty1Var8 = chatActivityEnterView.F0;
                    if (ty1Var8 != null) {
                        ty1Var8.requestFocus();
                    }
                    chatActivityEnterView.q1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.c2(false, false, false, true);
                    break;
                }
                break;
            case 19:
                int i43 = ChatActivityEnterView.f8;
                if (chatActivityEnterView.d8 == 3 && (xz1Var = chatActivityEnterView.O3) != null) {
                    xz1Var.e1();
                    break;
                }
                break;
            case 20:
                a(view);
                break;
            case 21:
                int i44 = ChatActivityEnterView.f8;
                chatActivityEnterView.w0();
                break;
            default:
                int i45 = ChatActivityEnterView.f8;
                xz1 xz1Var3 = chatActivityEnterView.O3;
                if (xz1Var3 != null && !xz1Var3.g()) {
                    ?? r02 = chatActivityEnterView.O3;
                    b02 b02Var = chatActivityEnterView.G0;
                    r02.a1(b02Var, ((yoa) b02Var.c).getText(), true);
                    break;
                }
                break;
        }
    }
}
