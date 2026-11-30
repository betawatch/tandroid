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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t81 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t81(h23 h23Var, tw9 tw9Var, d51 d51Var) {
        this.a = (byte) 23;
        this.b = tw9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        vl5 vl5Var;
        vl5 vl5Var2;
        byte b = this.a;
        byte b2 = 2;
        final byte b3 = 0;
        final byte b4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ig7) obj).run();
                break;
            case 1:
                m49 m49Var = (m49) ((jo0) obj).e;
                if (!m49Var.b()) {
                    m49Var.setProgress(0.0f);
                    m49Var.d();
                    break;
                }
                break;
            case 2:
                na1 na1Var = (na1) obj;
                CameraView cameraView = na1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) na1Var.w.getBackground();
                    AnimatorSet animatorSet = na1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        na1Var.x = null;
                    }
                    na1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, rn.e, na1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new ga1(na1Var, b4));
                    na1Var.x.playTogether(ofInt);
                    na1Var.x.setDuration(200L);
                    na1Var.x.setInterpolator(t43.f);
                    na1Var.x.addListener(new h0(na1Var, (byte) 29));
                    na1Var.x.start();
                    Object tag = na1Var.w.getTag();
                    ImageView imageView = na1Var.w;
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
                sb1 sb1Var = (sb1) obj;
                mb1 mb1Var = sb1Var.f;
                mb1Var.d();
                mb1Var.k(true);
                jb1 jb1Var = sb1Var.d0;
                gl.r(jb1Var);
                jb1Var.run();
                break;
            case 4:
                wb1 wb1Var = (wb1) obj;
                ce7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(wb1Var.getContext(), new g63());
                b1Var.q1(wb1Var.f.getText());
                b1Var.e2 = new cf2(wb1Var, (byte) 12);
                b1Var.o1(0L, true, new h02(wb1Var, b2));
                b1Var.show();
                break;
            case 5:
                ((zdb) obj).B();
                break;
            case 6:
                ((va7) obj).run();
                break;
            case 7:
                ((yh1) obj).z0();
                break;
            case 8:
                cv1 cv1Var = ((qq1) obj).b;
                cv1Var.j0.p();
                g41 g41Var = cv1Var.Y1;
                if (g41Var != null) {
                    g41Var.s1(0, null);
                }
                cv1Var.ma();
                break;
            case 9:
                cv1 cv1Var2 = ((mu1) obj).a;
                vl5Var = ((e) cv1Var2).parentLayout;
                if (vl5Var != null) {
                    vl5Var2 = ((e) cv1Var2).parentLayout;
                    ((ActionBarLayout) vl5Var2).p();
                    break;
                }
                break;
            case 10:
                int i = ChatActivityEnterView.X7;
                ((ew1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 11:
                ((x42) obj).r.U(null, null);
                break;
            case 12:
                b82 b82Var = (b82) obj;
                b82Var.L(true, 0, 0, 0L, false);
                x77 x77Var = b82Var.P;
                if (x77Var != null) {
                    x77Var.f(true);
                    b82Var.P = null;
                    break;
                }
                break;
            case 13:
                fa2 fa2Var = (fa2) obj;
                fa2Var.w.setProgress(0.0f);
                fa2Var.w.d();
                break;
            case 14:
                ((xd2) obj).e.m0(true);
                break;
            case 15:
                hj2 hj2Var = (hj2) obj;
                if (!hj2Var.u1) {
                    int i2 = hj2Var.t1;
                    if (i2 != hj2Var.s1) {
                        hj2Var.u1 = true;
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
                        yf1 yf1Var = hj2Var.v1.a;
                        ce7 messagesController = yf1Var.getMessagesController();
                        TLRPC.Chat chat = yf1Var.f;
                        messagesController.V4(b3, -chat.id);
                        TLRPC.ChatFull N0 = yf1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            yf1Var.x.k(-chat.id, i4, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (!hj2Var.u1) {
                        hj2Var.dismiss();
                        break;
                    } else {
                        gl.e3(new ee2(hj2Var, (byte) 5), 200L);
                        break;
                    }
                }
                break;
            case 16:
                ((bn2) obj).dismiss();
                break;
            case 17:
                go2 go2Var = (go2) obj;
                TLRPC.Chat chat2 = go2Var.J;
                if (chat2 != null && !chat2.title.equals(((xs0) go2Var.r.b).getText().toString())) {
                    go2Var.getMessagesController().A(go2Var.J.id, ((xs0) go2Var.r.b).getText().toString(), new bo2(go2Var, b4));
                }
                TLRPC.Chat chat3 = go2Var.J;
                if (chat3 != null && go2Var.n != go2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    go2Var.J.default_banned_rights.manage_linked_peers = !go2Var.n;
                    go2Var.getMessagesController().U4(go2Var.c, go2Var.J.default_banned_rights, false, go2Var);
                }
                go2Var.finishFragment();
                break;
            case 18:
                ((ho2) obj).dismiss();
                break;
            case 19:
                ((zo2) obj).n.n1.F(0);
                break;
            case 20:
                gp2 gp2Var = ((ap2) obj).r;
                if (!fd2.w(27, gp2Var.p1)) {
                    gp2Var.dismiss();
                    break;
                } else {
                    d51 d51Var = gp2Var.r1;
                    if (!d51Var.R) {
                        d51Var.setLoading(true);
                        ce7 s1 = ce7.s1(gp2Var.a);
                        uo2 uo2Var = new uo2(gp2Var, b2);
                        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                        tL_channels_getAdminedPublicChannels.for_community_peer = true;
                        s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new hc(b3), new ze2((Object) s1, (Object) uo2Var, (byte) 28));
                        break;
                    }
                }
                break;
            case 21:
                ((ContactsActivity) obj).k0();
                break;
            case 22:
                ((z03) obj).run();
                break;
            case 23:
                tw9 tw9Var = (tw9) obj;
                jcb jcbVar = (jcb) tw9Var.b;
                h23[] h23VarArr = (h23[]) tw9Var.c;
                jcbVar.a0.A1 = true;
                h23VarArr[0].dismiss();
                jcbVar.h(true);
                break;
            case 24:
                n53 n53Var = (n53) obj;
                if (n53Var.k) {
                    n53Var.d();
                    break;
                }
                break;
            case 25:
                ((lnb[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 26:
                ((nx0) ((wbd) obj).b).y0.run();
                break;
            case 27:
                ck9.o(3, (e) obj);
                break;
            case 28:
                ((ve3) obj).e1(true);
                break;
            default:
                final mf3 mf3Var = (mf3) obj;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mf3Var.getContext());
                String M0 = sc6.M0(2131752055, null);
                hd hdVar = alertDialog$Builder.a;
                hdVar.S = M0;
                hdVar.U = sc6.M0(2131752053, null);
                alertDialog$Builder.g(sc6.M0(2131752562, null), new ed() { // from class: kf3
                    @Override // ed
                    public final void w(hd hdVar2, int i5) {
                        byte b5 = b3;
                        mf3 mf3Var2 = mf3Var;
                        switch (b5) {
                            case 0:
                                mf3Var2.dismiss();
                                break;
                            default:
                                mf3Var2.dismiss();
                                uy6 uy6Var = mf3Var2.U1;
                                ((a71) uy6Var.c).d0(mf3Var2.T1, mf3Var2.W1, mf3Var2.b2);
                                break;
                        }
                    }
                });
                alertDialog$Builder.j(sc6.M0(2131752058, null), new ed() { // from class: kf3
                    @Override // ed
                    public final void w(hd hdVar2, int i5) {
                        byte b5 = b4;
                        mf3 mf3Var2 = mf3Var;
                        switch (b5) {
                            case 0:
                                mf3Var2.dismiss();
                                break;
                            default:
                                mf3Var2.dismiss();
                                uy6 uy6Var = mf3Var2.U1;
                                ((a71) uy6Var.c).d0(mf3Var2.T1, mf3Var2.W1, mf3Var2.b2);
                                break;
                        }
                    }
                });
                hdVar.show();
                hdVar.h();
                break;
        }
    }

    public /* synthetic */ t81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
