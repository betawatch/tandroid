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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class d81 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d81(g23 g23Var, li9 li9Var, k61 k61Var) {
        this.a = (byte) 25;
        this.b = li9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        fo5 fo5Var;
        fo5 fo5Var2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                h81 h81Var = (h81) ((f81) obj).f;
                h81Var.P = !h81Var.P;
                h81Var.I0(true);
                h81Var.F0();
                break;
            case 1:
                v81 v81Var = (v81) obj;
                switch (v81Var.f) {
                    case 0:
                        ((w81) v81Var.h).r.J.l(null, (k81) v81Var.getTag(), true);
                        break;
                    default:
                        ((b91) v81Var.h).n.J.l(null, (k81) v81Var.getTag(), true);
                        break;
                }
            case 2:
                ((rg7) obj).run();
                break;
            case 3:
                d79 d79Var = (d79) ((xp0) obj).e;
                if (!d79Var.b()) {
                    d79Var.setProgress(0.0f);
                    d79Var.d();
                    break;
                }
                break;
            case 4:
                nb1 nb1Var = (nb1) obj;
                CameraView cameraView = nb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) nb1Var.w.getBackground();
                    AnimatorSet animatorSet = nb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        nb1Var.x = null;
                    }
                    nb1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, hp.e, nb1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new gb1(nb1Var, b4));
                    nb1Var.x.playTogether(ofInt);
                    nb1Var.x.setDuration(200L);
                    nb1Var.x.setInterpolator(t43.f);
                    nb1Var.x.addListener(new hz0(nb1Var, b2));
                    nb1Var.x.start();
                    Object tag = nb1Var.w.getTag();
                    ImageView imageView = nb1Var.w;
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
                qc1 qc1Var = (qc1) obj;
                lc1 lc1Var = qc1Var.f;
                lc1Var.l();
                lc1Var.m(true);
                jc1 jc1Var = qc1Var.g0;
                pm.r(jc1Var);
                jc1Var.run();
                break;
            case 6:
                uc1 uc1Var = (uc1) obj;
                gg7.g1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(uc1Var.getContext(), new j63());
                a1Var.l1(uc1Var.f.getText());
                a1Var.d2 = new af2(uc1Var, (byte) 11);
                a1Var.j1(0L, true, new e02(uc1Var, b2));
                a1Var.show();
                break;
            case 7:
                ((eeb) obj).B();
                break;
            case 8:
                ((ic7) obj).run();
                break;
            case 9:
                ((ti1) obj).I0();
                break;
            case 10:
                wu1 wu1Var = ((dr1) obj).b;
                wu1Var.n0.p();
                l51 l51Var = wu1Var.c2;
                if (l51Var != null) {
                    l51Var.U0(0, null);
                }
                wu1Var.xa();
                break;
            case 11:
                wu1 wu1Var2 = ((iu1) obj).a;
                fo5Var = ((e) wu1Var2).parentLayout;
                if (fo5Var != null) {
                    fo5Var2 = ((e) wu1Var2).parentLayout;
                    ((ActionBarLayout) fo5Var2).p();
                    break;
                }
                break;
            case 12:
                float f = ChatActivityEnterView.s9;
                ((cw1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 13:
                ((x42) obj).N.V(null, null);
                break;
            case 14:
                b82 b82Var = (b82) obj;
                b82Var.W(true, 0, 0, 0L, false);
                w97 w97Var = b82Var.o0;
                if (w97Var != null) {
                    w97Var.f(true);
                    b82Var.o0 = null;
                    break;
                }
                break;
            case 15:
                la2 la2Var = (la2) obj;
                la2Var.w.setProgress(0.0f);
                la2Var.w.d();
                break;
            case 16:
                ((be2) obj).e.v0(true);
                break;
            case 17:
                gj2 gj2Var = (gj2) obj;
                if (!gj2Var.t1) {
                    int i = gj2Var.s1;
                    if (i != gj2Var.r1) {
                        gj2Var.t1 = true;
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
                        vg1 vg1Var = (vg1) gj2Var.u1.b;
                        gg7 messagesController = vg1Var.getMessagesController();
                        iqb iqbVar = vg1Var.f;
                        messagesController.a5(b3, -iqbVar.id);
                        lqb P0 = vg1Var.getMessagesController().P0(iqbVar.id);
                        if (P0 != null) {
                            vg1Var.x.k(-iqbVar.id, i3, null, Integer.valueOf(P0.ttl_period), null, null);
                        }
                    }
                    if (!gj2Var.t1) {
                        gj2Var.dismiss();
                        break;
                    } else {
                        pm.i3(new p92(gj2Var, (byte) 9), 200L);
                        break;
                    }
                }
                break;
            case 18:
                ((cn2) obj).dismiss();
                break;
            case 19:
                go2 go2Var = (go2) obj;
                iqb iqbVar2 = go2Var.M;
                if (iqbVar2 != null && !iqbVar2.title.equals(((yc) go2Var.r.b).getText().toString())) {
                    go2Var.getMessagesController().A(go2Var.M.id, ((yc) go2Var.r.b).getText().toString(), new bo2(go2Var, b4));
                }
                iqb iqbVar3 = go2Var.M;
                if (iqbVar3 != null && go2Var.n != go2Var.h) {
                    if (iqbVar3.default_banned_rights == null) {
                        iqbVar3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    go2Var.M.default_banned_rights.manage_linked_peers = !go2Var.n;
                    go2Var.getMessagesController().Z4(go2Var.c, go2Var.M.default_banned_rights, false, go2Var);
                }
                go2Var.finishFragment();
                break;
            case 20:
                ((ho2) obj).dismiss();
                break;
            case 21:
                ((zo2) obj).n.m1.C(0);
                break;
            case 22:
                fp2 fp2Var = ((ap2) obj).r;
                if (!gd2.w(27, fp2Var.o1)) {
                    fp2Var.dismiss();
                    break;
                } else {
                    k61 k61Var = fp2Var.q1;
                    if (!k61Var.U) {
                        k61Var.setLoading(true);
                        gg7 w1 = gg7.w1(fp2Var.a);
                        uo2 uo2Var = new uo2(fp2Var, b2);
                        p2e p2eVar = new p2e();
                        p2eVar.for_community_peer = true;
                        w1.getConnectionsManager().sendRequestTyped(p2eVar, new mc(b3), new ye2((Object) w1, (Object) uo2Var, (byte) 29));
                        break;
                    }
                }
                break;
            case 23:
                ((ContactsActivity) obj).s0();
                break;
            case 24:
                ((y03) obj).run();
                break;
            case 25:
                li9 li9Var = (li9) obj;
                ncb ncbVar = (ncb) li9Var.b;
                g23[] g23VarArr = (g23[]) li9Var.c;
                ncbVar.d0.z1 = true;
                g23VarArr[0].dismiss();
                ncbVar.h(true);
                break;
            case 26:
                n53 n53Var = (n53) obj;
                if (n53Var.k) {
                    n53Var.d();
                    break;
                }
                break;
            case 27:
                ((vre[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 28:
                ((sy0) ((jt2) obj).b).z0.run();
                break;
            default:
                loa.s(3, (e) obj);
                break;
        }
    }

    public /* synthetic */ d81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
