// default package

import android.app.Dialog;
import android.os.Bundle;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.l;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jp1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0194  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        wd4 wd4Var;
        ca7 ca7Var;
        md4 md4Var;
        md4 md4Var2;
        hw1 hw1Var;
        jd jdVar;
        byte b = this.a;
        boolean z2 = false;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((a) obj).invalidate();
                break;
            case 1:
                ((c8) obj).performClick();
                break;
            case 2:
                AtomicReference atomicReference = (AtomicReference) obj;
                if (atomicReference.get() != null) {
                    ((Runnable) atomicReference.getAndSet(null)).run();
                    break;
                }
                break;
            case 3:
                ((p) obj).a(Boolean.FALSE, null);
                break;
            case 4:
                or1 or1Var = (or1) obj;
                i = ((e) ((hw1) or1Var.d)).currentAccount;
                ru7.f(i).j(or1Var.b);
                break;
            case 5:
                pr1 pr1Var = (pr1) obj;
                i2 = ((e) ((hw1) pr1Var.e)).currentAccount;
                ru7.f(i2).j(pr1Var.c);
                break;
            case 6:
                ((fs1) obj).H3.H4();
                break;
            case 7:
                ((is1) obj).T.D0.J(false);
                break;
            case 8:
                Bundle bundle = new Bundle();
                qu1 qu1Var = ((ku1) obj).c.a;
                i3 = ((e) qu1Var.R).currentAccount;
                bundle.putLong("user_id", djc.h(i3).n);
                qu1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                ((su1) obj).b.E7(true);
                break;
            case 10:
                ((nr1) obj).c(false);
                break;
            case 11:
                hw1 hw1Var2 = ((sv1) obj).h;
                hw1Var2.getNotificationCenter().j(hw1Var2.la);
                break;
            case 12:
                hw1 hw1Var3 = ((yv1) obj).b;
                hw1Var3.k0.getSearchField().requestFocus();
                am.H3(hw1Var3.k0.getSearchField());
                if (hw1Var3.Sa > 0) {
                    pn1 pn1Var = new pn1(hw1Var3, (byte) 29);
                    hw1Var3.Ta = pn1Var;
                    am.g3(pn1Var, 200L);
                    break;
                }
                break;
            case 13:
                int i4 = ChatActivityEnterView.W7;
                ((ix1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 14:
                ((Dialog) obj).dismiss();
                break;
            case 15:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((dz1) obj).c;
                int i5 = ChatActivityEnterView.W7;
                chatActivityEnterView.d2(true);
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView2 = ((ez1) obj).f;
                int i6 = ChatActivityEnterView.W7;
                chatActivityEnterView2.e2();
                break;
            case 17:
                am.E2((ewc) obj);
                break;
            case 18:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.y().K()) {
                    li7.e1().edit().putInt("voicepausehint", 3).apply();
                }
                if (chatActivityEnterView3.j5) {
                    chatActivityEnterView3.x4 = true;
                }
                MediaController.y().C0(chatActivityEnterView3.P);
                chatActivityEnterView3.O3.D0(0);
                ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView3.Z1;
                if (slideTextView != null) {
                    slideTextView.setEnabled(false);
                    break;
                }
                break;
            case 19:
                ((p02) obj).s = null;
                break;
            case 20:
                z02 z02Var = (z02) obj;
                z02Var.I = false;
                boolean e = nd4.e(z02Var.r);
                if (e && (((jdVar = (hw1Var = z02Var.r).Z3) == null || jdVar.getVisibility() != 0 || hw1Var.Z3.getAlpha() < 0.5f) && nd4.d(z02Var.F))) {
                    hw1 hw1Var4 = z02Var.r;
                    if (!hw1Var4.Fb || !hw1Var4.Gb) {
                        z = true;
                        MediaController y = MediaController.y();
                        wd4Var = z02Var.h;
                        if (wd4Var.b == null) {
                            z02Var.s = null;
                        }
                        ca7Var = z02Var.s;
                        if (ca7Var != null ? !(!PhotoViewer.C0() || !PhotoViewer.r0().V0()) : !(!y.I(ca7Var) || y.H())) {
                            z2 = true;
                        }
                        wd4Var.c(e, e, z2, nd4.l(z02Var.r));
                        z02Var.e();
                        md4Var = z02Var.G;
                        if (md4Var != null) {
                            md4Var.a.b(z);
                            z02Var.G.a.c();
                        }
                        if (!z02Var.x || z02Var.e.size() > 0 || z02Var.h.b != null || ((md4Var2 = z02Var.G) != null && !md4Var2.a.c.isEmpty())) {
                            z02Var.h(z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController y2 = MediaController.y();
                wd4Var = z02Var.h;
                if (wd4Var.b == null) {
                }
                ca7Var = z02Var.s;
                if (ca7Var != null) {
                    wd4Var.c(e, e, z2, nd4.l(z02Var.r));
                    z02Var.e();
                    md4Var = z02Var.G;
                    if (md4Var != null) {
                    }
                    if (!z02Var.x) {
                    }
                    z02Var.h(z ? 100L : 400L);
                } else {
                    wd4Var.c(e, e, z2, nd4.l(z02Var.r));
                    z02Var.e();
                    md4Var = z02Var.G;
                    if (md4Var != null) {
                    }
                    if (!z02Var.x) {
                    }
                    z02Var.h(z ? 100L : 400L);
                }
                break;
            case 21:
                ((k22) obj).a0.E2.f();
                break;
            case 22:
                v32 v32Var = (v32) obj;
                v32Var.R = v32Var.r;
                break;
            case 23:
                h52 h52Var = (h52) ((tk) obj).b;
                try {
                    File file = h52Var.d0;
                    if (file == null) {
                        h52Var.g0();
                    } else {
                        h52Var.f0(file);
                    }
                    h52Var.n0();
                    break;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            case 24:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b72) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.I0(-1, true);
                break;
            case 25:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((z62) obj).c;
                i72 i72Var = chatAttachAlertPhotoLayout2.e0;
                if (i72Var != null && !chatAttachAlertPhotoLayout2.d.N) {
                    i72Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 26:
                v72 v72Var = (v72) obj;
                b32 b32Var = v72Var.d;
                if (v72Var.f0) {
                    p22 p22Var = b32Var.H1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = b32Var.p1;
                    if (p22Var == v72Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.r1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(jh6.M0(2131753742, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            case 27:
                v82 v82Var = (v82) obj;
                v82Var.y1 = -1;
                v82Var.w1 = null;
                break;
            case 28:
                cb2 cb2Var = ((ya2) obj).a;
                cb2Var.e.setImageDrawable(cb2Var.r);
                cb2Var.c0.o(R.drawable.msg_addphoto, jh6.M0(2131752171, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = cb2Var.D0;
                if (user != null) {
                    user.photo = null;
                    cb2Var.getMessagesController().j4(cb2Var.D0, true, false);
                }
                cb2Var.P0 = true;
                if (cb2Var.S0 == null) {
                    cb2Var.S0 = new z99(R.raw.camera_outline, am.M(50.0f), am.M(50.0f), false, null);
                }
                cb2Var.c0.e.setTranslationX(-am.M(8.0f));
                cb2Var.c0.e.setAnimation(cb2Var.S0);
                break;
            default:
                nd2 nd2Var = ((be2) obj).e;
                if (nd2Var != null) {
                    nd2Var.g();
                    break;
                }
                break;
        }
    }
}
