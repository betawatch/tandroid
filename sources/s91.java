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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s91 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s91(p63 p63Var, qt9 qt9Var, y71 y71Var) {
        this.a = (byte) 25;
        this.b = qt9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        ww5 ww5Var;
        ww5 ww5Var2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        byte b4 = 0;
        byte b5 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                w91 w91Var = (w91) ((u91) obj).f;
                w91Var.P = !w91Var.P;
                w91Var.I0(true);
                w91Var.G0();
                break;
            case 1:
                ka1 ka1Var = (ka1) obj;
                switch (ka1Var.f) {
                    case 0:
                        ((la1) ka1Var.h).r.J.f(null, (z91) ka1Var.getTag(), true);
                        break;
                    default:
                        ((qa1) ka1Var.h).n.J.f(null, (z91) ka1Var.getTag(), true);
                        break;
                }
            case 2:
                ((bs7) obj).run();
                break;
            case 3:
                ti9 ti9Var = (ti9) ((dr0) obj).e;
                if (!ti9Var.b()) {
                    ti9Var.setProgress(0.0f);
                    ti9Var.d();
                    break;
                }
                break;
            case 4:
                id1 id1Var = (id1) obj;
                CameraView cameraView = id1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) id1Var.w.getBackground();
                    AnimatorSet animatorSet = id1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        id1Var.x = null;
                    }
                    id1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, sp.e, id1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new bd1(id1Var, b5));
                    id1Var.x.playTogether(ofInt);
                    id1Var.x.setDuration(200L);
                    id1Var.x.setInterpolator(c93.f);
                    id1Var.x.addListener(new k01(id1Var, b3));
                    id1Var.x.start();
                    Object tag = id1Var.w.getTag();
                    ImageView imageView = id1Var.w;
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
                me1 me1Var = (me1) obj;
                ge1 ge1Var = me1Var.f;
                ge1Var.l();
                ge1Var.m(true);
                ee1 ee1Var = me1Var.g0;
                an.r(ee1Var);
                ee1Var.run();
                break;
            case 6:
                qe1 qe1Var = (qe1) obj;
                wp7.g1().edit().putInt("aihintshown", 3).apply();
                a1 a1Var = new a1(qe1Var.getContext(), new ta3());
                a1Var.l1(qe1Var.f.getText());
                a1Var.d2 = new xi2(qe1Var, (byte) 11);
                a1Var.j1(0L, true, new b32(qe1Var, b2));
                a1Var.show();
                break;
            case 7:
                ((dub) obj).B();
                break;
            case 8:
                ((ol7) obj).run();
                break;
            case 9:
                ((tk1) obj).I0();
                break;
            case 10:
                qx1 qx1Var = ((ht1) obj).b;
                qx1Var.n0.p();
                y61 y61Var = qx1Var.c2;
                if (y61Var != null) {
                    y61Var.U0(0, null);
                }
                qx1Var.xa();
                break;
            case 11:
                qx1 qx1Var2 = ((ax1) obj).a;
                ww5Var = ((e) qx1Var2).parentLayout;
                if (ww5Var != null) {
                    ww5Var2 = ((e) qx1Var2).parentLayout;
                    ((ActionBarLayout) ww5Var2).p();
                    break;
                }
                break;
            case 12:
                float f = ChatActivityEnterView.s9;
                ((xy1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 13:
                ((z72) obj).N.U(null, null);
                break;
            case 14:
                hb2 hb2Var = (hb2) obj;
                hb2Var.W(true, 0, 0, 0L, false);
                hj7 hj7Var = hb2Var.o0;
                if (hj7Var != null) {
                    hj7Var.f(true);
                    hb2Var.o0 = null;
                    break;
                }
                break;
            case 15:
                ud2 ud2Var = (ud2) obj;
                ud2Var.w.setProgress(0.0f);
                ud2Var.w.d();
                break;
            case 16:
                ((sh2) obj).e.w0(true);
                break;
            case 17:
                gn2 gn2Var = (gn2) obj;
                if (!gn2Var.t1) {
                    int i = gn2Var.s1;
                    if (i != gn2Var.r1) {
                        gn2Var.t1 = true;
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
                        ti1 ti1Var = gn2Var.u1.a;
                        wp7 messagesController = ti1Var.getMessagesController();
                        TLRPC.Chat chat = ti1Var.f;
                        messagesController.c5(b4, -chat.id);
                        TLRPC.ChatFull P0 = ti1Var.getMessagesController().P0(chat.id);
                        if (P0 != null) {
                            ti1Var.x.k(-chat.id, i3, null, Integer.valueOf(P0.ttl_period), null, null);
                        }
                    }
                    if (!gn2Var.t1) {
                        gn2Var.dismiss();
                        break;
                    } else {
                        an.i3(new wc2(gn2Var, (byte) 9), 200L);
                        break;
                    }
                }
                break;
            case 18:
                ((dr2) obj).dismiss();
                break;
            case 19:
                hs2 hs2Var = (hs2) obj;
                TLRPC.Chat chat2 = hs2Var.M;
                if (chat2 != null && !chat2.title.equals(((ad) hs2Var.r.b).getText().toString())) {
                    hs2Var.getMessagesController().A(hs2Var.M.id, ((ad) hs2Var.r.b).getText().toString(), new cs2(hs2Var, b5));
                }
                TLRPC.Chat chat3 = hs2Var.M;
                if (chat3 != null && hs2Var.n != hs2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    hs2Var.M.default_banned_rights.manage_linked_peers = !hs2Var.n;
                    hs2Var.getMessagesController().b5(hs2Var.c, hs2Var.M.default_banned_rights, false, hs2Var);
                }
                hs2Var.finishFragment();
                break;
            case 20:
                ((is2) obj).dismiss();
                break;
            case 21:
                ((bt2) obj).n.m1.E(0);
                break;
            case 22:
                ht2 ht2Var = ((ct2) obj).r;
                if (!xg2.w(27, ht2Var.o1)) {
                    ht2Var.dismiss();
                    break;
                } else {
                    y71 y71Var = ht2Var.q1;
                    if (!y71Var.U) {
                        y71Var.setLoading(true);
                        wp7 w1 = wp7.w1(ht2Var.a);
                        ws2 ws2Var = new ws2(ht2Var, b2);
                        hxc hxcVar = new hxc();
                        hxcVar.for_community_peer = true;
                        w1.getConnectionsManager().sendRequestTyped(hxcVar, new oc(b4), new ui2((Object) w1, (Object) ws2Var, (byte) 29));
                        break;
                    }
                }
                break;
            case 23:
                ((ContactsActivity) obj).t0();
                break;
            case 24:
                ((g53) obj).run();
                break;
            case 25:
                qt9 qt9Var = (qt9) obj;
                lsb lsbVar = (lsb) qt9Var.b;
                p63[] p63VarArr = (p63[]) qt9Var.c;
                lsbVar.d0.z1 = true;
                p63VarArr[0].dismiss();
                lsbVar.h(true);
                break;
            case 26:
                w93 w93Var = (w93) obj;
                if (w93Var.k) {
                    w93Var.d();
                    break;
                }
                break;
            case 27:
                ((cnd[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 28:
                ((d01) ((xef) obj).b).z0.run();
                break;
            default:
                uwb.s(3, (e) obj);
                break;
        }
    }

    public /* synthetic */ s91(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
