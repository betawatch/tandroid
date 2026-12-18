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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o91(v53 v53Var, tv9 tv9Var, f71 f71Var) {
        this.a = (byte) 24;
        this.b = tv9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        aw5 aw5Var;
        aw5 aw5Var2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                r91 r91Var = (r91) obj;
                switch (r91Var.f) {
                    case 0:
                        ((s91) r91Var.h).r.J.e(null, (f91) r91Var.getTag(), true);
                        break;
                    default:
                        ((x91) r91Var.h).n.J.e(null, (f91) r91Var.getTag(), true);
                        break;
                }
            case 1:
                ((ir7) obj).run();
                break;
            case 2:
                ei9 ei9Var = (ei9) ((iq0) obj).e;
                if (!ei9Var.b()) {
                    ei9Var.setProgress(0.0f);
                    ei9Var.d();
                    break;
                }
                break;
            case 3:
                qc1 qc1Var = (qc1) obj;
                CameraView cameraView = qc1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) qc1Var.w.getBackground();
                    AnimatorSet animatorSet = qc1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        qc1Var.x = null;
                    }
                    qc1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, uo.e, qc1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new jc1(qc1Var, b4));
                    qc1Var.x.playTogether(ofInt);
                    qc1Var.x.setDuration(200L);
                    qc1Var.x.setInterpolator(i83.f);
                    qc1Var.x.addListener(new fa1(qc1Var, b4));
                    qc1Var.x.start();
                    Object tag = qc1Var.w.getTag();
                    ImageView imageView = qc1Var.w;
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
            case 4:
                ud1 ud1Var = (ud1) obj;
                od1 od1Var = ud1Var.f;
                od1Var.l();
                od1Var.m(true);
                md1 md1Var = ud1Var.g0;
                cm.r(md1Var);
                md1Var.run();
                break;
            case 5:
                yd1 yd1Var = (yd1) obj;
                ep7.e1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(yd1Var.getContext(), new y93());
                a1Var.k1(yd1Var.f.getText());
                a1Var.d2 = new di2(yd1Var, (byte) 11);
                a1Var.i1(0L, true, new m22(yd1Var, b2));
                a1Var.show();
                break;
            case 6:
                ((htb) obj).B();
                break;
            case 7:
                ((tl7) obj).run();
                break;
            case 8:
                ((ck1) obj).I0();
                break;
            case 9:
                zw1 zw1Var = ((qs1) obj).b;
                zw1Var.m0.p();
                f61 f61Var = zw1Var.b2;
                if (f61Var != null) {
                    f61Var.U0(0, null);
                }
                zw1Var.qa();
                break;
            case 10:
                zw1 zw1Var2 = ((jw1) obj).a;
                aw5Var = ((e) zw1Var2).parentLayout;
                if (aw5Var != null) {
                    aw5Var2 = ((e) zw1Var2).parentLayout;
                    ((ActionBarLayout) aw5Var2).o();
                    break;
                }
                break;
            case 11:
                float f = ChatActivityEnterView.j9;
                ((ey1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 12:
                ((k72) obj).N.U(null, null);
                break;
            case 13:
                ta2 ta2Var = (ta2) obj;
                ta2Var.W(true, 0, 0, 0L, false);
                ui7 ui7Var = ta2Var.o0;
                if (ui7Var != null) {
                    ui7Var.f(true);
                    ta2Var.o0 = null;
                    break;
                }
                break;
            case 14:
                cd2 cd2Var = (cd2) obj;
                cd2Var.w.setProgress(0.0f);
                cd2Var.w.d();
                break;
            case 15:
                ((zg2) obj).e.v0(true);
                break;
            case 16:
                mm2 mm2Var = (mm2) obj;
                if (!mm2Var.t1) {
                    int i = mm2Var.s1;
                    if (i != mm2Var.r1) {
                        mm2Var.t1 = true;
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
                        ci1 ci1Var = mm2Var.u1.a;
                        ep7 messagesController = ci1Var.getMessagesController();
                        TLRPC.Chat chat = ci1Var.f;
                        messagesController.W4(b3, -chat.id);
                        TLRPC.ChatFull N0 = ci1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            ci1Var.x.k(-chat.id, i3, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (!mm2Var.t1) {
                        mm2Var.dismiss();
                        break;
                    } else {
                        cm.g3(new og2(mm2Var, (byte) 6), 200L);
                        break;
                    }
                }
                break;
            case 17:
                ((jq2) obj).dismiss();
                break;
            case 18:
                nr2 nr2Var = (nr2) obj;
                TLRPC.Chat chat2 = nr2Var.M;
                if (chat2 != null && !chat2.title.equals(((uu0) nr2Var.r.b).getText().toString())) {
                    nr2Var.getMessagesController().A(nr2Var.M.id, ((uu0) nr2Var.r.b).getText().toString(), new ir2(nr2Var, b4));
                }
                TLRPC.Chat chat3 = nr2Var.M;
                if (chat3 != null && nr2Var.n != nr2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    nr2Var.M.default_banned_rights.manage_linked_peers = !nr2Var.n;
                    nr2Var.getMessagesController().V4(nr2Var.c, nr2Var.M.default_banned_rights, false, nr2Var);
                }
                nr2Var.finishFragment();
                break;
            case 19:
                ((or2) obj).dismiss();
                break;
            case 20:
                ((hs2) obj).n.m1.E(0);
                break;
            case 21:
                ns2 ns2Var = ((is2) obj).r;
                byte b5 = 27;
                if (!dg2.w(27, ns2Var.o1)) {
                    ns2Var.dismiss();
                    break;
                } else {
                    f71 f71Var = ns2Var.q1;
                    if (!f71Var.U) {
                        f71Var.setLoading(true);
                        ep7 s1 = ep7.s1(ns2Var.a);
                        bs2 bs2Var = new bs2(ns2Var, b2);
                        TLRPC.TL_channels_getAdminedPublicChannels tL_channels_getAdminedPublicChannels = new TLRPC.TL_channels_getAdminedPublicChannels();
                        tL_channels_getAdminedPublicChannels.for_community_peer = true;
                        s1.getConnectionsManager().sendRequestTyped(tL_channels_getAdminedPublicChannels, new tc(b3), new ai2(s1, bs2Var, b5));
                        break;
                    }
                }
                break;
            case 22:
                ((ContactsActivity) obj).s0();
                break;
            case 23:
                ((n43) obj).run();
                break;
            case 24:
                tv9 tv9Var = (tv9) obj;
                prb prbVar = (prb) tv9Var.b;
                v53[] v53VarArr = (v53[]) tv9Var.c;
                prbVar.d0.z1 = true;
                v53VarArr[0].dismiss();
                prbVar.h(true);
                break;
            case 25:
                c93 c93Var = (c93) obj;
                if (c93Var.k) {
                    c93Var.d();
                    break;
                }
                break;
            case 26:
                ((f3c[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 27:
                ((jz0) ((sud) obj).b).z0.run();
                break;
            case 28:
                cyb.s(3, (e) obj);
                break;
            default:
                ((wj3) obj).Y0(true);
                break;
        }
    }

    public /* synthetic */ o91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
