// default package

import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.CallReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lm6 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ lm6(xv8 xv8Var, Long l) {
        this.a = (byte) 16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m41 b0;
        e Q;
        byte b = 0;
        switch (this.a) {
            case 0:
                CallReceiver.a();
                return;
            case 1:
                CallReceiver.a();
                return;
            case 2:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 3:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                by4.a().b(0);
                return;
            case 4:
                try {
                    ssa.o(a.b);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 5:
                nwb.E(false);
                return;
            case 6:
                dv7.e().k(dv7.o5, new Object[0]);
                return;
            case 7:
                m41.Y().N(kh6.M0(2131745525, null), kh6.M0(2131751063, null)).j();
                return;
            case 8:
                m41.Y().N(kh6.M0(2131745525, null), kh6.M0(2131751063, null)).j();
                return;
            case 9:
                dv7.e().k(dv7.i4, new Object[0]);
                return;
            case 10:
                e41 t = o08.h().t(kh6.M0(2131749506, null), null);
                t.u = true;
                t.j();
                return;
            case 11:
                OpusDred.downloadEnded();
                return;
            case 12:
                o38.c();
                return;
            case 13:
                Looper myLooper2 = Looper.myLooper();
                if (myLooper2 != null) {
                    myLooper2.quit();
                    return;
                }
                return;
            case 14:
                return;
            case 15:
                Drawable[] drawableArr = PhotoViewer.f9;
                return;
            case 16:
                throw null;
            case 17:
                throw null;
            case 18:
                m41.Y().N(kh6.M0(2131745525, null), kh6.M0(2131751063, null)).j();
                return;
            case 19:
                d25.a1(false, null);
                return;
            case 20:
                e S = LaunchActivity.S();
                if (S == null || (b0 = m41.b0(S)) == null) {
                    return;
                }
                e41 I = b0.I(R.raw.msg_antispam, kh6.M0(2131745886, null), kh6.M0(2131745849, null));
                I.j = 5000;
                I.j();
                return;
            case 21:
                return;
            case 22:
                hz9.m();
                return;
            case 23:
                dv7.e().k(dv7.G2, new Object[0]);
                return;
            case 24:
                return;
            case 25:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    jh0 jh0Var = new jh0();
                    jh0Var.a = true;
                    Q2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), jh0Var);
                    return;
                }
                return;
            case 26:
                bna.x();
                return;
            case 27:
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
                    mf4.g(th, true);
                    return;
                }
            case 28:
                if (bna.a || (Q = LaunchActivity.Q()) == null || Q.getParentActivity() == null) {
                    return;
                }
                bna.d0 = null;
                bna.x();
                vs5.z().e(new vc((byte) 10));
                bna.a = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                alertDialog$Builder.a.S = kh6.M0(2131745502, null);
                alertDialog$Builder.a.T = kh6.M0(2131745501, null);
                alertDialog$Builder.j(kh6.M0(2131751313, null), new zma(b));
                de deVar = alertDialog$Builder.a;
                deVar.setCanceledOnTouchOutside(false);
                deVar.show();
                return;
            default:
                ota.c();
                return;
        }
    }

    public /* synthetic */ lm6(byte b) {
        this.a = b;
    }

    public /* synthetic */ lm6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
