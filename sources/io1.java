// default package

import android.app.Dialog;
import android.os.Bundle;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.l;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class io1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ io1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        jb4 jb4Var;
        y57 y57Var;
        za4 za4Var;
        za4 za4Var2;
        cv1 cv1Var;
        yc ycVar;
        ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference.get() != null) {
                    ((Runnable) atomicReference.getAndSet(null)).run();
                    break;
                }
                break;
            case 1:
                ((p) obj).a(Boolean.FALSE, null);
                break;
            case 2:
                gq1 gq1Var = (gq1) obj;
                i = ((e) ((cv1) gq1Var.d)).currentAccount;
                ep7.f(i).j(gq1Var.b);
                break;
            case 3:
                hq1 hq1Var = (hq1) obj;
                i2 = ((e) ((cv1) hq1Var.e)).currentAccount;
                ep7.f(i2).j(hq1Var.c);
                break;
            case 4:
                ((yq1) obj).G3.F4();
                break;
            case 5:
                ((br1) obj).T.D0.J(false);
                break;
            case 6:
                Bundle bundle = new Bundle();
                lt1 lt1Var = ((ft1) obj).c.a;
                i3 = ((e) lt1Var.R).currentAccount;
                bundle.putLong("user_id", pdc.h(i3).n);
                lt1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 7:
                ((nt1) obj).b.D7(true);
                break;
            case 8:
                ((fq1) obj).c(false);
                break;
            case 9:
                cv1 cv1Var2 = ((nu1) obj).h;
                cv1Var2.getNotificationCenter().j(cv1Var2.ga);
                break;
            case 10:
                cv1 cv1Var3 = ((tu1) obj).b;
                cv1Var3.k0.getSearchField().requestFocus();
                gl.F3(cv1Var3.k0.getSearchField());
                if (cv1Var3.Na > 0) {
                    jm1 jm1Var = new jm1(cv1Var3, (byte) 27);
                    cv1Var3.Oa = jm1Var;
                    gl.e3(jm1Var, 200L);
                    break;
                }
                break;
            case 11:
                int i4 = ChatActivityEnterView.X7;
                ((ew1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 12:
                ((Dialog) obj).dismiss();
                break;
            case 13:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((zx1) obj).c;
                int i5 = ChatActivityEnterView.X7;
                chatActivityEnterView.e2(true);
                break;
            case 14:
                ChatActivityEnterView chatActivityEnterView2 = ((ay1) obj).f;
                int i6 = ChatActivityEnterView.X7;
                chatActivityEnterView2.f2();
                break;
            case 15:
                gl.C2((nqc) obj);
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.z().J()) {
                    ce7.e1().edit().putInt("voicepausehint", 3).apply();
                }
                if (chatActivityEnterView3.j5) {
                    chatActivityEnterView3.x4 = true;
                }
                MediaController.z().I0(chatActivityEnterView3.P);
                chatActivityEnterView3.O3.z0(0);
                ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView3.Z1;
                if (slideTextView != null) {
                    slideTextView.setEnabled(false);
                    break;
                }
                break;
            case 17:
                ((lz1) obj).s = null;
                break;
            case 18:
                vz1 vz1Var = (vz1) obj;
                vz1Var.I = false;
                boolean e = ab4.e(vz1Var.r);
                if (e && (((ycVar = (cv1Var = vz1Var.r).Z3) == null || ycVar.getVisibility() != 0 || cv1Var.Z3.getAlpha() < 0.5f) && ab4.d(vz1Var.F))) {
                    cv1 cv1Var4 = vz1Var.r;
                    if (!cv1Var4.vb || !cv1Var4.wb) {
                        z = true;
                        MediaController z3 = MediaController.z();
                        jb4Var = vz1Var.h;
                        if (jb4Var.b == null) {
                            vz1Var.s = null;
                        }
                        y57Var = vz1Var.s;
                        if (y57Var != null ? !(!PhotoViewer.C0() || !PhotoViewer.q0().V0()) : !(!z3.H(y57Var) || z3.G())) {
                            z2 = true;
                        }
                        jb4Var.c(e, e, z2, ab4.l(vz1Var.r));
                        vz1Var.e();
                        za4Var = vz1Var.G;
                        if (za4Var != null) {
                            za4Var.a.b(z);
                            vz1Var.G.a.c();
                        }
                        if (!vz1Var.x || vz1Var.e.size() > 0 || vz1Var.h.b != null || ((za4Var2 = vz1Var.G) != null && !za4Var2.a.c.isEmpty())) {
                            vz1Var.h(z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController z32 = MediaController.z();
                jb4Var = vz1Var.h;
                if (jb4Var.b == null) {
                }
                y57Var = vz1Var.s;
                if (y57Var != null) {
                    jb4Var.c(e, e, z2, ab4.l(vz1Var.r));
                    vz1Var.e();
                    za4Var = vz1Var.G;
                    if (za4Var != null) {
                    }
                    if (!vz1Var.x) {
                    }
                    vz1Var.h(z ? 100L : 400L);
                } else {
                    jb4Var.c(e, e, z2, ab4.l(vz1Var.r));
                    vz1Var.e();
                    za4Var = vz1Var.G;
                    if (za4Var != null) {
                    }
                    if (!vz1Var.x) {
                    }
                    vz1Var.h(z ? 100L : 400L);
                }
                break;
            case 19:
                ((f12) obj).l0.x3.f();
                break;
            case 20:
                n22 n22Var = (n22) obj;
                n22Var.R = n22Var.r;
                break;
            case 21:
                z32 z32Var = (z32) ((zj) obj).b;
                try {
                    File file = z32Var.P;
                    if (file == null) {
                        z32Var.S();
                    } else {
                        z32Var.R(file);
                    }
                    z32Var.Z();
                    break;
                } catch (Exception e2) {
                    yc4.g(e2, true);
                    return;
                }
            case 22:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((r52) obj).b;
                boolean z4 = ChatAttachAlertPhotoLayout.t1;
                chatAttachAlertPhotoLayout2.r0(-1, true);
                break;
            case 23:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = ((p52) obj).c;
                x52 x52Var = chatAttachAlertPhotoLayout3.Q;
                if (x52Var != null && !chatAttachAlertPhotoLayout3.b.J) {
                    x52Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 24:
                i62 i62Var = (i62) obj;
                s12 s12Var = i62Var.b;
                if (i62Var.R && (chatAttachAlertPhotoLayout = s12Var.d2) != null) {
                    chatAttachAlertPhotoLayout.d1.setIcon(R.drawable.ic_ab_back);
                    chatAttachAlertPhotoLayout.d1.setText(sc6.M0(2131753741, null));
                    chatAttachAlertPhotoLayout.d1.setRightIcon(0);
                    break;
                }
                break;
            case 25:
                g72 g72Var = (g72) obj;
                g72Var.m1 = -1;
                g72Var.l1 = null;
                break;
            case 26:
                m92 m92Var = ((j92) obj).a;
                m92Var.e.setImageDrawable(m92Var.r);
                m92Var.c0.o(R.drawable.msg_addphoto, sc6.M0(2131752169, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = m92Var.D0;
                if (user != null) {
                    user.photo = null;
                    m92Var.getMessagesController().i4(m92Var.D0, true, false);
                }
                m92Var.P0 = true;
                if (m92Var.S0 == null) {
                    m92Var.S0 = new j49(R.raw.camera_outline, gl.M(50.0f), gl.M(50.0f), false, null);
                }
                m92Var.c0.e.setTranslationX(-gl.M(8.0f));
                m92Var.c0.e.setAnimation(m92Var.S0);
                break;
            case 27:
                yb2 yb2Var = ((mc2) obj).e;
                if (yb2Var != null) {
                    yb2Var.i();
                    break;
                }
                break;
            case 28:
                ((vc2) obj).l();
                break;
            default:
                ((od2) obj).setVisibility(8);
                break;
        }
    }
}
