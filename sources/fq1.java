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
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fq1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0197  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        ai4 ai4Var;
        ug7 ug7Var;
        ph4 ph4Var;
        ph4 ph4Var2;
        zw1 zw1Var;
        ld ldVar;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((c8) obj).performClick();
                break;
            case 1:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference.get() != null) {
                    ((Runnable) atomicReference.getAndSet(null)).run();
                    break;
                }
                break;
            case 2:
                ((o) obj).a(Boolean.FALSE, null);
                break;
            case 3:
                gs1 gs1Var = (gs1) obj;
                i = ((e) ((zw1) gs1Var.d)).currentAccount;
                v18.f(i).j(gs1Var.b);
                break;
            case 4:
                hs1 hs1Var = (hs1) obj;
                i2 = ((e) hs1Var.d).currentAccount;
                v18.f(i2).j(hs1Var.a);
                break;
            case 5:
                ((xs1) obj).K3.M4();
                break;
            case 6:
                ((at1) obj).T.G0.J(false);
                break;
            case 7:
                Bundle bundle = new Bundle();
                iv1 iv1Var = ((bv1) obj).c.a;
                i3 = ((e) iv1Var.U).currentAccount;
                bundle.putLong("user_id", ztc.h(i3).n);
                iv1Var.U.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 8:
                ((kv1) obj).b.H7(true);
                break;
            case 9:
                ((fs1) obj).c(false);
                break;
            case 10:
                zw1 zw1Var2 = ((kw1) obj).h;
                zw1Var2.getNotificationCenter().j(zw1Var2.oa);
                break;
            case 11:
                zw1 zw1Var3 = ((qw1) obj).b;
                zw1Var3.n0.getSearchField().requestFocus();
                cm.H3(zw1Var3.n0.getSearchField());
                if (zw1Var3.Va > 0) {
                    ko1 ko1Var = new ko1(zw1Var3, (byte) 29);
                    zw1Var3.Wa = ko1Var;
                    cm.g3(ko1Var, 200L);
                    break;
                }
                break;
            case 12:
                float f = ChatActivityEnterView.j9;
                ((ey1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 13:
                ((Dialog) obj).dismiss();
                break;
            case 14:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((b02) obj).c;
                float f2 = ChatActivityEnterView.j9;
                chatActivityEnterView.g2(true);
                break;
            case 15:
                ChatActivityEnterView chatActivityEnterView2 = ((c02) obj).f;
                float f3 = ChatActivityEnterView.j9;
                chatActivityEnterView2.h2();
                break;
            case 16:
                cm.E2((t8d) obj);
                break;
            case 17:
                ((c12) obj).E0();
                break;
            case 18:
                ((r12) obj).s = null;
                break;
            case 19:
                b22 b22Var = (b22) obj;
                b22Var.L = false;
                boolean e = qh4.e(b22Var.r);
                if (e && (((ldVar = (zw1Var = b22Var.r).c4) == null || ldVar.getVisibility() != 0 || zw1Var.c4.getAlpha() < 0.5f) && qh4.d(b22Var.I))) {
                    zw1 zw1Var4 = b22Var.r;
                    if (!zw1Var4.Ib || !zw1Var4.Jb) {
                        z = true;
                        MediaController x = MediaController.x();
                        ai4Var = b22Var.h;
                        if (ai4Var.b == null) {
                            b22Var.s = null;
                        }
                        ug7Var = b22Var.s;
                        if (ug7Var != null ? !(!PhotoViewer.C0() || !PhotoViewer.q0().V0()) : !(!x.H(ug7Var) || x.G())) {
                            z2 = true;
                        }
                        ai4Var.c(e, e, z2, qh4.l(b22Var.r));
                        b22Var.e();
                        ph4Var = b22Var.J;
                        if (ph4Var != null) {
                            ph4Var.a.b(z);
                            b22Var.J.a.c();
                        }
                        if (!b22Var.x || b22Var.e.size() > 0 || b22Var.h.b != null || ((ph4Var2 = b22Var.J) != null && !ph4Var2.a.c.isEmpty())) {
                            b22Var.h(z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController x2 = MediaController.x();
                ai4Var = b22Var.h;
                if (ai4Var.b == null) {
                }
                ug7Var = b22Var.s;
                if (ug7Var != null) {
                    ai4Var.c(e, e, z2, qh4.l(b22Var.r));
                    b22Var.e();
                    ph4Var = b22Var.J;
                    if (ph4Var != null) {
                    }
                    if (!b22Var.x) {
                    }
                    b22Var.h(z ? 100L : 400L);
                } else {
                    ai4Var.c(e, e, z2, qh4.l(b22Var.r));
                    b22Var.e();
                    ph4Var = b22Var.J;
                    if (ph4Var != null) {
                    }
                    if (!b22Var.x) {
                    }
                    b22Var.h(z ? 100L : 400L);
                }
                break;
            case 20:
                ((m32) obj).e0.H2.f();
                break;
            case 21:
                w42 w42Var = (w42) obj;
                w42Var.U = w42Var.r;
                break;
            case 22:
                j62 j62Var = (j62) ((vk) obj).b;
                try {
                    File file = j62Var.g0;
                    if (file == null) {
                        j62Var.g0();
                    } else {
                        j62Var.f0(file);
                    }
                    j62Var.n0();
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 23:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((d82) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.O0(-1, true);
                break;
            case 24:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((b82) obj).c;
                l82 l82Var = chatAttachAlertPhotoLayout2.h0;
                if (l82Var != null && !chatAttachAlertPhotoLayout2.d.Q) {
                    l82Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 25:
                y82 y82Var = (y82) obj;
                d42 d42Var = y82Var.d;
                if (y82Var.i0) {
                    r32 r32Var = d42Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = d42Var.s1;
                    if (r32Var == y82Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.A1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(on6.M0(2131753742, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            case 26:
                y92 y92Var = (y92) obj;
                y92Var.B1 = -1;
                y92Var.z1 = null;
                break;
            case 27:
                ic2 ic2Var = ((ec2) obj).a;
                ic2Var.e.setImageDrawable(ic2Var.r);
                ic2Var.f0.o(R.drawable.msg_addphoto, on6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = ic2Var.G0;
                if (user != null) {
                    user.photo = null;
                    ic2Var.getMessagesController().j4(ic2Var.G0, true, false);
                }
                ic2Var.S0 = true;
                if (ic2Var.V0 == null) {
                    ic2Var.V0 = new bi9(R.raw.camera_outline, cm.M(50.0f), cm.M(50.0f), false, null);
                }
                ic2Var.f0.e.setTranslationX(-cm.M(8.0f));
                ic2Var.f0.e.setAnimation(ic2Var.V0);
                break;
            case 28:
                ve2 ve2Var = ((jf2) obj).e;
                if (ve2Var != null) {
                    ve2Var.k();
                    break;
                }
                break;
            default:
                ((tf2) obj).q();
                break;
        }
    }
}
