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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        int i = ChatActivityEnterView.Y7;
        SharedPreferences.Editor edit = ah7.s1(chatActivityEnterView.R).a4.edit();
        if (ok0.d(chatActivityEnterView.E3.t8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.E3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        if (ah7.s1(chatActivityEnterView.R).n4.M0.f && ah7.s1(chatActivityEnterView.R).n4.L0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.E3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = ah7.s1(chatActivityEnterView.R).Y1(ygc.h(chatActivityEnterView.R).e());
        if ((chatActivityEnterView.getParentFragment().t8 == null || !chatActivityEnterView.getParentFragment().t8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            pl.T3(chatActivityEnterView.z2, false);
        }
        TLRPC.User i2 = chatActivityEnterView.getParentFragment().i();
        if (i2 == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().t8 != null && ok0.e(chatActivityEnterView.getParentFragment().t8.birthday);
        qd qdVar = new qd(3, null, chatActivityEnterView.getContext());
        qdVar.q(200L);
        qdVar.setOnCancelListener(new fu0(chatActivityEnterView, mo0.l(chatActivityEnterView.R, null, new zw1(chatActivityEnterView, qdVar, i2, z)), (byte) 3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v110, types: [mc9, su] */
    /* JADX WARN: Type inference failed for: r0v187, types: [a02] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r2v28, types: [psa] */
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
        pz1 pz1Var;
        wy1 wy1Var;
        a02 a02Var;
        gb9 gb9Var;
        o79 o79Var;
        float f;
        int i3;
        int i4;
        float f2;
        float f3;
        otc otcVar;
        byte b2 = this.a;
        byte b3 = 19;
        int i5 = 0;
        ?? r3 = 0;
        byte b4 = 1;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                int i6 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.k0() && chatActivityEnterView.u3 && (recordCircle = chatActivityEnterView.C2) != null && ChatActivityEnterView.this.j5) {
                    chatActivityEnterView.j0();
                    dp3 dp3Var = chatActivityEnterView.j1;
                    if (dp3Var == null || !dp3Var.s()) {
                        dp3 dp3Var2 = chatActivityEnterView.j1;
                        if (dp3Var2 != null && dp3Var2.r()) {
                            wy1 wy1Var2 = chatActivityEnterView.F0;
                            if (wy1Var2 != null) {
                                wy1Var2.setText("");
                            }
                            chatActivityEnterView.j1.o();
                        }
                    } else {
                        dp3 dp3Var3 = chatActivityEnterView.j1;
                        if (dp3Var3.p0 && dp3Var3.s()) {
                            dp3Var3.v();
                        }
                    }
                    if (chatActivityEnterView.u3) {
                        chatActivityEnterView.u3 = false;
                        chatActivityEnterView.X1 = 0L;
                        chatActivityEnterView.C2(2, true);
                        break;
                    }
                }
                break;
            case 1:
                int i7 = ChatActivityEnterView.Y7;
                hb hbVar = chatActivityEnterView.V;
                if ((hbVar == null || !hbVar.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.V0();
                    break;
                }
                break;
            case 2:
                int i8 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                cw1 cw1Var = chatActivityEnterView2.E3;
                if (!chatActivityEnterView2.U7 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.T0()) {
                    if (chatActivityEnterView2.O3.j() > pl.M(20.0f)) {
                        int D0 = chatActivityEnterView2.O3.D0();
                        int j = chatActivityEnterView2.O3.j();
                        if (j <= pl.M(20.0f)) {
                            D0 += j;
                        }
                        if (chatActivityEnterView2.X0) {
                            D0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (D0 < pl.M(200.0f)) {
                            chatActivityEnterView2.v0 = new pw1(chatActivityEnterView2, (byte) 17);
                            chatActivityEnterView2.V();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.O3.x() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        ly1 ly1Var = chatActivityEnterView2.r0;
                        if (ly1Var != null) {
                            ly1Var.e = false;
                            ly1Var.l(new nva[0]);
                            break;
                        } else {
                            ah7 s1 = ah7.s1(chatActivityEnterView2.R);
                            if (chatActivityEnterView2.U7) {
                                peer = chatActivityEnterView2.O3.k();
                            } else {
                                ah7.s1(chatActivityEnterView2.R).M0(Long.valueOf(-chatActivityEnterView2.F3));
                                ?? N0 = ah7.s1(chatActivityEnterView2.R).N0(-chatActivityEnterView2.F3);
                                r14 = N0;
                                peer = N0 != 0 ? N0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.O3.x() != null && !chatActivityEnterView2.O3.x().peers.isEmpty()) {
                                peer = chatActivityEnterView2.O3.x().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = oe2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.F3)));
                            if (chatActivityEnterView2.U7) {
                            } else {
                                cw1Var.getParentLayout().getOverlayContainerView();
                            }
                            ly1 ly1Var2 = new ly1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.E3, s1, V, peer2, chatActivityEnterView2.O3.x(), new qe(chatActivityEnterView2, r14, s1, b3), chatActivityEnterView2.K4);
                            chatActivityEnterView2.r0 = ly1Var2;
                            ly1Var2.e = true;
                            ly1Var2.c = (short) 220;
                            ly1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.r0.setClippingEnabled(true);
                            chatActivityEnterView2.r0.setFocusable(true);
                            chatActivityEnterView2.r0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.r0.setInputMethodMode(2);
                            chatActivityEnterView2.r0.setSoftInputMode(0);
                            chatActivityEnterView2.r0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.r0.b = false;
                            int i9 = -pl.M(4.0f);
                            int[] iArr = new int[2];
                            if (!pl.Q1() || cw1Var == null) {
                                i = i9;
                            } else {
                                cw1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i9;
                            }
                            int D02 = chatActivityEnterView2.O3.D0();
                            int measuredHeight = chatActivityEnterView2.r0.getContentView().getMeasuredHeight();
                            int j2 = chatActivityEnterView2.O3.j();
                            if (j2 <= pl.M(20.0f)) {
                                D02 += j2;
                            }
                            if (chatActivityEnterView2.X0) {
                                D02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i9 << 1) + D02) - ((cw1Var == null || !cw1Var.isInBubbleMode()) ? pl.m : 0)) - chatActivityEnterView2.r0.p.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i9) - pl.M(2.0f);
                            } else {
                                int i10 = (cw1Var == null || !cw1Var.isInBubbleMode()) ? pl.m : 0;
                                chatActivityEnterView2.r0.o.getLayoutParams().height = ((D02 - i10) - pl.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i10;
                            }
                            final ly1 ly1Var3 = chatActivityEnterView2.r0;
                            View view2 = ly1Var3.u;
                            mc9 mc9Var = ly1Var3.v;
                            TLRPC.Peer peer3 = ly1Var3.r;
                            hda hdaVar = ly1Var3.o;
                            b66 b66Var = ly1Var3.t;
                            ArrayList arrayList = ly1Var3.z;
                            int size = arrayList.size();
                            int i11 = 0;
                            while (i11 < size) {
                                Object obj = arrayList.get(i11);
                                i11++;
                                ((nva) obj).d();
                            }
                            arrayList.clear();
                            b66Var.setPivotX(pl.M(8.0f));
                            b66Var.setPivotY(b66Var.getMeasuredHeight() - pl.M(8.0f));
                            hdaVar.setPivotX(0.0f);
                            hdaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = ly1Var3.s.peers;
                            if (peer3 != null) {
                                int M = pl.M(54.0f);
                                r17 = 3;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                r16 = 2;
                                int i12 = 0;
                                while (i12 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i12).peer;
                                    View view3 = view2;
                                    mc9 mc9Var2 = mc9Var;
                                    long j3 = peer4.channel_id;
                                    if (j3 == 0 || j3 != peer3.channel_id) {
                                        long j4 = peer4.user_id;
                                        if (j4 == 0 || j4 != peer3.user_id) {
                                            long j5 = peer4.chat_id;
                                            if (j5 == 0 || j5 != peer3.chat_id) {
                                                i12++;
                                                view2 = view3;
                                                mc9Var = mc9Var2;
                                            }
                                        }
                                    }
                                    ly1Var3.w.g1(i12, (size2 - ((arrayList2.size() - 2) * M)) + pl.M(7.0f) + ((i12 == arrayList2.size() + (-1) || mc9Var2.getMeasuredHeight() >= size2) ? 0 : mc9Var2.getMeasuredHeight() % M));
                                    if (mc9Var2.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                r17 = 3;
                                r16 = 2;
                            }
                            b66Var.setScaleX(0.25f);
                            b66Var.setScaleY(0.25f);
                            hdaVar.setAlpha(0.25f);
                            nva nvaVar = new nva(b66Var, nva.q);
                            nvaVar.m = dq1.k(1.0f, 750.0f, 1.0f);
                            final byte b5 = 0;
                            nvaVar.b(new tu3() { // from class: fda
                                @Override // tu3
                                public final void a(nva nvaVar2, float f4, float f5) {
                                    byte b6 = b5;
                                    ly1 ly1Var4 = ly1Var3;
                                    switch (b6) {
                                        case 0:
                                            ly1Var4.o.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            ly1Var4.o.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            nva nvaVar2 = new nva(b66Var, nva.r);
                            nvaVar2.m = dq1.k(1.0f, 750.0f, 1.0f);
                            final byte b6 = b;
                            nvaVar2.b(new tu3() { // from class: fda
                                @Override // tu3
                                public final void a(nva nvaVar22, float f4, float f5) {
                                    byte b62 = b6;
                                    ly1 ly1Var4 = ly1Var3;
                                    switch (b62) {
                                        case 0:
                                            ly1Var4.o.setScaleX(1.0f / f4);
                                            break;
                                        default:
                                            ly1Var4.o.setScaleY(1.0f / f4);
                                            break;
                                    }
                                }
                            });
                            ru3 ru3Var = nva.v;
                            nva nvaVar3 = new nva(b66Var, ru3Var);
                            nvaVar3.m = dq1.k(1.0f, 750.0f, 1.0f);
                            nva nvaVar4 = new nva(hdaVar, ru3Var);
                            nvaVar4.m = dq1.k(1.0f, 750.0f, 1.0f);
                            nva[] nvaVarArr = new nva[4];
                            nvaVarArr[0] = nvaVar;
                            nvaVarArr[1] = nvaVar2;
                            nvaVarArr[r16] = nvaVar3;
                            nvaVarArr[r17] = nvaVar4;
                            for (nva nvaVar5 : Arrays.asList(nvaVarArr)) {
                                arrayList.add(nvaVar5);
                                nvaVar5.a(new w21(ly1Var3, nvaVar5, (byte) 6));
                                nvaVar5.h();
                            }
                            ly1 ly1Var4 = chatActivityEnterView2.r0;
                            chatActivityEnterView2.t0 = i;
                            chatActivityEnterView2.u0 = i2;
                            ly1Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.q0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.s0 = new pw1(chatActivityEnterView2, (byte) 16);
                    if (chatActivityEnterView2.U7) {
                        chatActivityEnterView2.N0(true, false, true);
                        break;
                    } else {
                        chatActivityEnterView2.N0(true, true, true);
                        break;
                    }
                }
                break;
            case 3:
                int i13 = ChatActivityEnterView.Y7;
                cw1 cw1Var2 = chatActivityEnterView.E3;
                wx1 wx1Var = chatActivityEnterView.R0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.c7 == null) {
                        chatActivityEnterView.d7 = true;
                        float f4 = chatActivityEnterView.B0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.c7 = ofFloat;
                        ofFloat.addUpdateListener(new sn1(chatActivityEnterView, f4, b4));
                        chatActivityEnterView.c7.addListener(new t7(chatActivityEnterView, f4, (byte) 3));
                        chatActivityEnterView.c7.setDuration(180L);
                        chatActivityEnterView.c7.setInterpolator(k63.i);
                        chatActivityEnterView.c7.start();
                        break;
                    }
                } else {
                    hb hbVar2 = chatActivityEnterView.V;
                    if (hbVar2 == null || !hbVar2.f) {
                        if (wx1Var.x) {
                            dy5 dy5Var = chatActivityEnterView.y7;
                            if (dy5Var != null) {
                                dy5Var.v();
                                chatActivityEnterView.y7 = null;
                                break;
                            } else {
                                wy1 wy1Var3 = chatActivityEnterView.F0;
                                if (wy1Var3 != null && cw1Var2 != null) {
                                    wy1Var3.m();
                                    ?? r2 = chatActivityEnterView.b2;
                                    dy5 dy5Var2 = new dy5(r2 != null ? r2 : chatActivityEnterView, chatActivityEnterView.K4, wx1Var, false, false, true);
                                    dy5Var2.i0 = pl.M(280.0f);
                                    cw1.E6(new z67(dy5Var2, chatActivityEnterView.F0), cw1Var2.h, true, true, true, true);
                                    dy5Var2.f0 = true;
                                    dy5Var2.p = new lk1(chatActivityEnterView, dy5Var2, (byte) 27);
                                    chatActivityEnterView.y7 = dy5Var2;
                                    dy5Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.B0) {
                            chatActivityEnterView.i2();
                            break;
                        } else if (chatActivityEnterView.T0() && chatActivityEnterView.U2 == 0) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Y1(0, true);
                                pz1 pz1Var2 = chatActivityEnterView.V0;
                                if (pz1Var2 != null) {
                                    pz1Var2.r(false);
                                }
                                wy1 wy1Var4 = chatActivityEnterView.F0;
                                if (wy1Var4 != null) {
                                    wy1Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.o4) {
                                chatActivityEnterView.Z1(false, true, false, true);
                                chatActivityEnterView.a4 = true;
                                pl.f3(new ix1(chatActivityEnterView, (byte) 4), 200L);
                                break;
                            } else {
                                chatActivityEnterView.o1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.h2(1, 0, true, true);
                            pz1 pz1Var3 = chatActivityEnterView.V0;
                            wy1 wy1Var5 = chatActivityEnterView.F0;
                            boolean z3 = wy1Var5 != null && wy1Var5.length() > 0;
                            if (cw1Var2 != null) {
                                gk5 gk5Var = cw1Var2.N1;
                                if (gk5Var != null) {
                                    if (gk5Var.W) {
                                        gk5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cw1Var2.N1 = null;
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
                int i14 = ChatActivityEnterView.Y7;
                hb hbVar3 = chatActivityEnterView.V;
                if ((hbVar3 == null || !hbVar3.f) && chatActivityEnterView.G != 0.0f) {
                    chatActivityEnterView.O3.S1();
                    break;
                }
                break;
            case 5:
                int i15 = ChatActivityEnterView.Y7;
                chatActivityEnterView.l1();
                break;
            case 6:
                int i16 = ChatActivityEnterView.Y7;
                chatActivityEnterView.p1();
                break;
            case 7:
                int i17 = ChatActivityEnterView.Y7;
                a02 a02Var2 = chatActivityEnterView.O3;
                if (a02Var2 != null) {
                    a02Var2.f0();
                    break;
                }
                break;
            case 8:
                int i18 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.Q2 != null) {
                    if (chatActivityEnterView.d0 - chatActivityEnterView.e0 >= 0) {
                        vz1 B = chatActivityEnterView.B();
                        chatActivityEnterView.R2 = B;
                        q51 d = q51.d(chatActivityEnterView.R);
                        String str = chatActivityEnterView.Q2.link;
                        String str2 = B.a;
                        ArrayList<TLRPC.MessageEntity> arrayList3 = B.b;
                        ix1 ix1Var = new ix1(chatActivityEnterView, (byte) 5);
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
                            pl.C3(3.5f, numberTextView, null);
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
                int i19 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.T0.getVisibility() == 0 && chatActivityEnterView.T0.getAlpha() == 1.0f && !chatActivityEnterView.Z3) {
                    if (!chatActivityEnterView.o3 || (wy1Var = chatActivityEnterView.F0) == null || !wy1Var.isFocused()) {
                        if (chatActivityEnterView.o4) {
                            if (chatActivityEnterView.G2 != 0) {
                                chatActivityEnterView.Y1(0, true);
                                chatActivityEnterView.V0.r(true);
                                chatActivityEnterView.V0.y();
                                if (chatActivityEnterView.n4) {
                                    chatActivityEnterView.Q(true);
                                }
                            } else if (!chatActivityEnterView.t4 && (pz1Var = chatActivityEnterView.V0) != null) {
                                pz1Var.O(false);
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
                int i20 = ChatActivityEnterView.Y7;
                cq0 cq0Var = chatActivityEnterView.m0;
                boolean z4 = cq0Var.w;
                cq0Var.setOpened(!z4);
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
                            pl.f3(new ix1(chatActivityEnterView, (byte) 19), 275L);
                            chatActivityEnterView.M0(false);
                            break;
                        }
                    }
                } else {
                    ty1 ty1Var = chatActivityEnterView.n0;
                    if (z4) {
                        if (ty1Var != null) {
                            ty1Var.c();
                            break;
                        }
                    } else {
                        if (ty1Var == null) {
                            ty1 ty1Var2 = new ty1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.n0 = ty1Var2;
                            su suVar = ty1Var2.c;
                            chatActivityEnterView.getContext();
                            suVar.setLayoutManager(new w86());
                            ?? r0 = chatActivityEnterView.n0.c;
                            bq0 bq0Var = new bq0();
                            bq0Var.c = new ArrayList();
                            bq0Var.d = new ArrayList();
                            bq0Var.e = new ArrayList();
                            chatActivityEnterView.o0 = bq0Var;
                            r0.setAdapter(bq0Var);
                            chatActivityEnterView.n0.c.setOnItemClickListener(new vy1(chatActivityEnterView));
                            chatActivityEnterView.n0.c.setOnItemLongClickListener(new jy1(chatActivityEnterView));
                            chatActivityEnterView.n0.setClipToPadding(false);
                            chatActivityEnterView.b2.addView(chatActivityEnterView.n0, sye.e(-1, -1, 80));
                            chatActivityEnterView.n0.setVisibility(8);
                            bm6 bm6Var = chatActivityEnterView.B7;
                            if (bm6Var != null) {
                                chatActivityEnterView.o0.E(bm6Var);
                            }
                            chatActivityEnterView.t2();
                        }
                        ty1 ty1Var3 = chatActivityEnterView.n0;
                        if (ty1Var3.getVisibility() != 0) {
                            ty1Var3.setVisibility(0);
                            ty1Var3.c.z0(0);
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
            case 11:
                int i21 = ChatActivityEnterView.Y7;
                wy1 wy1Var6 = chatActivityEnterView.F0;
                String obj2 = wy1Var6 != null ? wy1Var6.getText().toString() : "";
                int indexOf = obj2.indexOf(32);
                if (indexOf != -1 && indexOf != obj2.length() - 1) {
                    chatActivityEnterView.setFieldText(obj2.substring(0, indexOf + 1));
                    break;
                } else {
                    chatActivityEnterView.setFieldText("");
                    break;
                }
            case 12:
                int i22 = ChatActivityEnterView.Y7;
                ua7 ua7Var = chatActivityEnterView.M0;
                if (ua7Var == null || ua7Var.u0) {
                    AnimatorSet animatorSet = chatActivityEnterView.i3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.g0 == null) {
                        chatActivityEnterView.D1();
                        break;
                    }
                }
                break;
            case 13:
                int i23 = ChatActivityEnterView.Y7;
                chatActivityEnterView.p1();
                break;
            case 14:
                int i24 = ChatActivityEnterView.Y7;
                qy1 qy1Var = chatActivityEnterView.O0;
                if (qy1Var != null && qy1Var.isShowing()) {
                    chatActivityEnterView.O0.dismiss();
                }
                rj.I(chatActivityEnterView.D3, chatActivityEnterView.E3.a(), new hy1(chatActivityEnterView, (byte) 1), chatActivityEnterView.K4);
                break;
            case 15:
                int i25 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                qy1 qy1Var2 = chatActivityEnterView3.O0;
                if (qy1Var2 != null && qy1Var2.isShowing()) {
                    chatActivityEnterView3.O0.dismiss();
                }
                chatActivityEnterView3.E1(true, 2147483646, 0, 0L, true);
                break;
            case 16:
                int i26 = ChatActivityEnterView.Y7;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                qy1 qy1Var3 = chatActivityEnterView4.O0;
                if (qy1Var3 != null && qy1Var3.isShowing()) {
                    chatActivityEnterView4.O0.dismiss();
                }
                chatActivityEnterView4.E1(false, 0, 0, 0L, true);
                break;
            case 17:
                int i27 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.W7 == 3 && (a02Var = chatActivityEnterView.O3) != null) {
                    a02Var.e1();
                    break;
                }
                break;
            case 18:
                int i28 = ChatActivityEnterView.Y7;
                AnimatorSet animatorSet2 = chatActivityEnterView.i3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.R1;
                    int[] iArr3 = chatActivityEnterView.Q1;
                    if (!chatActivityEnterView.J1 || chatActivityEnterView.T1 || (gb9Var = chatActivityEnterView.i1) == null || chatActivityEnterView.Q3 == null || gb9Var.getVisibility() != 0 || chatActivityEnterView.i1.getWidth() <= 0 || (o79Var = chatActivityEnterView.h1) == null) {
                        chatActivityEnterView.A1();
                        break;
                    } else if (chatActivityEnterView.i1.S0 == null) {
                        o79Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.i1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.h1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.Q3;
                        chatActivityEnterView.A5 = null;
                        float height = ((chatActivityEnterView.h1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - pl.M(3.0f);
                        chatActivityEnterView.C7 = SystemClock.uptimeMillis() + 380;
                        yx1 yx1Var = chatActivityEnterView.g2;
                        if (yx1Var != null) {
                            yx1Var.invalidate();
                        }
                        pl.f3(new lk1(chatActivityEnterView, tL_document, (byte) 25), 100L);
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
                        chatActivityEnterView.F5.setInterpolator(k63.g);
                        chatActivityEnterView.F5.addUpdateListener(new tw1(chatActivityEnterView, r3 == true ? 1 : 0));
                        chatActivityEnterView.F5.start();
                        wtc wtcVar = chatActivityEnterView.r1;
                        if (wtcVar != null && (otcVar = wtcVar.L) != null && otcVar.R) {
                            otcVar.R = false;
                            otcVar.f0 = -1;
                            otcVar.invalidate();
                        }
                        gb9 gb9Var2 = chatActivityEnterView.i1;
                        ky1 ky1Var = new ky1(chatActivityEnterView);
                        RectF rectF = gb9Var2.f0;
                        f1b f1bVar = gb9Var2.I0;
                        if (gb9Var2.S0 == null && !gb9Var2.W0) {
                            int width2 = gb9Var2.getWidth();
                            int height2 = gb9Var2.getHeight();
                            if (!gb9Var2.d0 || width2 <= 0 || height2 <= 0) {
                                ky1Var.a();
                                break;
                            } else {
                                gb9Var2.setPlaying(false);
                                gb9Var2.p0 = false;
                                gb9Var2.W = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f5 = width2;
                                    rectF.set(0.0f, 0.0f, f5, height2);
                                    gb9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i29 = width2;
                                    int i30 = height2;
                                    gb9Var2.Z0 = gb9Var2.f();
                                    gb9Var2.Y0 = width < f5 / 2.0f;
                                    int max = Math.max(1, Math.round(pl.p * 0.75f));
                                    int i31 = 0;
                                    for (int i32 = 0; i32 < i30; i32 += max) {
                                        for (int i33 = 0; i33 < i29; i33 += max) {
                                            int i34 = iArr4[(i32 * i29) + i33];
                                            if ((i34 >>> 24) > 60) {
                                                if (gb9Var2.e(i34)) {
                                                    i31++;
                                                } else {
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                    float f6 = i31 > 1100 ? 1100.0f / i31 : 1.0f;
                                    float min = i5 > 0 ? Math.min(1.0f, 360.0f / i5) : 0.0f;
                                    f1bVar.a();
                                    f1bVar.T = 0.0f;
                                    f1bVar.S = 0.0f;
                                    f1bVar.e(gb9Var2.Z0);
                                    f1bVar.b = f1b.l(wtb.v0(wtb.Pe, gb9Var2.a), gb9Var2.Z0);
                                    float f7 = pl.p;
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
                                                if (gb9.c(i42 + 3) <= (gb9Var2.e(i39) ? f6 : min)) {
                                                    float f8 = gb9Var2.Y0 ? i38 / f5 : 1.0f - (i38 / f5);
                                                    float c2 = (((gb9.c(i42 + 13) * 0.04f) + (0.42f * f8)) * 760.0f) / 1000.0f;
                                                    float c3 = gb9.c(i42 + 11);
                                                    float c4 = gb9.c(i42 + 12);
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
                                                    float h = dq1.h(c3, 0.25f, 0.25f, width - f11, f11);
                                                    f = height;
                                                    gb9Var2.I0.j(f11, f14, h, Math.min(f14, f) - (((gb9.c(i42 + 14) * 9.0f) + 3.0f) * f7), a10.x(f13, 4.0f, f7, width), a10.x(f9, 4.0f, f7, f), zzb.f(f8, 0.3f, 0.8f, (gb9.c(i42 + 15) * 0.2f) + 0.45f), c2);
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
                                    gb9Var2.S0 = createBitmap;
                                    gb9Var2.T0 = i36;
                                    gb9Var2.V0 = ky1Var;
                                    gb9Var2.U0 = SystemClock.uptimeMillis();
                                    gb9Var2.invalidate();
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
            case 19:
                int i43 = ChatActivityEnterView.Y7;
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.r(false);
                    wy1 wy1Var7 = chatActivityEnterView.F0;
                    if (wy1Var7 != null) {
                        wy1Var7.requestFocus();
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
                    wy1 wy1Var8 = chatActivityEnterView.F0;
                    if (wy1Var8 != null) {
                        wy1Var8.requestFocus();
                    }
                    chatActivityEnterView.n1();
                }
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.Z1(false, false, false, true);
                    break;
                }
                break;
            case 20:
                int i44 = ChatActivityEnterView.Y7;
                a02 a02Var3 = chatActivityEnterView.O3;
                if (a02Var3 != null && !a02Var3.f()) {
                    ?? r02 = chatActivityEnterView.O3;
                    e02 e02Var = chatActivityEnterView.G0;
                    r02.a1(e02Var, ((ura) e02Var.c).getText(), true);
                    break;
                }
                break;
            case 21:
                a(view);
                break;
            default:
                int i45 = ChatActivityEnterView.Y7;
                chatActivityEnterView.v0();
                break;
        }
    }
}
