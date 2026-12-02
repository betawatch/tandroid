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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rk6 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ rk6(dt8 dt8Var, Long l) {
        this.a = (byte) 15;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b41 b0;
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
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                ix4.a().b(0);
                return;
            case 3:
                try {
                    dqa.n(a.b);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 4:
                xtb.E(false);
                return;
            case 5:
                es7.e().k(es7.m5, new Object[0]);
                return;
            case 6:
                b41.Y().N(pf6.M0(2131745576, null), pf6.M0(2131751062, null)).j();
                return;
            case 7:
                b41.Y().N(pf6.M0(2131745576, null), pf6.M0(2131751062, null)).j();
                return;
            case 8:
                es7.e().k(es7.g4, new Object[0]);
                return;
            case 9:
                t31 t = tx7.h().t(pf6.M0(2131749514, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                u08.c();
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
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
            case 15:
                throw null;
            case 16:
                throw null;
            case 17:
                b41.Y().N(pf6.M0(2131745576, null), pf6.M0(2131751062, null)).j();
                return;
            case 18:
                k05.a1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S == null || (b0 = b41.b0(S)) == null) {
                    return;
                }
                t31 I = b0.I(R.raw.msg_antispam, pf6.M0(2131745936, null), pf6.M0(2131745899, null));
                I.j = 5000;
                I.j();
                return;
            case 20:
                return;
            case 21:
                tw9.m();
                return;
            case 22:
                es7.e().k(es7.E2, new Object[0]);
                return;
            case 23:
                return;
            case 24:
                e Q2 = LaunchActivity.Q();
                if (Q2 != null) {
                    yg0 yg0Var = new yg0();
                    yg0Var.a = true;
                    Q2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), yg0Var);
                    return;
                }
                return;
            case 25:
                mka.x();
                return;
            case 26:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (d21.b) {
                        if (file2.isDirectory()) {
                            ol.H(new File(file2, ".nomedia"));
                        }
                        if (file3.isDirectory()) {
                            ol.H(new File(file3, ".nomedia"));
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
                    ve4.g(th, true);
                    return;
                }
            case 27:
                if (mka.a || (Q = LaunchActivity.Q()) == null || Q.getParentActivity() == null) {
                    return;
                }
                mka.d0 = null;
                mka.x();
                cr5.z().e(new rc((byte) 10));
                mka.a = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                alertDialog$Builder.a.S = pf6.M0(2131745553, null);
                alertDialog$Builder.a.T = pf6.M0(2131745552, null);
                alertDialog$Builder.j(pf6.M0(2131751312, null), new dx9((byte) 26));
                pd pdVar = alertDialog$Builder.a;
                pdVar.setCanceledOnTouchOutside(false);
                pdVar.show();
                return;
            case 28:
                return;
            default:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    ywc ywcVar = new ywc();
                    tzc tzcVar = ywcVar.o0;
                    if (tzcVar != null) {
                        tzcVar.b(false);
                    }
                    if (ywcVar.l0) {
                        ywcVar.N0 = false;
                        ywcVar.k0 = 1;
                        is1 is1Var = ywcVar.x0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    } else {
                        ywcVar.N0 = true;
                    }
                    S2.presentFragment(ywcVar);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ rk6(byte b) {
        this.a = b;
    }

    public /* synthetic */ rk6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
