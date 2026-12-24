// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.camera.CameraSessionWrapper;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.ContactsActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u81 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u81(n43 n43Var, co9 co9Var, l61 l61Var) {
        this.a = (byte) 24;
        this.b = co9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CameraSessionWrapper cameraSession;
        tr5 tr5Var;
        tr5 tr5Var2;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                x81 x81Var = (x81) obj;
                switch (x81Var.f) {
                    case 0:
                        ((y81) x81Var.h).r.G.d(null, (l81) x81Var.getTag(), true);
                        break;
                    default:
                        ((d91) x81Var.h).n.G.d(null, (l81) x81Var.getTag(), true);
                        break;
                }
            case 1:
                ((um7) obj).run();
                break;
            case 2:
                fd9 fd9Var = (fd9) ((qp0) obj).e;
                if (!fd9Var.b()) {
                    fd9Var.setProgress(0.0f);
                    fd9Var.d();
                    break;
                }
                break;
            case 3:
                wb1 wb1Var = (wb1) obj;
                CameraView cameraView = wb1Var.d;
                if (cameraView != null && (cameraSession = cameraView.getCameraSession()) != null) {
                    ShapeDrawable shapeDrawable = (ShapeDrawable) wb1Var.w.getBackground();
                    AnimatorSet animatorSet = wb1Var.x;
                    if (animatorSet != null) {
                        animatorSet.cancel();
                        wb1Var.x = null;
                    }
                    wb1Var.x = new AnimatorSet();
                    ObjectAnimator ofInt = ObjectAnimator.ofInt(shapeDrawable, to.e, wb1Var.w.getTag() == null ? 68 : 34);
                    ofInt.addUpdateListener(new pb1(wb1Var, b4));
                    wb1Var.x.playTogether(ofInt);
                    wb1Var.x.setDuration(200L);
                    wb1Var.x.setInterpolator(a73.f);
                    wb1Var.x.addListener(new l91(wb1Var, b4));
                    wb1Var.x.start();
                    Object tag = wb1Var.w.getTag();
                    ImageView imageView = wb1Var.w;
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
                ad1 ad1Var = (ad1) obj;
                uc1 uc1Var = ad1Var.f;
                uc1Var.l();
                uc1Var.m(true);
                sc1 sc1Var = ad1Var.d0;
                bm.r(sc1Var);
                sc1Var.run();
                break;
            case 5:
                ed1 ed1Var = (ed1) obj;
                pk7.e1().edit().putInt("aihintshown", 3).apply();
                b1 b1Var = new b1(ed1Var.getContext(), new n83());
                b1Var.l1(ed1Var.f.getText());
                b1Var.a2 = new ah2(ed1Var, (byte) 12);
                b1Var.j1(0L, true, new d12(ed1Var, b2));
                b1Var.show();
                break;
            case 6:
                ((onb) obj).B();
                break;
            case 7:
                ((og7) obj).run();
                break;
            case 8:
                ((fj1) obj).B0();
                break;
            case 9:
                zv1 zv1Var = ((qr1) obj).b;
                zv1Var.k0.p();
                l51 l51Var = zv1Var.Z1;
                if (l51Var != null) {
                    l51Var.U0(0, null);
                }
                zv1Var.la();
                break;
            case 10:
                zv1 zv1Var2 = ((jv1) obj).a;
                tr5Var = ((e) zv1Var2).parentLayout;
                if (tr5Var != null) {
                    tr5Var2 = ((e) zv1Var2).parentLayout;
                    ((ActionBarLayout) tr5Var2).o();
                    break;
                }
                break;
            case 11:
                int i = ChatActivityEnterView.V7;
                ((cx1) obj).a(Boolean.TRUE, 0, 0);
                break;
            case 12:
                ((c62) obj).K.U(null, null);
                break;
            case 13:
                l92 l92Var = (l92) obj;
                l92Var.W(true, 0, 0, 0L, false);
                fe7 fe7Var = l92Var.l0;
                if (fe7Var != null) {
                    fe7Var.f(true);
                    l92Var.l0 = null;
                    break;
                }
                break;
            case 14:
                yb2 yb2Var = (yb2) obj;
                yb2Var.w.setProgress(0.0f);
                yb2Var.w.d();
                break;
            case 15:
                ((wf2) obj).e.p0(true);
                break;
            case 16:
                jl2 jl2Var = (jl2) obj;
                if (!jl2Var.q1) {
                    int i2 = jl2Var.p1;
                    if (i2 != jl2Var.o1) {
                        jl2Var.q1 = true;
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
                        fh1 fh1Var = jl2Var.r1.a;
                        pk7 messagesController = fh1Var.getMessagesController();
                        TLRPC.Chat chat = fh1Var.f;
                        messagesController.Y4(b3, -chat.id);
                        TLRPC.ChatFull N0 = fh1Var.getMessagesController().N0(chat.id);
                        if (N0 != null) {
                            fh1Var.x.k(-chat.id, i4, null, Integer.valueOf(N0.ttl_period), null, null);
                        }
                    }
                    if (!jl2Var.q1) {
                        jl2Var.dismiss();
                        break;
                    } else {
                        bm.h3(new pe2(jl2Var, (byte) 7), 200L);
                        break;
                    }
                }
                break;
            case 17:
                ((dp2) obj).dismiss();
                break;
            case 18:
                gq2 gq2Var = (gq2) obj;
                TLRPC.Chat chat2 = gq2Var.J;
                if (chat2 != null && !chat2.title.equals(((cu0) gq2Var.r.b).getText().toString())) {
                    gq2Var.getMessagesController().A(gq2Var.J.id, ((cu0) gq2Var.r.b).getText().toString(), new bq2(gq2Var, b4));
                }
                TLRPC.Chat chat3 = gq2Var.J;
                if (chat3 != null && gq2Var.n != gq2Var.h) {
                    if (chat3.default_banned_rights == null) {
                        chat3.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    gq2Var.J.default_banned_rights.manage_linked_peers = !gq2Var.n;
                    gq2Var.getMessagesController().X4(gq2Var.c, gq2Var.J.default_banned_rights, false, gq2Var);
                }
                gq2Var.finishFragment();
                break;
            case 19:
                ((hq2) obj).dismiss();
                break;
            case 20:
                ((ar2) obj).n.j1.E(0);
                break;
            case 21:
                gr2 gr2Var = ((br2) obj).r;
                byte b5 = 27;
                if (!bf2.w(27, gr2Var.l1)) {
                    gr2Var.dismiss();
                    break;
                } else {
                    l61 l61Var = gr2Var.n1;
                    if (!l61Var.R) {
                        l61Var.setLoading(true);
                        pk7 u1 = pk7.u1(gr2Var.a);
                        uq2 uq2Var = new uq2(gr2Var, b2);
                        TLMethod_channels_getAdminedPublicChannels tLMethod_channels_getAdminedPublicChannels = new TLMethod_channels_getAdminedPublicChannels();
                        tLMethod_channels_getAdminedPublicChannels.for_community_peer = true;
                        u1.getConnectionsManager().sendRequestTyped(tLMethod_channels_getAdminedPublicChannels, new tc(b3), new xg2(u1, uq2Var, b5));
                        break;
                    }
                }
                break;
            case 22:
                ((ContactsActivity) obj).l0();
                break;
            case 23:
                ((f33) obj).run();
                break;
            case 24:
                co9 co9Var = (co9) obj;
                vlb vlbVar = (vlb) co9Var.b;
                n43[] n43VarArr = (n43[]) co9Var.c;
                vlbVar.a0.w1 = true;
                n43VarArr[0].dismiss();
                vlbVar.h(true);
                break;
            case 25:
                u73 u73Var = (u73) obj;
                if (u73Var.k) {
                    u73Var.d();
                    break;
                }
                break;
            case 26:
                ((kxb[]) obj)[0].setChecked(!r0.e.h);
                break;
            case 27:
                ((ry0) ((mnd) obj).b).w0.run();
                break;
            case 28:
                nu9.o(3, (e) obj);
                break;
            default:
                ((eh3) obj).Z0(true);
                break;
        }
    }

    public /* synthetic */ u81(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
