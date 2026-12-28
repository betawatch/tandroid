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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o81 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o81(t33 t33Var, jl9 jl9Var, v61 v61Var) {
        this.a = (byte) 25;
        this.b = jl9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        jr5 jr5Var;
        jr5 jr5Var2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                s81 s81Var = (s81) ((q81) obj).f;
                s81Var.P = !s81Var.P;
                s81Var.I0(true);
                s81Var.G0();
                break;
            case 1:
                g91 g91Var = (g91) obj;
                switch (g91Var.f) {
                    case 0:
                        ((h91) g91Var.h).r.J.a(null, (v81) g91Var.getTag(), true);
                        break;
                    default:
                        ((m91) g91Var.h).n.J.a(null, (v81) g91Var.getTag(), true);
                        break;
                }
            case 2:
                ((ll7) obj).run();
                break;
            case 3:
                sa9 sa9Var = (sa9) ((fq0) obj).e;
                if (!sa9Var.b()) {
                    sa9Var.setProgress(0.0f);
                    sa9Var.d();
                    break;
                }
                break;
            case 4:
                bc1 bc1Var = (bc1) obj;
                CameraView cameraView = bc1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) bc1Var.w.getBackground();
                    AnimatorSet animatorSet = bc1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        bc1Var.x = null;
                    }
                    bc1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, fp.e, bc1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new ub1(bc1Var, b4));
                    bc1Var.x.playTogether(ofInt);
                    bc1Var.x.setDuration(200L);
                    bc1Var.x.setInterpolator(h63.f);
                    bc1Var.x.addListener(new sz0(bc1Var, b2));
                    bc1Var.x.start();
                    Object tag = bc1Var.w.getTag();
                    ImageView imageView = bc1Var.w;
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
                ed1 ed1Var = (ed1) obj;
                zc1 zc1Var = ed1Var.f;
                zc1Var.l();
                zc1Var.m(true);
                xc1 xc1Var = ed1Var.g0;
                nm.r(xc1Var);
                xc1Var.run();
                break;
            case 6:
                id1 id1Var = (id1) obj;
                gj7.g1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(id1Var.getContext(), new x73());
                a1Var.l1(id1Var.f.getText());
                a1Var.d2 = new mg2(id1Var, (byte) 11);
                a1Var.j1(0L, true, new h12(id1Var, b2));
                a1Var.show();
                break;
            case 7:
                ((njb) obj).B();
                break;
            case 8:
                ((cf7) obj).run();
                break;
            case 9:
                ((jj1) obj).I0();
                break;
            case 10:
                yv1 yv1Var = ((vr1) obj).b;
                yv1Var.n0.p();
                w51 w51Var = yv1Var.c2;
                if (w51Var != null) {
                    w51Var.U0(0, null);
                }
                yv1Var.xa();
                break;
            case 11:
                yv1 yv1Var2 = ((kv1) obj).a;
                jr5Var = ((e) yv1Var2).parentLayout;
                if (jr5Var != null) {
                    jr5Var2 = ((e) yv1Var2).parentLayout;
                    ((ActionBarLayout) jr5Var2).p();
                    break;
                }
                break;
            case 12:
                float f = ChatActivityEnterView.s9;
                ((ex1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 13:
                ((a62) obj).N.U(null, null);
                break;
            case 14:
                h92 h92Var = (h92) obj;
                h92Var.W(true, 0, 0, 0L, false);
                vc7 vc7Var = h92Var.o0;
                if (vc7Var != null) {
                    vc7Var.f(true);
                    h92Var.o0 = null;
                    break;
                }
                break;
            case 15:
                sb2 sb2Var = (sb2) obj;
                sb2Var.w.setProgress(0.0f);
                sb2Var.w.d();
                break;
            case 16:
                ((kf2) obj).e.w0(true);
                break;
            case 17:
                rk2 rk2Var = (rk2) obj;
                if (!rk2Var.t1) {
                    int i = rk2Var.s1;
                    if (i != rk2Var.r1) {
                        rk2Var.t1 = true;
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
                        jh1 jh1Var = (jh1) rk2Var.u1.b;
                        gj7 messagesController = jh1Var.getMessagesController();
                        tub tubVar = jh1Var.f;
                        messagesController.c5(b3, -tubVar.id);
                        vub P0 = jh1Var.getMessagesController().P0(tubVar.id);
                        if (P0 != null) {
                            jh1Var.x.k(-tubVar.id, i3, null, Integer.valueOf(P0.ttl_period), null, null);
                        }
                    }
                    if (!rk2Var.t1) {
                        rk2Var.dismiss();
                        break;
                    } else {
                        nm.i3(new va2(rk2Var, (byte) 9), 200L);
                        break;
                    }
                }
                break;
            case 18:
                ((po2) obj).dismiss();
                break;
            case 19:
                tp2 tp2Var = (tp2) obj;
                tub tubVar2 = tp2Var.M;
                if (tubVar2 != null && !tubVar2.title.equals(((wc) tp2Var.r.b).getText().toString())) {
                    tp2Var.getMessagesController().A(tp2Var.M.id, ((wc) tp2Var.r.b).getText().toString(), new op2(tp2Var, b4));
                }
                tub tubVar3 = tp2Var.M;
                if (tubVar3 != null && tp2Var.n != tp2Var.h) {
                    if (tubVar3.default_banned_rights == null) {
                        tubVar3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    tp2Var.M.default_banned_rights.manage_linked_peers = !tp2Var.n;
                    tp2Var.getMessagesController().b5(tp2Var.c, tp2Var.M.default_banned_rights, false, tp2Var);
                }
                tp2Var.finishFragment();
                break;
            case 20:
                ((up2) obj).dismiss();
                break;
            case 21:
                ((nq2) obj).n.m1.E(0);
                break;
            case 22:
                tq2 tq2Var = ((oq2) obj).r;
                if (!pe2.w(27, tq2Var.o1)) {
                    tq2Var.dismiss();
                    break;
                } else {
                    v61 v61Var = tq2Var.q1;
                    if (!v61Var.U) {
                        v61Var.setLoading(true);
                        gj7 w1 = gj7.w1(tq2Var.a);
                        iq2 iq2Var = new iq2(tq2Var, b2);
                        sqd sqdVar = new sqd();
                        sqdVar.for_community_peer = true;
                        w1.getConnectionsManager().sendRequestTyped(sqdVar, new lc(b3), new jg2((Object) w1, (Object) iq2Var, (byte) 29));
                        break;
                    }
                }
                break;
            case 23:
                ((ContactsActivity) obj).t0();
                break;
            case 24:
                ((m23) obj).run();
                break;
            case 25:
                jl9 jl9Var = (jl9) obj;
                xhb xhbVar = (xhb) jl9Var.b;
                t33[] t33VarArr = (t33[]) jl9Var.c;
                xhbVar.d0.z1 = true;
                t33VarArr[0].dismiss();
                xhbVar.h(true);
                break;
            case 26:
                b73 b73Var = (b73) obj;
                if (b73Var.k) {
                    b73Var.d();
                    break;
                }
                break;
            case 27:
                ((xfe[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 28:
                ((dz0) ((i75) obj).b).z0.run();
                break;
            default:
                emb.t(3, (e) obj);
                break;
        }
    }

    public /* synthetic */ o81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
