// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s91(w33 w33Var, pw9 pw9Var, b61 b61Var) {
        this.a = (byte) 23;
        this.b = pw9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        so5 so5Var;
        so5 so5Var2;
        byte b = this.a;
        byte b2 = 2;
        final byte b3 = 0;
        final byte b4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fj7) obj).run();
                break;
            case 1:
                o79 o79Var = (o79) ((hp0) obj).e;
                if (!o79Var.b()) {
                    o79Var.setProgress(0.0f);
                    o79Var.d();
                    break;
                }
                break;
            case 2:
                mb1 mb1Var = (mb1) obj;
                CameraView cameraView = mb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) mb1Var.w.getBackground();
                    AnimatorSet animatorSet = mb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        mb1Var.x = null;
                    }
                    mb1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, go.e, mb1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new fb1(mb1Var, b4));
                    mb1Var.x.playTogether(ofInt);
                    mb1Var.x.setDuration(200L);
                    mb1Var.x.setInterpolator(k63.f);
                    mb1Var.x.addListener(new a91(mb1Var, b4));
                    mb1Var.x.start();
                    Object tag = mb1Var.w.getTag();
                    ImageView imageView = mb1Var.w;
                    if (tag != null) {
                        imageView.setTag(null);
                        cameraSession.setCurrentFlashMode("off");
                        break;
                    } else {
                        imageView.setTag(1);
                        cameraSession.setCurrentFlashMode("torch");
                        break;
                    }
                }
                break;
            case 3:
                qc1 qc1Var = (qc1) obj;
                kc1 kc1Var = qc1Var.f;
                kc1Var.l();
                kc1Var.m(true);
                ic1 ic1Var = qc1Var.d0;
                pl.r(ic1Var);
                ic1Var.run();
                break;
            case 4:
                uc1 uc1Var = (uc1) obj;
                ah7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(uc1Var.getContext(), new x73());
                b1Var.k1(uc1Var.f.getText());
                b1Var.a2 = new kg2(uc1Var, (byte) 12);
                b1Var.i1(0L, true, new g12(uc1Var, b2));
                b1Var.show();
                break;
            case 5:
                ((ehb) obj).B();
                break;
            case 6:
                ((dd7) obj).run();
                break;
            case 7:
                ((yi1) obj).A0();
                break;
            case 8:
                cw1 cw1Var = ((qr1) obj).b;
                cw1Var.j0.p();
                e51 e51Var = cw1Var.Y1;
                if (e51Var != null) {
                    e51Var.U0(0, null);
                }
                cw1Var.ma();
                break;
            case 9:
                cw1 cw1Var2 = ((mv1) obj).a;
                so5Var = ((e) cw1Var2).parentLayout;
                if (so5Var != null) {
                    so5Var2 = ((e) cw1Var2).parentLayout;
                    ((ActionBarLayout) so5Var2).p();
                    break;
                }
                break;
            case 10:
                int i = ChatActivityEnterView.Y7;
                ((ex1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 11:
                ((d62) obj).K.U(null, null);
                break;
            case 12:
                k92 k92Var = (k92) obj;
                k92Var.W(true, 0, 0, 0L, false);
                ua7 ua7Var = k92Var.l0;
                if (ua7Var != null) {
                    ua7Var.f(true);
                    k92Var.l0 = null;
                    break;
                }
                break;
            case 13:
                ob2 ob2Var = (ob2) obj;
                ob2Var.w.setProgress(0.0f);
                ob2Var.w.d();
                break;
            case 14:
                ((gf2) obj).e.o0(true);
                break;
            case 15:
                pk2 pk2Var = (pk2) obj;
                if (!pk2Var.q1) {
                    int i2 = pk2Var.p1;
                    if (i2 != pk2Var.o1) {
                        pk2Var.q1 = true;
                        int i3 = 70;
                        if (i2 == 3) {
                            b3 = 2678400;
                        } else if (i2 == 2) {
                            b3 = 604800;
                        } else if (i2 == 1) {
                            b3 = 86400;
                        } else {
                            i3 = 71;
                        }
                        int i4 = i3;
                        yg1 yg1Var = pk2Var.r1.a;
                        ah7 messagesController = yg1Var.getMessagesController();
                        TLRPC.Chat chat = yg1Var.f;
                        messagesController.W4(b3, -chat.id);
                        TLRPC.ChatFull N0 = yg1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            yg1Var.x.k(-chat.id, i4, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (!pk2Var.q1) {
                        pk2Var.dismiss();
                        break;
                    } else {
                        pl.f3(new ce2(pk2Var, (byte) 7), 200L);
                        break;
                    }
                }
                break;
            case 16:
                ((ko2) obj).dismiss();
                break;
            case 17:
                op2 op2Var = (op2) obj;
                TLRPC.Chat chat2 = op2Var.J;
                if (chat2 != null && !chat2.title.equals(((wt0) op2Var.r.b).getText().toString())) {
                    op2Var.getMessagesController().A(op2Var.J.id, ((wt0) op2Var.r.b).getText().toString(), new jp2(op2Var, b4));
                }
                TLRPC.Chat chat3 = op2Var.J;
                if (chat3 != null && op2Var.n != op2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    op2Var.J.default_banned_rights.manage_linked_peers = !op2Var.n;
                    op2Var.getMessagesController().V4(op2Var.c, op2Var.J.default_banned_rights, false, op2Var);
                }
                op2Var.finishFragment();
                break;
            case 18:
                ((pp2) obj).dismiss();
                break;
            case 19:
                ((iq2) obj).n.j1.D(0);
                break;
            case 20:
                oq2 oq2Var = ((jq2) obj).r;
                if (!oe2.w(27, oq2Var.l1)) {
                    oq2Var.dismiss();
                    break;
                } else {
                    b61 b61Var = oq2Var.n1;
                    if (!b61Var.R) {
                        b61Var.setLoading(true);
                        ah7 s1 = ah7.s1(oq2Var.a);
                        cq2 cq2Var = new cq2(oq2Var, b2);
                        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                        tL_channels_getAdminedPublicChannels.for_community_peer = true;
                        s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new qc(b3), new hg2((Object) s1, (Object) cq2Var, (byte) 28));
                        break;
                    }
                }
                break;
            case 21:
                ((ContactsActivity) obj).l0();
                break;
            case 22:
                ((n23) obj).run();
                break;
            case 23:
                pw9 pw9Var = (pw9) obj;
                nfb nfbVar = (nfb) pw9Var.b;
                w33[] w33VarArr = (w33[]) pw9Var.c;
                nfbVar.a0.w1 = true;
                w33VarArr[0].dismiss();
                nfbVar.h(true);
                break;
            case 24:
                e73 e73Var = (e73) obj;
                if (e73Var.k) {
                    e73Var.d();
                    break;
                }
                break;
            case 25:
                ((uqb[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 26:
                ((ly0) ((rfd) obj).a).w0.run();
                break;
            case 27:
                ep9.n(3, (e) obj);
                break;
            case 28:
                ((mg3) obj).Y0(true);
                break;
            default:
                final ch3 ch3Var = (ch3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ch3Var.getContext());
                String M0 = qf6.M0(2131752055, null);
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131752053, null);
                alertDialog$Builder.g(qf6.M0(2131752562, null), new nd() { // from class: ah3
                    @Override // nd
                    public final void n(qd qdVar2, int i5) {
                        byte b5 = b3;
                        ch3 ch3Var2 = ch3Var;
                        switch (b5) {
                            case 0:
                                ch3Var2.dismiss();
                                break;
                            default:
                                ch3Var2.dismiss();
                                o17 o17Var = ch3Var2.Q1;
                                ((y71) o17Var.c).f0(ch3Var2.P1, ch3Var2.S1, ch3Var2.X1);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(qf6.M0(2131752058, null), new nd() { // from class: ah3
                    @Override // nd
                    public final void n(qd qdVar2, int i5) {
                        byte b5 = b4;
                        ch3 ch3Var2 = ch3Var;
                        switch (b5) {
                            case 0:
                                ch3Var2.dismiss();
                                break;
                            default:
                                ch3Var2.dismiss();
                                o17 o17Var = ch3Var2.Q1;
                                ((y71) o17Var.c).f0(ch3Var2.P1, ch3Var2.S1, ch3Var2.X1);
                                break;
                        }
                    }
                });
                qdVar.show();
                qdVar.h();
                break;
        }
    }

    public /* synthetic */ s91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
