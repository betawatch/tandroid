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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ep1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ep1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0194  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        int i3;
        boolean z;
        ke4 ke4Var;
        fc7 fc7Var;
        ae4 ae4Var;
        ae4 ae4Var2;
        zv1 zv1Var;
        kd kdVar;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 0;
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
                gr1 gr1Var = (gr1) obj;
                i = ((e) ((zv1) gr1Var.d)).currentAccount;
                xw7.f(i).j(gr1Var.b);
                break;
            case 5:
                hr1 hr1Var = (hr1) obj;
                i2 = ((e) hr1Var.d).currentAccount;
                xw7.f(i2).j(hr1Var.a);
                break;
            case 6:
                ((yr1) obj).G3.F4();
                break;
            case 7:
                ((bs1) obj).T.E0.J(false);
                break;
            case 8:
                Bundle bundle = new Bundle();
                iu1 iu1Var = ((cu1) obj).c.a;
                i3 = ((e) iu1Var.R).currentAccount;
                bundle.putLong("user_id", znc.h(i3).n);
                iu1Var.R.presentFragment(new ProfileActivity(bundle, null));
                break;
            case 9:
                ((ku1) obj).b.B7(true);
                break;
            case 10:
                ((fr1) obj).c(false);
                break;
            case 11:
                zv1 zv1Var2 = ((kv1) obj).h;
                zv1Var2.getNotificationCenter().j(zv1Var2.ma);
                break;
            case 12:
                zv1 zv1Var3 = ((qv1) obj).b;
                zv1Var3.l0.getSearchField().requestFocus();
                bm.I3(zv1Var3.l0.getSearchField());
                if (zv1Var3.Ta > 0) {
                    ko1 ko1Var = new ko1(zv1Var3, b2);
                    zv1Var3.Ua = ko1Var;
                    bm.h3(ko1Var, 200L);
                    break;
                }
                break;
            case 13:
                int i4 = ChatActivityEnterView.V7;
                ((cx1) obj).a(Boolean.FALSE, 0, 0);
                break;
            case 14:
                ((Dialog) obj).dismiss();
                break;
            case 15:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) ((wy1) obj).c;
                int i5 = ChatActivityEnterView.V7;
                chatActivityEnterView.e2(true);
                break;
            case 16:
                ChatActivityEnterView chatActivityEnterView2 = ((xy1) obj).f;
                int i6 = ChatActivityEnterView.V7;
                chatActivityEnterView2.f2();
                break;
            case 17:
                bm.F2((r1d) obj);
                break;
            case 18:
                ChatActivityEnterView chatActivityEnterView3 = ((l) obj).W0;
                if (!MediaController.y().J()) {
                    pk7.e1().edit().putInt("voicepausehint", 3).apply();
                }
                if (chatActivityEnterView3.j5) {
                    chatActivityEnterView3.x4 = true;
                }
                MediaController.y().B0(chatActivityEnterView3.P);
                chatActivityEnterView3.O3.j0(0);
                ChatActivityEnterView.SlideTextView slideTextView = chatActivityEnterView3.Z1;
                if (slideTextView != null) {
                    slideTextView.setEnabled(false);
                    break;
                }
                break;
            case 19:
                ((i02) obj).s = null;
                break;
            case 20:
                s02 s02Var = (s02) obj;
                s02Var.I = false;
                boolean e = be4.e(s02Var.r);
                if (e && (((kdVar = (zv1Var = s02Var.r).a4) == null || kdVar.getVisibility() != 0 || zv1Var.a4.getAlpha() < 0.5f) && be4.d(s02Var.F))) {
                    zv1 zv1Var4 = s02Var.r;
                    if (!zv1Var4.Gb || !zv1Var4.Hb) {
                        z = true;
                        MediaController y = MediaController.y();
                        ke4Var = s02Var.h;
                        if (ke4Var.b == null) {
                            s02Var.s = null;
                        }
                        fc7Var = s02Var.s;
                        if (fc7Var != null ? !PhotoViewer.D0() || !PhotoViewer.s0().W0() : !y.H(fc7Var) || y.G()) {
                        }
                        ke4Var.c(e, e, z2, be4.l(s02Var.r));
                        s02Var.e();
                        ae4Var = s02Var.G;
                        if (ae4Var != null) {
                            ae4Var.a.b(z);
                            s02Var.G.a.c();
                        }
                        if (!s02Var.x || s02Var.e.size() > 0 || s02Var.h.b != null || ((ae4Var2 = s02Var.G) != null && !ae4Var2.a.c.isEmpty())) {
                            s02Var.h(!z ? 100L : 400L);
                            break;
                        }
                    }
                }
                z = false;
                MediaController y2 = MediaController.y();
                ke4Var = s02Var.h;
                if (ke4Var.b == null) {
                }
                fc7Var = s02Var.s;
                z2 = fc7Var != null ? false : false;
                ke4Var.c(e, e, z2, be4.l(s02Var.r));
                s02Var.e();
                ae4Var = s02Var.G;
                if (ae4Var != null) {
                }
                if (!s02Var.x) {
                }
                s02Var.h(!z ? 100L : 400L);
                break;
            case 21:
                ((d22) obj).b0.E2.f();
                break;
            case 22:
                o32 o32Var = (o32) obj;
                o32Var.R = o32Var.r;
                break;
            case 23:
                b52 b52Var = (b52) ((uk) obj).b;
                try {
                    File file = b52Var.d0;
                    if (file == null) {
                        b52Var.g0();
                    } else {
                        b52Var.f0(file);
                    }
                    b52Var.n0();
                    break;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 24:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((v62) obj).b;
                boolean z3 = ChatAttachAlertPhotoLayout.Q1;
                chatAttachAlertPhotoLayout.O0(-1, true);
                break;
            case 25:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = ((t62) obj).c;
                d72 d72Var = chatAttachAlertPhotoLayout2.e0;
                if (d72Var != null && !chatAttachAlertPhotoLayout2.d.N) {
                    d72Var.setSystemUiVisibility(1028);
                    break;
                }
                break;
            case 26:
                q72 q72Var = (q72) obj;
                u22 u22Var = q72Var.d;
                if (q72Var.f0) {
                    i22 i22Var = u22Var.H1;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout3 = u22Var.p1;
                    if (i22Var == q72Var && chatAttachAlertPhotoLayout3 != null) {
                        c8 c8Var = chatAttachAlertPhotoLayout3.x1;
                        c8Var.setIcon(R.drawable.ic_ab_back);
                        c8Var.setText(wi6.M0(2131753742, null));
                        c8Var.setRightIcon(0);
                        break;
                    }
                }
                break;
            case 27:
                q82 q82Var = (q82) obj;
                q82Var.y1 = -1;
                q82Var.w1 = null;
                break;
            case 28:
                eb2 eb2Var = ((ab2) obj).a;
                eb2Var.e.setImageDrawable(eb2Var.r);
                eb2Var.d0.o(R.drawable.msg_addphoto, wi6.M0(2131752168, "ChatSetPhotoOrVideo"), true);
                TLRPC.User user = eb2Var.E0;
                if (user != null) {
                    user.photo = null;
                    eb2Var.getMessagesController().l4(eb2Var.E0, true, false);
                }
                eb2Var.Q0 = true;
                if (eb2Var.T0 == null) {
                    eb2Var.T0 = new cd9(R.raw.camera_outline, bm.M(50.0f), bm.M(50.0f), false, null);
                }
                eb2Var.d0.e.setTranslationX(-bm.M(8.0f));
                eb2Var.d0.e.setAnimation(eb2Var.T0);
                break;
            default:
                rd2 rd2Var = ((ge2) obj).e;
                if (rd2Var != null) {
                    rd2Var.k();
                    break;
                }
                break;
        }
    }
}
