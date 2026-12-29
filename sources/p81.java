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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class p81 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p81(u33 u33Var, yn9 yn9Var, w61 w61Var) {
        this.a = (byte) 25;
        this.b = yn9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        lr5 lr5Var;
        lr5 lr5Var2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                t81 t81Var = (t81) ((r81) obj).f;
                t81Var.P = !t81Var.P;
                t81Var.I0(true);
                t81Var.G0();
                break;
            case 1:
                h91 h91Var = (h91) obj;
                switch (h91Var.f) {
                    case 0:
                        ((i91) h91Var.h).r.J.a(null, (w81) h91Var.getTag(), true);
                        break;
                    default:
                        ((n91) h91Var.h).n.J.a(null, (w81) h91Var.getTag(), true);
                        break;
                }
            case 2:
                ((qm7) obj).run();
                break;
            case 3:
                lc9 lc9Var = (lc9) ((fq0) obj).e;
                if (!lc9Var.b()) {
                    lc9Var.setProgress(0.0f);
                    lc9Var.d();
                    break;
                }
                break;
            case 4:
                cc1 cc1Var = (cc1) obj;
                CameraView cameraView = cc1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) cc1Var.w.getBackground();
                    AnimatorSet animatorSet = cc1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        cc1Var.x = null;
                    }
                    cc1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, fp.e, cc1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new vb1(cc1Var, b4));
                    cc1Var.x.playTogether(ofInt);
                    cc1Var.x.setDuration(200L);
                    cc1Var.x.setInterpolator(i63.f);
                    cc1Var.x.addListener(new sz0(cc1Var, b2));
                    cc1Var.x.start();
                    Object tag = cc1Var.w.getTag();
                    ImageView imageView = cc1Var.w;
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
            case 5:
                fd1 fd1Var = (fd1) obj;
                ad1 ad1Var = fd1Var.f;
                ad1Var.l();
                ad1Var.m(true);
                yc1 yc1Var = fd1Var.g0;
                nm.r(yc1Var);
                yc1Var.run();
                break;
            case 6:
                jd1 jd1Var = (jd1) obj;
                mk7.g1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(jd1Var.getContext(), new y73());
                a1Var.l1(jd1Var.f.getText());
                a1Var.d2 = new ng2(jd1Var, (byte) 11);
                a1Var.j1(0L, true, new i12(jd1Var, b2));
                a1Var.show();
                break;
            case 7:
                ((ilb) obj).B();
                break;
            case 8:
                ((jg7) obj).run();
                break;
            case 9:
                ((kj1) obj).I0();
                break;
            case 10:
                yv1 yv1Var = ((xr1) obj).b;
                yv1Var.n0.p();
                x51 x51Var = yv1Var.c2;
                if (x51Var != null) {
                    x51Var.U0(0, null);
                }
                yv1Var.xa();
                break;
            case 11:
                yv1 yv1Var2 = ((kv1) obj).a;
                lr5Var = ((e) yv1Var2).parentLayout;
                if (lr5Var != null) {
                    lr5Var2 = ((e) yv1Var2).parentLayout;
                    ((ActionBarLayout) lr5Var2).p();
                    break;
                }
                break;
            case 12:
                float f = ChatActivityEnterView.s9;
                ((ex1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 13:
                ((b62) obj).N.V(null, null);
                break;
            case 14:
                i92 i92Var = (i92) obj;
                i92Var.X(true, 0, 0, 0L, false);
                be7 be7Var = i92Var.o0;
                if (be7Var != null) {
                    be7Var.f(true);
                    i92Var.o0 = null;
                    break;
                }
                break;
            case 15:
                tb2 tb2Var = (tb2) obj;
                tb2Var.w.setProgress(0.0f);
                tb2Var.w.d();
                break;
            case 16:
                ((lf2) obj).e.w0(true);
                break;
            case 17:
                sk2 sk2Var = (sk2) obj;
                if (!sk2Var.t1) {
                    int i = sk2Var.s1;
                    if (i != sk2Var.r1) {
                        sk2Var.t1 = true;
                        int i2 = 70;
                        if (i == 3) {
                            b3 = 2678400;
                        } else if (i == 2) {
                            b3 = 604800;
                        } else if (i == 1) {
                            b3 = 86400;
                        } else {
                            i2 = 71;
                        }
                        int i3 = i2;
                        kh1 kh1Var = (kh1) sk2Var.u1.b;
                        mk7 messagesController = kh1Var.getMessagesController();
                        bxb bxbVar = kh1Var.f;
                        messagesController.a5(b3, -bxbVar.id);
                        dxb P0 = kh1Var.getMessagesController().P0(bxbVar.id);
                        if (P0 != null) {
                            kh1Var.x.k(-bxbVar.id, i3, null, Integer.valueOf(P0.ttl_period), null, null);
                        }
                    }
                    if (!sk2Var.t1) {
                        sk2Var.dismiss();
                        break;
                    } else {
                        nm.i3(new wa2(sk2Var, (byte) 9), 200L);
                        break;
                    }
                }
                break;
            case 18:
                ((qo2) obj).dismiss();
                break;
            case 19:
                up2 up2Var = (up2) obj;
                bxb bxbVar2 = up2Var.M;
                if (bxbVar2 != null && !bxbVar2.title.equals(((wc) up2Var.r.b).getText().toString())) {
                    up2Var.getMessagesController().A(up2Var.M.id, ((wc) up2Var.r.b).getText().toString(), new pp2(up2Var, b4));
                }
                bxb bxbVar3 = up2Var.M;
                if (bxbVar3 != null && up2Var.n != up2Var.h) {
                    if (bxbVar3.default_banned_rights == null) {
                        bxbVar3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    up2Var.M.default_banned_rights.manage_linked_peers = !up2Var.n;
                    up2Var.getMessagesController().Z4(up2Var.c, up2Var.M.default_banned_rights, false, up2Var);
                }
                up2Var.finishFragment();
                break;
            case 20:
                ((vp2) obj).dismiss();
                break;
            case 21:
                ((oq2) obj).n.m1.E(0);
                break;
            case 22:
                uq2 uq2Var = ((pq2) obj).r;
                if (!qe2.w(27, uq2Var.o1)) {
                    uq2Var.dismiss();
                    break;
                } else {
                    w61 w61Var = uq2Var.q1;
                    if (!w61Var.U) {
                        w61Var.setLoading(true);
                        mk7 w1 = mk7.w1(uq2Var.a);
                        jq2 jq2Var = new jq2(uq2Var, b2);
                        ntd ntdVar = new ntd();
                        ntdVar.for_community_peer = true;
                        w1.getConnectionsManager().sendRequestTyped(ntdVar, new lc(b3), new kg2((Object) w1, (Object) jq2Var, (byte) 29));
                        break;
                    }
                }
                break;
            case 23:
                ((ContactsActivity) obj).t0();
                break;
            case 24:
                ((n23) obj).run();
                break;
            case 25:
                yn9 yn9Var = (yn9) obj;
                sjb sjbVar = (sjb) yn9Var.b;
                u33[] u33VarArr = (u33[]) yn9Var.c;
                sjbVar.d0.z1 = true;
                u33VarArr[0].dismiss();
                sjbVar.h(true);
                break;
            case 26:
                c73 c73Var = (c73) obj;
                if (c73Var.k) {
                    c73Var.d();
                    break;
                }
                break;
            case 27:
                ((tie[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 28:
                ((dz0) ((j75) obj).b).z0.run();
                break;
            default:
                mob.t(3, (e) obj);
                break;
        }
    }

    public /* synthetic */ p81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
