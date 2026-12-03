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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ r91(v33 v33Var, pw9 pw9Var, a61 a61Var) {
        this.a = (byte) 23;
        this.b = pw9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        ro5 ro5Var;
        ro5 ro5Var2;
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
                o79 o79Var = (o79) ((gp0) obj).e;
                if (!o79Var.b()) {
                    o79Var.setProgress(0.0f);
                    o79Var.d();
                    break;
                }
                break;
            case 2:
                lb1 lb1Var = (lb1) obj;
                CameraView cameraView = lb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) lb1Var.w.getBackground();
                    AnimatorSet animatorSet = lb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        lb1Var.x = null;
                    }
                    lb1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, fo.e, lb1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new eb1(lb1Var, b4));
                    lb1Var.x.playTogether(ofInt);
                    lb1Var.x.setDuration(200L);
                    lb1Var.x.setInterpolator(j63.f);
                    lb1Var.x.addListener(new z81(lb1Var, b4));
                    lb1Var.x.start();
                    Object tag = lb1Var.w.getTag();
                    ImageView imageView = lb1Var.w;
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
                pc1 pc1Var = (pc1) obj;
                jc1 jc1Var = pc1Var.f;
                jc1Var.l();
                jc1Var.m(true);
                hc1 hc1Var = pc1Var.d0;
                ol.r(hc1Var);
                hc1Var.run();
                break;
            case 4:
                tc1 tc1Var = (tc1) obj;
                zg7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(tc1Var.getContext(), new w73());
                b1Var.k1(tc1Var.f.getText());
                b1Var.a2 = new jg2(tc1Var, (byte) 12);
                b1Var.i1(0L, true, new f12(tc1Var, b2));
                b1Var.show();
                break;
            case 5:
                ((ehb) obj).B();
                break;
            case 6:
                ((rd7) obj).run();
                break;
            case 7:
                ((xi1) obj).A0();
                break;
            case 8:
                bw1 bw1Var = ((pr1) obj).b;
                bw1Var.j0.p();
                d51 d51Var = bw1Var.Y1;
                if (d51Var != null) {
                    d51Var.U0(0, null);
                }
                bw1Var.ma();
                break;
            case 9:
                bw1 bw1Var2 = ((lv1) obj).a;
                ro5Var = ((e) bw1Var2).parentLayout;
                if (ro5Var != null) {
                    ro5Var2 = ((e) bw1Var2).parentLayout;
                    ((ActionBarLayout) ro5Var2).p();
                    break;
                }
                break;
            case 10:
                int i = ChatActivityEnterView.Y7;
                ((dx1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 11:
                ((c62) obj).K.U(null, null);
                break;
            case 12:
                j92 j92Var = (j92) obj;
                j92Var.W(true, 0, 0, 0L, false);
                ta7 ta7Var = j92Var.l0;
                if (ta7Var != null) {
                    ta7Var.f(true);
                    j92Var.l0 = null;
                    break;
                }
                break;
            case 13:
                nb2 nb2Var = (nb2) obj;
                nb2Var.w.setProgress(0.0f);
                nb2Var.w.d();
                break;
            case 14:
                ((ff2) obj).e.o0(true);
                break;
            case 15:
                ok2 ok2Var = (ok2) obj;
                if (!ok2Var.q1) {
                    int i2 = ok2Var.p1;
                    if (i2 != ok2Var.o1) {
                        ok2Var.q1 = true;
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
                        xg1 xg1Var = ok2Var.r1.a;
                        zg7 messagesController = xg1Var.getMessagesController();
                        TLRPC.Chat chat = xg1Var.f;
                        messagesController.U4(b3, -chat.id);
                        TLRPC.ChatFull N0 = xg1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            xg1Var.x.k(-chat.id, i4, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (!ok2Var.q1) {
                        ok2Var.dismiss();
                        break;
                    } else {
                        ol.e3(new be2(ok2Var, (byte) 7), 200L);
                        break;
                    }
                }
                break;
            case 16:
                ((jo2) obj).dismiss();
                break;
            case 17:
                np2 np2Var = (np2) obj;
                TLRPC.Chat chat2 = np2Var.J;
                if (chat2 != null && !chat2.title.equals(((vt0) np2Var.r.b).getText().toString())) {
                    np2Var.getMessagesController().A(np2Var.J.id, ((vt0) np2Var.r.b).getText().toString(), new ip2(np2Var, b4));
                }
                TLRPC.Chat chat3 = np2Var.J;
                if (chat3 != null && np2Var.n != np2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    np2Var.J.default_banned_rights.manage_linked_peers = !np2Var.n;
                    np2Var.getMessagesController().T4(np2Var.c, np2Var.J.default_banned_rights, false, np2Var);
                }
                np2Var.finishFragment();
                break;
            case 18:
                ((op2) obj).dismiss();
                break;
            case 19:
                ((hq2) obj).n.j1.D(0);
                break;
            case 20:
                nq2 nq2Var = ((iq2) obj).r;
                if (!ne2.w(27, nq2Var.l1)) {
                    nq2Var.dismiss();
                    break;
                } else {
                    a61 a61Var = nq2Var.n1;
                    if (!a61Var.R) {
                        a61Var.setLoading(true);
                        zg7 s1 = zg7.s1(nq2Var.a);
                        bq2 bq2Var = new bq2(nq2Var, b2);
                        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                        tL_channels_getAdminedPublicChannels.for_community_peer = true;
                        s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new pc(b3), new gg2((Object) s1, (Object) bq2Var, (byte) 28));
                        break;
                    }
                }
                break;
            case 21:
                ((ContactsActivity) obj).m0();
                break;
            case 22:
                ((m23) obj).run();
                break;
            case 23:
                pw9 pw9Var = (pw9) obj;
                nfb nfbVar = (nfb) pw9Var.b;
                v33[] v33VarArr = (v33[]) pw9Var.c;
                nfbVar.a0.w1 = true;
                v33VarArr[0].dismiss();
                nfbVar.h(true);
                break;
            case 24:
                d73 d73Var = (d73) obj;
                if (d73Var.k) {
                    d73Var.d();
                    break;
                }
                break;
            case 25:
                ((uqb[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 26:
                ((ky0) ((sfd) obj).a).w0.run();
                break;
            case 27:
                dn9.o(3, (e) obj);
                break;
            case 28:
                ((lg3) obj).Y0(true);
                break;
            default:
                final bh3 bh3Var = (bh3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bh3Var.getContext());
                String M0 = pf6.M0(2131752055, null);
                pd pdVar = alertDialog$Builder.a;
                pdVar.S = M0;
                pdVar.U = pf6.M0(2131752053, null);
                alertDialog$Builder.g(pf6.M0(2131752562, null), new md() { // from class: zg3
                    @Override // md
                    public final void n(pd pdVar2, int i5) {
                        byte b5 = b3;
                        bh3 bh3Var2 = bh3Var;
                        switch (b5) {
                            case 0:
                                bh3Var2.dismiss();
                                break;
                            default:
                                bh3Var2.dismiss();
                                n17 n17Var = bh3Var2.Q1;
                                ((x71) n17Var.c).f0(bh3Var2.P1, bh3Var2.S1, bh3Var2.X1);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(pf6.M0(2131752058, null), new md() { // from class: zg3
                    @Override // md
                    public final void n(pd pdVar2, int i5) {
                        byte b5 = b4;
                        bh3 bh3Var2 = bh3Var;
                        switch (b5) {
                            case 0:
                                bh3Var2.dismiss();
                                break;
                            default:
                                bh3Var2.dismiss();
                                n17 n17Var = bh3Var2.Q1;
                                ((x71) n17Var.c).f0(bh3Var2.P1, bh3Var2.S1, bh3Var2.X1);
                                break;
                        }
                    }
                });
                pdVar.show();
                pdVar.h();
                break;
        }
    }

    public /* synthetic */ r91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
