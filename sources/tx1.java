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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tx1 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ tx1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    private final void a(View view) {
        ChatActivityEnterView chatActivityEnterView = this.b;
        float f = ChatActivityEnterView.j9;
        SharedPreferences.Editor edit = ep7.s1(chatActivityEnterView.U).d4.edit();
        if (kl0.d(chatActivityEnterView.H3.w8)) {
            edit.putBoolean(Calendar.getInstance().get(1) + "show_gift_for_" + chatActivityEnterView.H3.a(), false);
        } else {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        if (ep7.s1(chatActivityEnterView.U).q4.M0.f && ep7.s1(chatActivityEnterView.U).q4.L0.f) {
            edit.putBoolean("show_gift_for_" + chatActivityEnterView.H3.a(), false);
        }
        edit.apply();
        TLRPC.UserFull Y1 = ep7.s1(chatActivityEnterView.U).Y1(ztc.h(chatActivityEnterView.U).e());
        if ((chatActivityEnterView.getParentFragment().w8 == null || !chatActivityEnterView.getParentFragment().w8.display_gifts_button) && (Y1 == null || !Y1.display_gifts_button)) {
            cm.U3(chatActivityEnterView.C2, false);
        }
        TLRPC.User j = chatActivityEnterView.getParentFragment().j();
        if (j == null) {
            return;
        }
        boolean z = chatActivityEnterView.getParentFragment().w8 != null && kl0.e(chatActivityEnterView.getParentFragment().w8.birthday);
        ee eeVar = new ee(3, null, chatActivityEnterView.getContext());
        eeVar.r(200L);
        eeVar.setOnCancelListener(new dv0(chatActivityEnterView, np0.l(chatActivityEnterView.U, null, new ay1(chatActivityEnterView, eeVar, j, z, (byte) 0)), (byte) 3));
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
        s02 s02Var;
        yz1 yz1Var;
        c12 c12Var;
        vl9 vl9Var;
        ei9 ei9Var;
        float f;
        int i3;
        float f2;
        int i4;
        float f3;
        float f4;
        j8d j8dVar;
        byte b2 = this.a;
        byte b3 = 6;
        int i5 = 0;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b2) {
            case 0:
                float f5 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.k0() && chatActivityEnterView.x3 && (recordCircle = chatActivityEnterView.F2) != null && ChatActivityEnterView.this.m5) {
                    chatActivityEnterView.j0();
                    ns3 ns3Var = chatActivityEnterView.m1;
                    if (ns3Var == null || !ns3Var.s()) {
                        ns3 ns3Var2 = chatActivityEnterView.m1;
                        if (ns3Var2 != null && ns3Var2.r()) {
                            yz1 yz1Var2 = chatActivityEnterView.I0;
                            if (yz1Var2 != null) {
                                yz1Var2.setText("");
                            }
                            chatActivityEnterView.m1.o();
                        }
                    } else {
                        ns3 ns3Var3 = chatActivityEnterView.m1;
                        if (ns3Var3.s0 && ns3Var3.s()) {
                            ns3Var3.v();
                        }
                    }
                    if (chatActivityEnterView.x3) {
                        chatActivityEnterView.x3 = false;
                        chatActivityEnterView.a2 = 0L;
                        chatActivityEnterView.E2(2, true);
                        break;
                    }
                }
                break;
            case 1:
                float f6 = ChatActivityEnterView.j9;
                kb kbVar = chatActivityEnterView.b0;
                if ((kbVar == null || !kbVar.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.G0();
                    break;
                }
                break;
            case 2:
                float f7 = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                zw1 zw1Var = chatActivityEnterView2.H3;
                if (!chatActivityEnterView2.f9 ? chatActivityEnterView2.getTranslationY() == 0.0f : !chatActivityEnterView2.W0()) {
                    if (chatActivityEnterView2.R3.e() > cm.M(20.0f)) {
                        int w0 = chatActivityEnterView2.R3.w0();
                        int e = chatActivityEnterView2.R3.e();
                        if (e <= cm.M(20.0f)) {
                            w0 += e;
                        }
                        if (chatActivityEnterView2.a1) {
                            w0 -= chatActivityEnterView2.getEmojiPadding();
                        }
                        if (w0 < cm.M(200.0f)) {
                            chatActivityEnterView2.y0 = new ox1(chatActivityEnterView2, (byte) 18);
                            chatActivityEnterView2.V();
                            break;
                        }
                    }
                    if (chatActivityEnterView2.R3.q() != null) {
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused) {
                        }
                        oz1 oz1Var = chatActivityEnterView2.u0;
                        if (oz1Var != null) {
                            oz1Var.e = false;
                            oz1Var.l(new j7b[0]);
                            break;
                        } else {
                            ep7 s1 = ep7.s1(chatActivityEnterView2.U);
                            if (chatActivityEnterView2.f9) {
                                peer = chatActivityEnterView2.R3.f();
                            } else {
                                ep7.s1(chatActivityEnterView2.U).M0(Long.valueOf(-chatActivityEnterView2.I3));
                                TLRPC.ChatFull N0 = ep7.s1(chatActivityEnterView2.U).N0(-chatActivityEnterView2.I3);
                                r13 = N0;
                                peer = N0 != 0 ? N0.default_send_as : null;
                            }
                            if (peer == null && chatActivityEnterView2.R3.q() != null && !chatActivityEnterView2.R3.q().peers.isEmpty()) {
                                peer = chatActivityEnterView2.R3.q().peers.get(0).peer;
                            }
                            TLRPC.Peer peer2 = peer;
                            boolean V = dg2.V(s1.M0(Long.valueOf(-chatActivityEnterView2.I3)));
                            if (chatActivityEnterView2.f9) {
                            } else {
                                zw1Var.getParentLayout().getOverlayContainerView();
                            }
                            oz1 oz1Var2 = new oz1(chatActivityEnterView2, chatActivityEnterView2.getContext(), chatActivityEnterView2.H3, s1, V, peer2, chatActivityEnterView2.R3.q(), new df((Object) chatActivityEnterView2, (Object) r13, (Object) s1, (byte) 19), chatActivityEnterView2.N4);
                            chatActivityEnterView2.u0 = oz1Var2;
                            oz1Var2.e = true;
                            oz1Var2.c = (short) 220;
                            oz1Var2.setOutsideTouchable(true);
                            chatActivityEnterView2.u0.setClippingEnabled(true);
                            chatActivityEnterView2.u0.setFocusable(true);
                            chatActivityEnterView2.u0.getContentView().measure(View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(cm.M(1000.0f), TLObject.FLAG_31));
                            chatActivityEnterView2.u0.setInputMethodMode(2);
                            chatActivityEnterView2.u0.setSoftInputMode(0);
                            chatActivityEnterView2.u0.getContentView().setFocusableInTouchMode(true);
                            chatActivityEnterView2.u0.b = false;
                            int i6 = -cm.M(4.0f);
                            int[] iArr = new int[2];
                            if (!cm.R1() || zw1Var == null) {
                                i = i6;
                            } else {
                                zw1Var.getFragmentView().getLocationInWindow(iArr);
                                i = iArr[0] + i6;
                            }
                            int w02 = chatActivityEnterView2.R3.w0();
                            int measuredHeight = chatActivityEnterView2.u0.getContentView().getMeasuredHeight();
                            int e2 = chatActivityEnterView2.R3.e();
                            if (e2 <= cm.M(20.0f)) {
                                w02 += e2;
                            }
                            if (chatActivityEnterView2.a1) {
                                w02 -= chatActivityEnterView2.getEmojiPadding();
                            }
                            if (measuredHeight < (((i6 << 1) + w02) - ((zw1Var == null || !zw1Var.isInBubbleMode()) ? cm.m : 0)) - chatActivityEnterView2.u0.q.getMeasuredHeight()) {
                                chatActivityEnterView2.getLocationInWindow(iArr);
                                i2 = ((iArr[1] - measuredHeight) - i6) - cm.M(2.0f);
                            } else {
                                int i7 = (zw1Var == null || !zw1Var.isInBubbleMode()) ? cm.m : 0;
                                chatActivityEnterView2.u0.p.getLayoutParams().height = ((w02 - i7) - cm.M(14.0f)) - chatActivityEnterView2.getHeightWithTopView();
                                i2 = i7;
                            }
                            final oz1 oz1Var3 = chatActivityEnterView2.u0;
                            View view2 = oz1Var3.v;
                            bn9 bn9Var = oz1Var3.w;
                            TLRPC.Peer peer3 = oz1Var3.s;
                            roa roaVar = oz1Var3.p;
                            la6 la6Var = oz1Var3.u;
                            ArrayList arrayList = oz1Var3.A;
                            int size = arrayList.size();
                            int i8 = 0;
                            while (i8 < size) {
                                Object obj = arrayList.get(i8);
                                i8++;
                                ((j7b) obj).d();
                            }
                            arrayList.clear();
                            la6Var.setPivotX(cm.M(8.0f));
                            la6Var.setPivotY(la6Var.getMeasuredHeight() - cm.M(8.0f));
                            roaVar.setPivotX(0.0f);
                            roaVar.setPivotY(0.0f);
                            ArrayList<TLRPC.TL_sendAsPeer> arrayList2 = oz1Var3.t.peers;
                            if (peer3 != null) {
                                int M = cm.M(54.0f);
                                c = 2;
                                int size2 = arrayList2.size() * M;
                                b = 1;
                                int i9 = 0;
                                while (i9 < arrayList2.size()) {
                                    TLRPC.Peer peer4 = arrayList2.get(i9).peer;
                                    View view3 = view2;
                                    ArrayList<TLRPC.TL_sendAsPeer> arrayList3 = arrayList2;
                                    long j = peer4.channel_id;
                                    if (j == 0 || j != peer3.channel_id) {
                                        long j2 = peer4.user_id;
                                        if (j2 == 0 || j2 != peer3.user_id) {
                                            long j3 = peer4.chat_id;
                                            if (j3 == 0 || j3 != peer3.chat_id) {
                                                i9++;
                                                view2 = view3;
                                                arrayList2 = arrayList3;
                                            }
                                        }
                                    }
                                    oz1Var3.x.g1(i9, (size2 - ((arrayList3.size() - 2) * M)) + cm.M(7.0f) + ((i9 == arrayList3.size() + (-1) || bn9Var.getMeasuredHeight() >= size2) ? 0 : bn9Var.getMeasuredHeight() % M));
                                    if (bn9Var.computeVerticalScrollOffset() > 0) {
                                        view3.animate().cancel();
                                        view3.animate().alpha(1.0f).setDuration(150L).start();
                                    }
                                }
                            } else {
                                b = 1;
                                c = 2;
                            }
                            la6Var.setScaleX(0.25f);
                            la6Var.setScaleY(0.25f);
                            roaVar.setAlpha(0.25f);
                            j7b j7bVar = new j7b(la6Var, j7b.q);
                            j7bVar.m = fr1.k(1.0f, 750.0f, 1.0f);
                            final byte b4 = 0;
                            j7bVar.b(new ey3() { // from class: poa
                                @Override // ey3
                                public final void a(j7b j7bVar2, float f8, float f9) {
                                    byte b5 = b4;
                                    oz1 oz1Var4 = oz1Var3;
                                    switch (b5) {
                                        case 0:
                                            oz1Var4.p.setScaleX(1.0f / f8);
                                            break;
                                        default:
                                            oz1Var4.p.setScaleY(1.0f / f8);
                                            break;
                                    }
                                }
                            });
                            j7b j7bVar2 = new j7b(la6Var, j7b.r);
                            j7bVar2.m = fr1.k(1.0f, 750.0f, 1.0f);
                            final byte b5 = b;
                            j7bVar2.b(new ey3() { // from class: poa
                                @Override // ey3
                                public final void a(j7b j7bVar22, float f8, float f9) {
                                    byte b52 = b5;
                                    oz1 oz1Var4 = oz1Var3;
                                    switch (b52) {
                                        case 0:
                                            oz1Var4.p.setScaleX(1.0f / f8);
                                            break;
                                        default:
                                            oz1Var4.p.setScaleY(1.0f / f8);
                                            break;
                                    }
                                }
                            });
                            cy3 cy3Var = j7b.v;
                            j7b j7bVar3 = new j7b(la6Var, cy3Var);
                            j7bVar3.m = fr1.k(1.0f, 750.0f, 1.0f);
                            j7b j7bVar4 = new j7b(roaVar, cy3Var);
                            j7bVar4.m = fr1.k(1.0f, 750.0f, 1.0f);
                            j7b[] j7bVarArr = new j7b[4];
                            j7bVarArr[0] = j7bVar;
                            j7bVarArr[1] = j7bVar2;
                            j7bVarArr[c] = j7bVar3;
                            j7bVarArr[3] = j7bVar4;
                            for (j7b j7bVar5 : Arrays.asList(j7bVarArr)) {
                                arrayList.add(j7bVar5);
                                j7bVar5.a(new y31(oz1Var3, j7bVar5, (byte) 6));
                                j7bVar5.h();
                            }
                            oz1 oz1Var4 = chatActivityEnterView2.u0;
                            chatActivityEnterView2.w0 = i;
                            chatActivityEnterView2.x0 = i2;
                            oz1Var4.showAtLocation(view, 51, i, i2);
                            chatActivityEnterView2.t0.setProgress(1.0f);
                            break;
                        }
                    }
                } else {
                    chatActivityEnterView2.v0 = new ox1(chatActivityEnterView2, (byte) 17);
                    if (chatActivityEnterView2.f9) {
                        chatActivityEnterView2.Q0(true, false, true);
                        break;
                    } else {
                        chatActivityEnterView2.Q0(true, true, true);
                        break;
                    }
                }
                break;
            case 3:
                float f8 = ChatActivityEnterView.j9;
                zw1 zw1Var2 = chatActivityEnterView.H3;
                xy1 xy1Var = chatActivityEnterView.U0;
                if (chatActivityEnterView.r0()) {
                    if (chatActivityEnterView.b7 == null) {
                        chatActivityEnterView.c7 = true;
                        float f9 = chatActivityEnterView.E0 ? 0.5f : 1.0f;
                        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        chatActivityEnterView.b7 = ofFloat;
                        ofFloat.addUpdateListener(new to1(chatActivityEnterView, f9, (byte) 1));
                        chatActivityEnterView.b7.addListener(new v7(chatActivityEnterView, f9, (byte) 3));
                        chatActivityEnterView.b7.setDuration(180L);
                        chatActivityEnterView.b7.setInterpolator(i83.i);
                        chatActivityEnterView.b7.start();
                        break;
                    }
                } else {
                    kb kbVar2 = chatActivityEnterView.b0;
                    if (kbVar2 == null || !kbVar2.f) {
                        if (xy1Var.x) {
                            y56 y56Var = chatActivityEnterView.H8;
                            if (y56Var != null) {
                                y56Var.v();
                                chatActivityEnterView.H8 = null;
                                break;
                            } else {
                                yz1 yz1Var3 = chatActivityEnterView.I0;
                                if (yz1Var3 != null && zw1Var2 != null) {
                                    yz1Var3.m();
                                    FrameLayout frameLayout = chatActivityEnterView.e2;
                                    y56 y56Var2 = new y56(frameLayout != null ? frameLayout : chatActivityEnterView, chatActivityEnterView.N4, xy1Var, false, false, true);
                                    y56Var2.p0 = cm.M(280.0f);
                                    zw1.K6(new ye7(y56Var2, chatActivityEnterView.I0), zw1Var2.h, true, true, true, true);
                                    y56Var2.l0 = true;
                                    y56Var2.p = new bl1(chatActivityEnterView, y56Var2, (byte) 27);
                                    chatActivityEnterView.H8 = y56Var2;
                                    y56Var2.c0();
                                    break;
                                }
                            }
                        } else if (chatActivityEnterView.E0) {
                            chatActivityEnterView.l2();
                            break;
                        } else if (chatActivityEnterView.W0() && chatActivityEnterView.X2 == 0) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.b2(0, true);
                                s02 s02Var2 = chatActivityEnterView.Y0;
                                if (s02Var2 != null) {
                                    s02Var2.r(false);
                                }
                                yz1 yz1Var4 = chatActivityEnterView.I0;
                                if (yz1Var4 != null) {
                                    yz1Var4.requestFocus();
                                }
                            }
                            if (chatActivityEnterView.r4) {
                                chatActivityEnterView.c2(false, true, false, true);
                                chatActivityEnterView.d4 = true;
                                cm.g3(new iy1(chatActivityEnterView, (byte) 5), 200L);
                                break;
                            } else {
                                chatActivityEnterView.r1();
                                break;
                            }
                        } else {
                            chatActivityEnterView.k2(1, 0, true, true);
                            s02 s02Var3 = chatActivityEnterView.Y0;
                            yz1 yz1Var5 = chatActivityEnterView.I0;
                            boolean z3 = yz1Var5 != null && yz1Var5.length() > 0;
                            if (zw1Var2 != null) {
                                pr5 pr5Var = zw1Var2.Q1;
                                if (pr5Var != null) {
                                    if (pr5Var.c0) {
                                        pr5Var.f(true);
                                    }
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                zw1Var2.Q1 = null;
                                if (z2) {
                                    z = true;
                                    s02Var3.A(z3, z);
                                    break;
                                }
                            }
                            z = false;
                            s02Var3.A(z3, z);
                        }
                    }
                }
                break;
            case 4:
                float f10 = ChatActivityEnterView.j9;
                kb kbVar3 = chatActivityEnterView.b0;
                if ((kbVar3 == null || !kbVar3.f) && chatActivityEnterView.J != 0.0f) {
                    chatActivityEnterView.R3.B1();
                    break;
                }
                break;
            case 5:
                float f11 = ChatActivityEnterView.j9;
                chatActivityEnterView.o1();
                break;
            case 6:
                float f12 = ChatActivityEnterView.j9;
                chatActivityEnterView.s1();
                break;
            case 7:
                float f13 = ChatActivityEnterView.j9;
                c12 c12Var2 = chatActivityEnterView.R3;
                if (c12Var2 != null) {
                    c12Var2.b0();
                    break;
                }
                break;
            case 8:
                float f14 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.T2 != null) {
                    if (chatActivityEnterView.g0 - chatActivityEnterView.h0 >= 0) {
                        x02 C = chatActivityEnterView.C();
                        chatActivityEnterView.U2 = C;
                        r61 d = r61.d(chatActivityEnterView.U);
                        String str = chatActivityEnterView.T2.link;
                        String str2 = C.a;
                        ArrayList<TLRPC.MessageEntity> arrayList4 = C.b;
                        iy1 iy1Var = new iy1(chatActivityEnterView, (byte) 6);
                        TL_account.TL_businessChatLink c2 = d.c(str);
                        if (c2 != null) {
                            TL_account.TL_inputBusinessChatLink tL_inputBusinessChatLink = new TL_account.TL_inputBusinessChatLink();
                            tL_inputBusinessChatLink.message = str2;
                            tL_inputBusinessChatLink.entities = arrayList4;
                            tL_inputBusinessChatLink.title = c2.title;
                            d.b(c2, tL_inputBusinessChatLink, iy1Var);
                            break;
                        }
                    } else {
                        NumberTextView numberTextView = chatActivityEnterView.f0;
                        if (numberTextView != null) {
                            cm.D3(3.5f, numberTextView, null);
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
            case 9:
                float f15 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.W0.getVisibility() == 0 && chatActivityEnterView.W0.getAlpha() == 1.0f && !chatActivityEnterView.c4) {
                    if (!chatActivityEnterView.r3 || (yz1Var = chatActivityEnterView.I0) == null || !yz1Var.isFocused()) {
                        if (chatActivityEnterView.r4) {
                            if (chatActivityEnterView.J2 != 0) {
                                chatActivityEnterView.b2(0, true);
                                chatActivityEnterView.Y0.r(true);
                                chatActivityEnterView.Y0.y();
                                if (chatActivityEnterView.q4) {
                                    chatActivityEnterView.P(true);
                                }
                            } else if (!chatActivityEnterView.w4 && (s02Var = chatActivityEnterView.Y0) != null) {
                                s02Var.N(false);
                            }
                        } else if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.Y0.N(true);
                        }
                        if (!chatActivityEnterView.w4) {
                            chatActivityEnterView.c2(!chatActivityEnterView.r4, true, false, true);
                            break;
                        }
                    }
                }
                break;
            case 10:
                float f16 = ChatActivityEnterView.j9;
                dr0 dr0Var = chatActivityEnterView.p0;
                boolean z4 = dr0Var.w;
                dr0Var.setOpened(!z4);
                try {
                    chatActivityEnterView.performHapticFeedback(3, 2);
                } catch (Exception unused3) {
                }
                if (chatActivityEnterView.M0()) {
                    if (!z4) {
                        if (!chatActivityEnterView.a1 && !chatActivityEnterView.b1) {
                            chatActivityEnterView.u1();
                            break;
                        } else {
                            cm.g3(new iy1(chatActivityEnterView, (byte) 20), 275L);
                            chatActivityEnterView.P0(false);
                            break;
                        }
                    }
                } else {
                    wz1 wz1Var = chatActivityEnterView.q0;
                    if (z4) {
                        if (wz1Var != null) {
                            wz1Var.c();
                            break;
                        }
                    } else {
                        if (wz1Var == null) {
                            wz1 wz1Var2 = new wz1(chatActivityEnterView, chatActivityEnterView.getContext());
                            chatActivityEnterView.q0 = wz1Var2;
                            ev evVar = wz1Var2.c;
                            chatActivityEnterView.getContext();
                            evVar.setLayoutManager(new ug6());
                            ev evVar2 = chatActivityEnterView.q0.c;
                            cr0 cr0Var = new cr0();
                            cr0Var.c = new ArrayList();
                            cr0Var.d = new ArrayList();
                            cr0Var.e = new ArrayList();
                            chatActivityEnterView.r0 = cr0Var;
                            evVar2.setAdapter(cr0Var);
                            chatActivityEnterView.q0.c.setOnItemClickListener(new xz1(chatActivityEnterView));
                            chatActivityEnterView.q0.c.setOnItemLongClickListener(new mz1(chatActivityEnterView));
                            chatActivityEnterView.q0.setClipToPadding(false);
                            chatActivityEnterView.e2.addView(chatActivityEnterView.q0, zdf.e(-1, -1, 80));
                            chatActivityEnterView.q0.setVisibility(8);
                            cu6 cu6Var = chatActivityEnterView.M8;
                            if (cu6Var != null) {
                                chatActivityEnterView.r0.E(cu6Var);
                            }
                            chatActivityEnterView.v2();
                        }
                        wz1 wz1Var3 = chatActivityEnterView.q0;
                        if (wz1Var3.getVisibility() != 0) {
                            wz1Var3.setVisibility(0);
                            wz1Var3.c.B0(0);
                            wz1Var3.n = true;
                            wz1Var3.f = false;
                            break;
                        } else if (wz1Var3.f) {
                            wz1Var3.f = false;
                            wz1Var3.a();
                            wz1Var3.d(false);
                            break;
                        }
                    }
                }
                break;
            case 11:
                float f17 = ChatActivityEnterView.j9;
                yz1 yz1Var6 = chatActivityEnterView.I0;
                String obj2 = yz1Var6 != null ? yz1Var6.getText().toString() : "";
                int indexOf = obj2.indexOf(32);
                if (indexOf != -1 && indexOf != obj2.length() - 1) {
                    chatActivityEnterView.setFieldText(obj2.substring(0, indexOf + 1));
                    break;
                } else {
                    chatActivityEnterView.setFieldText("");
                    break;
                }
                break;
            case 12:
                float f18 = ChatActivityEnterView.j9;
                ui7 ui7Var = chatActivityEnterView.P0;
                if (ui7Var == null || ui7Var.x0) {
                    AnimatorSet animatorSet = chatActivityEnterView.l3;
                    if ((animatorSet == null || !animatorSet.isRunning()) && chatActivityEnterView.j0 == null) {
                        chatActivityEnterView.G1();
                        break;
                    }
                }
                break;
            case 13:
                float f19 = ChatActivityEnterView.j9;
                chatActivityEnterView.s1();
                break;
            case 14:
                float f20 = ChatActivityEnterView.j9;
                tz1 tz1Var = chatActivityEnterView.R0;
                if (tz1Var != null && tz1Var.isShowing()) {
                    chatActivityEnterView.R0.dismiss();
                }
                ek.I(chatActivityEnterView.G3, chatActivityEnterView.H3.a(), new kz1(chatActivityEnterView, (byte) 1), chatActivityEnterView.N4);
                break;
            case 15:
                float f21 = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView3 = this.b;
                tz1 tz1Var2 = chatActivityEnterView3.R0;
                if (tz1Var2 != null && tz1Var2.isShowing()) {
                    chatActivityEnterView3.R0.dismiss();
                }
                chatActivityEnterView3.H1(true, 2147483646, 0, 0L, true);
                break;
            case 16:
                float f22 = ChatActivityEnterView.j9;
                ChatActivityEnterView chatActivityEnterView4 = this.b;
                tz1 tz1Var3 = chatActivityEnterView4.R0;
                if (tz1Var3 != null && tz1Var3.isShowing()) {
                    chatActivityEnterView4.R0.dismiss();
                }
                chatActivityEnterView4.H1(false, 0, 0, 0L, true);
                break;
            case 17:
                float f23 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.h9 == 3 && (c12Var = chatActivityEnterView.R3) != null) {
                    c12Var.Z0();
                    break;
                }
                break;
            case 18:
                float f24 = ChatActivityEnterView.j9;
                AnimatorSet animatorSet2 = chatActivityEnterView.l3;
                if (animatorSet2 == null || !animatorSet2.isRunning()) {
                    int[] iArr2 = chatActivityEnterView.U1;
                    int[] iArr3 = chatActivityEnterView.T1;
                    if (!chatActivityEnterView.M1 || chatActivityEnterView.W1 || (vl9Var = chatActivityEnterView.l1) == null || chatActivityEnterView.T3 == null || vl9Var.getVisibility() != 0 || chatActivityEnterView.l1.getWidth() <= 0 || (ei9Var = chatActivityEnterView.k1) == null) {
                        chatActivityEnterView.D1();
                        break;
                    } else if (chatActivityEnterView.l1.V0 == null) {
                        ei9Var.getLocationInWindow(iArr3);
                        chatActivityEnterView.l1.getLocationInWindow(iArr2);
                        float width = (chatActivityEnterView.k1.getWidth() / 2.0f) + (iArr3[0] - iArr2[0]);
                        TLRPC.TL_document tL_document = chatActivityEnterView.T3;
                        chatActivityEnterView.D5 = null;
                        float height = ((chatActivityEnterView.k1.getHeight() / 2.0f) + (iArr3[1] - iArr2[1])) - cm.M(3.0f);
                        chatActivityEnterView.N8 = SystemClock.uptimeMillis() + 380;
                        zy1 zy1Var = chatActivityEnterView.j2;
                        if (zy1Var != null) {
                            zy1Var.invalidate();
                        }
                        cm.g3(new bl1(chatActivityEnterView, tL_document, (byte) 25), 100L);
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
                        chatActivityEnterView.I5.setInterpolator(i83.g);
                        chatActivityEnterView.I5.addUpdateListener(new qx1(chatActivityEnterView, b3));
                        chatActivityEnterView.I5.start();
                        s8d s8dVar = chatActivityEnterView.u1;
                        if (s8dVar != null && (j8dVar = s8dVar.R) != null && j8dVar.T) {
                            j8dVar.T = false;
                            j8dVar.h0 = -1;
                            j8dVar.invalidate();
                        }
                        vl9 vl9Var2 = chatActivityEnterView.l1;
                        nz1 nz1Var = new nz1(chatActivityEnterView);
                        RectF rectF = vl9Var2.i0;
                        edb edbVar = vl9Var2.L0;
                        if (vl9Var2.V0 == null && !vl9Var2.Z0) {
                            int width2 = vl9Var2.getWidth();
                            int height2 = vl9Var2.getHeight();
                            if (!vl9Var2.g0 || width2 <= 0 || height2 <= 0) {
                                nz1Var.a();
                                break;
                            } else {
                                vl9Var2.setPlaying(false);
                                vl9Var2.s0 = false;
                                vl9Var2.c0 = false;
                                try {
                                    Bitmap createBitmap = Bitmap.createBitmap(width2, height2, Bitmap.Config.ARGB_8888);
                                    float f25 = width2;
                                    rectF.set(0.0f, 0.0f, f25, height2);
                                    vl9Var2.b(new Canvas(createBitmap), rectF, 1.0f);
                                    int[] iArr4 = new int[width2 * height2];
                                    createBitmap.getPixels(iArr4, 0, width2, 0, 0, width2, height2);
                                    int i10 = width2;
                                    int i11 = height2;
                                    vl9Var2.c1 = vl9Var2.f();
                                    vl9Var2.b1 = width < f25 / 2.0f;
                                    int max = Math.max(1, Math.round(cm.p * 0.75f));
                                    int i12 = 0;
                                    for (int i13 = 0; i13 < i11; i13 += max) {
                                        for (int i14 = 0; i14 < i10; i14 += max) {
                                            int i15 = iArr4[(i13 * i10) + i14];
                                            if ((i15 >>> 24) > 60) {
                                                if (vl9Var2.e(i15)) {
                                                    i12++;
                                                } else {
                                                    i5++;
                                                }
                                            }
                                        }
                                    }
                                    float f26 = i12 > 1100 ? 1100.0f / i12 : 1.0f;
                                    float min = i5 > 0 ? Math.min(1.0f, 360.0f / i5) : 0.0f;
                                    edbVar.a();
                                    edbVar.T = 0.0f;
                                    edbVar.S = 0.0f;
                                    edbVar.e(vl9Var2.c1);
                                    edbVar.b = edb.l(j6c.u0(j6c.Je, vl9Var2.a), vl9Var2.c1);
                                    float f27 = cm.p;
                                    int i16 = 0;
                                    int i17 = 0;
                                    int i18 = 0;
                                    while (i16 < i11) {
                                        int i19 = 0;
                                        while (i19 < i10) {
                                            int i20 = iArr4[(i16 * i10) + i19];
                                            int i21 = i10;
                                            int i22 = i11;
                                            if ((i20 >>> 24) > 60) {
                                                i18++;
                                                int i23 = i18 * 7;
                                                if (vl9.c(i23 + 3) <= (vl9Var2.e(i20) ? f26 : min)) {
                                                    float f28 = vl9Var2.b1 ? i19 / f25 : 1.0f - (i19 / f25);
                                                    float c3 = (((vl9.c(i23 + 13) * 0.04f) + (0.42f * f28)) * 760.0f) / 1000.0f;
                                                    float c4 = vl9.c(i23 + 11);
                                                    float c5 = vl9.c(i23 + 12);
                                                    float f29 = c4 - 0.5f;
                                                    f2 = f26;
                                                    float f30 = max;
                                                    i3 = max;
                                                    float f31 = (f29 * f30) + i19;
                                                    float f32 = c5 - 0.5f;
                                                    i4 = i16;
                                                    float f33 = (f32 * f30) + i16;
                                                    f3 = min;
                                                    f4 = f25;
                                                    float g = fr1.g(c4, 0.25f, 0.25f, width - f31, f31);
                                                    f = height;
                                                    vl9Var2.L0.j(f31, f33, g, Math.min(f33, f) - (((vl9.c(i23 + 14) * 9.0f) + 3.0f) * f27), y40.y(f32, 4.0f, f27, width), y40.y(f29, 4.0f, f27, f), cyb.A(f28, 0.3f, 0.8f, (vl9.c(i23 + 15) * 0.2f) + 0.45f), c3);
                                                    i17++;
                                                    i19 += i3;
                                                    height = f;
                                                    min = f3;
                                                    i10 = i21;
                                                    i11 = i22;
                                                    f26 = f2;
                                                    max = i3;
                                                    i16 = i4;
                                                    f25 = f4;
                                                }
                                            }
                                            f = height;
                                            i3 = max;
                                            f2 = f26;
                                            i4 = i16;
                                            f3 = min;
                                            f4 = f25;
                                            i19 += i3;
                                            height = f;
                                            min = f3;
                                            i10 = i21;
                                            i11 = i22;
                                            f26 = f2;
                                            max = i3;
                                            i16 = i4;
                                            f25 = f4;
                                        }
                                        i16 += max;
                                        i11 = i11;
                                    }
                                    vl9Var2.V0 = createBitmap;
                                    vl9Var2.W0 = i17;
                                    vl9Var2.Y0 = nz1Var;
                                    vl9Var2.X0 = SystemClock.uptimeMillis();
                                    vl9Var2.invalidate();
                                    break;
                                } catch (Throwable unused5) {
                                    nz1Var.a();
                                    return;
                                }
                            }
                        }
                    }
                }
                break;
            case 19:
                float f34 = ChatActivityEnterView.j9;
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.b2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    yz1 yz1Var7 = chatActivityEnterView.I0;
                    if (yz1Var7 != null) {
                        yz1Var7.requestFocus();
                    }
                }
                if (chatActivityEnterView.f3 != null) {
                    if (!chatActivityEnterView.W0() || chatActivityEnterView.X2 != 1) {
                        chatActivityEnterView.k2(1, 1, true, true);
                    } else if (chatActivityEnterView.W0() && chatActivityEnterView.X2 == 1) {
                        chatActivityEnterView.k2(0, 1, true, false);
                    }
                } else if (chatActivityEnterView.h3) {
                    chatActivityEnterView.setFieldText("/");
                    yz1 yz1Var8 = chatActivityEnterView.I0;
                    if (yz1Var8 != null) {
                        yz1Var8.requestFocus();
                    }
                    chatActivityEnterView.q1();
                }
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.c2(false, false, false, true);
                    break;
                }
                break;
            case 20:
                float f35 = ChatActivityEnterView.j9;
                c12 c12Var3 = chatActivityEnterView.R3;
                if (c12Var3 != null && !c12Var3.d()) {
                    c12 c12Var4 = chatActivityEnterView.R3;
                    k12 k12Var = chatActivityEnterView.J0;
                    c12Var4.N0(k12Var, ((t3b) k12Var.c).getText(), true);
                    break;
                }
                break;
            case 21:
                a(view);
                break;
            default:
                float f36 = ChatActivityEnterView.j9;
                chatActivityEnterView.v0();
                break;
        }
    }
}
