// default package

import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.CallReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln6 implements Runnable {
    public final /* synthetic */ byte a;

    @Override // java.lang.Runnable
    public final void run() {
        m41 b0;
        e Q;
        switch (this.a) {
            case 0:
                CallReceiver.a();
                return;
            case 1:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                qy4.a().b(0);
                return;
            case 3:
                try {
                    xta.o(a.b);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 4:
                eyb.B(false);
                return;
            case 5:
                sv7.e().k(sv7.o5, new Object[0]);
                return;
            case 6:
                m41.Y().N(ii6.M0(2131745501, null), ii6.M0(2131751064, null)).j();
                return;
            case 7:
                m41.Y().N(ii6.M0(2131745501, null), ii6.M0(2131751064, null)).j();
                return;
            case 8:
                sv7.e().k(sv7.i4, new Object[0]);
                return;
            case 9:
                e41 t = e18.h().t(ii6.M0(2131749489, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                k48.c();
                return;
            case 12:
                Looper myLooper2 = Looper.myLooper();
                if (myLooper2 != null) {
                    myLooper2.quit();
                    return;
                }
                return;
            case 13:
                return;
            case 14:
                Drawable[] drawableArr = PhotoViewer.f9;
                return;
            case 15:
                throw null;
            case 16:
                throw null;
            case 17:
                m41.Y().N(ii6.M0(2131745501, null), ii6.M0(2131751064, null)).j();
                return;
            case 18:
                u25.a1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S == null || (b0 = m41.b0(S)) == null) {
                    return;
                }
                e41 I = b0.I(R.raw.msg_antispam, ii6.M0(2131745862, null), ii6.M0(2131745825, null));
                I.j = 5000;
                I.j();
                return;
            case 20:
                return;
            case 21:
                h0a.i();
                return;
            case 22:
                sv7.e().k(sv7.G2, new Object[0]);
                return;
            case 23:
                return;
            case 24:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    Q2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), kh0Var);
                    return;
                }
                return;
            case 25:
                hoa.x();
                return;
            case 26:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (o21.b) {
                        if (file2.isDirectory()) {
                            bm.H(new File(file2, ".nomedia"));
                        }
                        if (file3.isDirectory()) {
                            bm.H(new File(file3, ".nomedia"));
                            return;
                        }
                        return;
                    }
                    if (file2.isDirectory()) {
                        new File(file2, ".nomedia").delete();
                    }
                    if (file3.isDirectory()) {
                        new File(file3, ".nomedia").delete();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    cg4.g(th, true);
                    return;
                }
            case 27:
                if (hoa.a || (Q = LaunchActivity.Q()) == null || Q.getParentActivity() == null) {
                    return;
                }
                hoa.d0 = null;
                hoa.x();
                st5.z().e(new vc((byte) 10));
                hoa.a = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                alertDialog$Builder.a.S = ii6.M0(2131745478, null);
                alertDialog$Builder.a.T = ii6.M0(2131745477, null);
                alertDialog$Builder.j(ii6.M0(2131751314, null), new kja((byte) 3));
                de deVar = alertDialog$Builder.a;
                deVar.setCanceledOnTouchOutside(false);
                deVar.show();
                return;
            case 28:
                tua.c();
                return;
        }
        for (int i = 0; i < 4; i++) {
            tua tuaVar = tua.e[i];
            if (tuaVar != null && tuaVar.getUserConfig().o() && tuaVar.a.e()) {
                if (tuaVar.d != null) {
                    Utilities.d.a(tuaVar.d);
                }
                tuaVar.d = new rua(tuaVar, (byte) 2);
                Utilities.d.c(tuaVar.d, 5000L);
            }
        }
    }

    public /* synthetic */ ln6(byte b) {
        this.a = b;
    }

    public /* synthetic */ ln6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
