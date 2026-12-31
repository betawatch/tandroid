// default package

import android.app.Dialog;
import android.os.Bundle;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.n;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ro1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ro1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x012f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        cd4 cd4Var;
        z77 z77Var;
        mo6 mo6Var;
        mo6 mo6Var2;
        wu1 wu1Var;
        ke keVar;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((se7) obj).a(Boolean.FALSE);
                break;
            case 1:
                ((a) obj).invalidate();
                break;
            case 2:
                ((c8) obj).performClick();
                break;
            case 3:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference.get() != null) {
                    ((Runnable) atomicReference.getAndSet(null)).run();
                    break;
                }
                break;
            case 4:
                ((p) obj).a(Boolean.FALSE, null);
                break;
            case 5:
                vq1 vq1Var = (vq1) obj;
                i = ((e) ((wu1) vq1Var.d)).currentAccount;
                ws7.f(i).j(vq1Var.b);
                break;
            case 6:
                wq1 wq1Var = (wq1) obj;
                i2 = ((e) wq1Var.d).currentAccount;
                ws7.f(i2).j(wq1Var.a);
                break;
            case 7:
                ((jr1) obj).J3.M4();
                break;
            case 8:
                ((mr1) obj).T.H0.J(false);
                break;
            case 9:
                Bundle bundle = new Bundle();
                nt1 nt1Var = ((gt1) obj).c.a;
                i3 = ((e) nt1Var.U).currentAccount;
                bundle.putLong("user_id", zhf.h(i3).n);
                nt1Var.U.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 10:
                ((pt1) obj).b.M7(true);
                break;
            case 11:
                ((uq1) obj).c(false);
                break;
            case 12:
                wu1 wu1Var2 = ((ju1) obj).h;
                wu1Var2.getNotificationCenter().j(wu1Var2.ra);
                break;
            case 13:
                wu1 wu1Var3 = ((pu1) obj).b;
                wu1Var3.o0.getSearchField().requestFocus();
                pm.J3(wu1Var3.o0.getSearchField());
                if (wu1Var3.Ya > 0) {
                    zn1 zn1Var = new zn1(wu1Var3, b2);
                    wu1Var3.Za = zn1Var;
                    pm.i3(zn1Var, 200L);
                    break;
                }
                break;
            case 14:
                float f = ChatActivityEnterView.s9;
                ((cw1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 15:
                ((Dialog) obj).dismiss();
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((xx1) obj).c;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.l2(true);
                break;
            case 17:
                ChatActivityEnterView chatActivityEnterView2 = ((yx1) obj).f;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView2.m2();
                break;
            case 18:
                pm.F2((wwf) obj);
                break;
            case 19:
                ((vy1) obj).x0();
                break;
            case 20:
                ((n) obj).invalidate();
                break;
            case 21:
                ((jz1) obj).s = null;
                break;
            case 22:
                tz1 tz1Var = (tz1) obj;
                tz1Var.L = false;
                boolean e = sc4.e(tz1Var.r);
                if (e && (((keVar = (wu1Var = tz1Var.r).d4) == null || keVar.getVisibility() != 0 || wu1Var.d4.getAlpha() < 0.5f) && sc4.d(tz1Var.I))) {
                    wu1 wu1Var4 = tz1Var.r;
                    if (!wu1Var4.Lb || !wu1Var4.Mb) {
                        z = true;
                        MediaController x = MediaController.x();
                        cd4Var = tz1Var.h;
                        if (cd4Var.b == null) {
                            tz1Var.s = null;
                        }
                        z77Var = tz1Var.s;
                        if (z77Var != null ? !PhotoViewer.B0() || !PhotoViewer.q0().W0() : !x.H(z77Var) || x.G()) {
                        }
                        cd4Var.c(e, e, z2, sc4.l(tz1Var.r));
                        tz1Var.e();
                        mo6Var = tz1Var.J;
                        if (mo6Var != null) {
                            ((ad4) mo6Var.c).b(z);
                            ((ad4) tz1Var.J.c).c();
                        }
                        if (!tz1Var.x || tz1Var.e.size() > 0 || tz1Var.h.b != null || ((mo6Var2 = tz1Var.J) != null && !((ad4) mo6Var2.c).c.isEmpty())) {
                            tz1Var.h(!z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController x2 = MediaController.x();
                cd4Var = tz1Var.h;
                if (cd4Var.b == null) {
                }
                z77Var = tz1Var.s;
                z2 = z77Var != null ? false : false;
                cd4Var.c(e, e, z2, sc4.l(tz1Var.r));
                tz1Var.e();
                mo6Var = tz1Var.J;
                if (mo6Var != null) {
                }
                if (!tz1Var.x) {
                }
                tz1Var.h(!z ? 100L : 400L);
                break;
            case 23:
                ((c12) obj).e0.H2.f();
                break;
            case 24:
                l22 l22Var = (l22) obj;
                l22Var.U = l22Var.r;
                break;
            case 25:
                y32 y32Var = (y32) ((il) obj).b;
                try {
                    File file = y32Var.g0;
                    if (file == null) {
                        y32Var.g0();
                    } else {
                        y32Var.f0(file);
                    }
                    y32Var.n0();
                    break;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 26:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((q52) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.O0(-1, true);
                break;
            case 27:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((o52) obj).c;
                x52 x52Var = chatAttachAlertPhotoLayout2.h0;
                if (x52Var != null && !chatAttachAlertPhotoLayout2.d.Q) {
                    x52Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 28:
                k62 k62Var = (k62) obj;
                s12 s12Var = k62Var.d;
                if (k62Var.i0) {
                    g12 g12Var = s12Var.K1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = s12Var.s1;
                    if (g12Var == k62Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.A1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(rf6.M0(2131753710, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            default:
                i72 i72Var = (i72) obj;
                i72Var.B1 = -1;
                i72Var.z1 = null;
                break;
        }
    }
}
