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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t91(q63 q63Var, pu9 pu9Var, z71 z71Var) {
        this.a = (byte) 25;
        this.b = pu9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        yw5 yw5Var;
        yw5 yw5Var2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        byte b4 = 0;
        byte b5 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                x91 x91Var = (x91) ((v91) obj).f;
                x91Var.P = !x91Var.P;
                x91Var.I0(true);
                x91Var.G0();
                break;
            case 1:
                la1 la1Var = (la1) obj;
                switch (la1Var.f) {
                    case 0:
                        ((ma1) la1Var.h).r.J.f(null, (aa1) la1Var.getTag(), true);
                        break;
                    default:
                        ((ra1) la1Var.h).n.J.f(null, (aa1) la1Var.getTag(), true);
                        break;
                }
            case 2:
                ((ps7) obj).run();
                break;
            case 3:
                tj9 tj9Var = (tj9) ((dr0) obj).e;
                if (!tj9Var.b()) {
                    tj9Var.setProgress(0.0f);
                    tj9Var.d();
                    break;
                }
                break;
            case 4:
                jd1 jd1Var = (jd1) obj;
                CameraView cameraView = jd1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) jd1Var.w.getBackground();
                    AnimatorSet animatorSet = jd1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        jd1Var.x = null;
                    }
                    jd1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, sp.e, jd1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new cd1(jd1Var, b5));
                    jd1Var.x.playTogether(ofInt);
                    jd1Var.x.setDuration(200L);
                    jd1Var.x.setInterpolator(d93.f);
                    jd1Var.x.addListener(new k01(jd1Var, b3));
                    jd1Var.x.start();
                    Object tag = jd1Var.w.getTag();
                    ImageView imageView = jd1Var.w;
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
                ne1 ne1Var = (ne1) obj;
                he1 he1Var = ne1Var.f;
                he1Var.l();
                he1Var.m(true);
                fe1 fe1Var = ne1Var.g0;
                an.r(fe1Var);
                fe1Var.run();
                break;
            case 6:
                re1 re1Var = (re1) obj;
                kq7.g1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(re1Var.getContext(), new ua3());
                a1Var.l1(re1Var.f.getText());
                a1Var.d2 = new yi2(re1Var, (byte) 11);
                a1Var.j1(0L, true, new c32(re1Var, b2));
                a1Var.show();
                break;
            case 7:
                ((cvb) obj).B();
                break;
            case 8:
                ((dm7) obj).run();
                break;
            case 9:
                ((uk1) obj).I0();
                break;
            case 10:
                rx1 rx1Var = ((it1) obj).b;
                rx1Var.n0.p();
                z61 z61Var = rx1Var.c2;
                if (z61Var != null) {
                    z61Var.U0(0, null);
                }
                rx1Var.xa();
                break;
            case 11:
                rx1 rx1Var2 = ((bx1) obj).a;
                yw5Var = ((e) rx1Var2).parentLayout;
                if (yw5Var != null) {
                    yw5Var2 = ((e) rx1Var2).parentLayout;
                    ((ActionBarLayout) yw5Var2).p();
                    break;
                }
                break;
            case 12:
                float f = ChatActivityEnterView.s9;
                ((yy1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 13:
                ((a82) obj).N.U(null, null);
                break;
            case 14:
                ib2 ib2Var = (ib2) obj;
                ib2Var.W(true, 0, 0, 0L, false);
                vj7 vj7Var = ib2Var.o0;
                if (vj7Var != null) {
                    vj7Var.f(true);
                    ib2Var.o0 = null;
                    break;
                }
                break;
            case 15:
                vd2 vd2Var = (vd2) obj;
                vd2Var.w.setProgress(0.0f);
                vd2Var.w.d();
                break;
            case 16:
                ((th2) obj).e.w0(true);
                break;
            case 17:
                hn2 hn2Var = (hn2) obj;
                if (!hn2Var.t1) {
                    int i = hn2Var.s1;
                    if (i != hn2Var.r1) {
                        hn2Var.t1 = true;
                        int i2 = 70;
                        if (i == 3) {
                            b4 = 2678400;
                        } else if (i == 2) {
                            b4 = 604800;
                        } else if (i == 1) {
                            b4 = 86400;
                        } else {
                            i2 = 71;
                        }
                        int i3 = i2;
                        ui1 ui1Var = hn2Var.u1.a;
                        kq7 messagesController = ui1Var.getMessagesController();
                        TLRPC.Chat chat = ui1Var.f;
                        messagesController.c5(b4, -chat.id);
                        TLRPC.ChatFull P0 = ui1Var.getMessagesController().P0(chat.id);
                        if (P0 != null) {
                            ui1Var.x.k(-chat.id, i3, null, Integer.valueOf(P0.ttl_period), null, null);
                        }
                    }
                    if (!hn2Var.t1) {
                        hn2Var.dismiss();
                        break;
                    } else {
                        an.i3(new xc2(hn2Var, (byte) 9), 200L);
                        break;
                    }
                }
                break;
            case 18:
                ((er2) obj).dismiss();
                break;
            case 19:
                is2 is2Var = (is2) obj;
                TLRPC.Chat chat2 = is2Var.M;
                if (chat2 != null && !chat2.title.equals(((ad) is2Var.r.b).getText().toString())) {
                    is2Var.getMessagesController().A(is2Var.M.id, ((ad) is2Var.r.b).getText().toString(), new ds2(is2Var, b5));
                }
                TLRPC.Chat chat3 = is2Var.M;
                if (chat3 != null && is2Var.n != is2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    is2Var.M.default_banned_rights.manage_linked_peers = !is2Var.n;
                    is2Var.getMessagesController().b5(is2Var.c, is2Var.M.default_banned_rights, false, is2Var);
                }
                is2Var.finishFragment();
                break;
            case 20:
                ((js2) obj).dismiss();
                break;
            case 21:
                ((ct2) obj).n.m1.E(0);
                break;
            case 22:
                it2 it2Var = ((dt2) obj).r;
                if (!yg2.w(27, it2Var.o1)) {
                    it2Var.dismiss();
                    break;
                } else {
                    z71 z71Var = it2Var.q1;
                    if (!z71Var.U) {
                        z71Var.setLoading(true);
                        kq7 w1 = kq7.w1(it2Var.a);
                        xs2 xs2Var = new xs2(it2Var, b2);
                        pyc pycVar = new pyc();
                        pycVar.for_community_peer = true;
                        w1.getConnectionsManager().sendRequestTyped(pycVar, new oc(b4), new vi2((Object) w1, (Object) xs2Var, (byte) 29));
                        break;
                    }
                }
                break;
            case 23:
                ((ContactsActivity) obj).t0();
                break;
            case 24:
                ((h53) obj).run();
                break;
            case 25:
                pu9 pu9Var = (pu9) obj;
                ktb ktbVar = (ktb) pu9Var.b;
                q63[] q63VarArr = (q63[]) pu9Var.c;
                ktbVar.d0.z1 = true;
                q63VarArr[0].dismiss();
                ktbVar.h(true);
                break;
            case 26:
                x93 x93Var = (x93) obj;
                if (x93Var.k) {
                    x93Var.d();
                    break;
                }
                break;
            case 27:
                ((lod[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 28:
                ((d01) ((mgf) obj).b).z0.run();
                break;
            default:
                ayb.s(3, (e) obj);
                break;
        }
    }

    public /* synthetic */ t91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
