// default package

import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i07 implements Runnable {
    public final /* synthetic */ byte a;

    @Override // java.lang.Runnable
    public final void run() {
        w51 b0;
        e R;
        e k0;
        switch (this.a) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                r35.a().b(0);
                return;
            case 1:
                try {
                    z1b.o(a.b);
                    return;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 2:
                fqd.B(false);
                return;
            case 3:
                q28.e().k(q28.s5, new Object[0]);
                return;
            case 4:
                w51.Y().N(oo6.M0(2131745423, null), oo6.M0(2131751028, null)).j();
                return;
            case 5:
                w51.Y().N(oo6.M0(2131745423, null), oo6.M0(2131751028, null)).j();
                return;
            case 6:
                q28.e().k(q28.m4, new Object[0]);
                return;
            case 7:
                p51 t = e88.h().t(oo6.M0(2131749422, null), null);
                t.u = true;
                t.j();
                return;
            case 8:
                OpusDred.downloadEnded();
                return;
            case 9:
                jb8.c();
                return;
            case 10:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 11:
                return;
            case 12:
                Drawable[] drawableArr = PhotoViewer.i9;
                return;
            case 13:
                throw null;
            case 14:
                throw null;
            case 15:
                w51.Y().N(oo6.M0(2131745423, null), oo6.M0(2131751028, null)).j();
                return;
            case 16:
                a85.c1(false, null);
                return;
            case 17:
                e T = LaunchActivity.T();
                if (T == null || (b0 = w51.b0(T)) == null) {
                    return;
                }
                p51 I = b0.I(R.raw.msg_antispam, oo6.M0(2131745784, null), oo6.M0(2131745747, null));
                I.j = 5000;
                I.j();
                return;
            case 18:
                return;
            case 19:
                d8a.l();
                return;
            case 20:
                q28.e().k(q28.G2, new Object[0]);
                return;
            case 21:
                return;
            case 22:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    R2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), ti0Var);
                    return;
                }
                return;
            case 23:
                pwa.z();
                return;
            case 24:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (z31.b) {
                        if (file2.isDirectory()) {
                            an.H(new File(file2, ".nomedia"));
                        }
                        if (file3.isDirectory()) {
                            an.H(new File(file3, ".nomedia"));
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
                    lk4.g(th, true);
                    return;
                }
            case 25:
                if (pwa.a || (R = LaunchActivity.R()) == null || R.getParentActivity() == null) {
                    return;
                }
                pwa.c0 = null;
                pwa.z();
                lz5.z().e(new wd((byte) 10));
                pwa.a = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(R.getParentActivity());
                alertDialog$Builder.a.V = oo6.M0(2131745400, null);
                alertDialog$Builder.a.W = oo6.M0(2131745399, null);
                alertDialog$Builder.j(oo6.M0(2131751278, null), new pfa((byte) 8));
                df dfVar = alertDialog$Builder.a;
                dfVar.setCanceledOnTouchOutside(false);
                dfVar.show();
                return;
            case 26:
                d3b.t();
                return;
            case 27:
                for (int i = 0; i < 4; i++) {
                    d3b d3bVar = d3b.a0[i];
                    if (d3bVar != null && d3bVar.getUserConfig().o()) {
                        d3bVar.v("sim event: " + g3b.e(a.b));
                        if (d3bVar.R.f()) {
                            if (d3bVar.W != null) {
                                Utilities.d.a(d3bVar.W);
                            }
                            d3bVar.W = new y2b(d3bVar, (byte) 6);
                            Utilities.d.c(d3bVar.W, 5000L);
                        }
                        if (d3bVar.r()) {
                            d3bVar.E(5000L, "subscription_changed", false);
                        } else if (!d3bVar.s()) {
                            Utilities.d.c(new y2b(d3bVar, (byte) 7), 5000L);
                        }
                    }
                }
                return;
            case 28:
                return;
            default:
                e T2 = LaunchActivity.T();
                if ((T2 instanceof dne) && (k0 = ((dne) T2).k0()) != null) {
                    T2 = k0;
                }
                p51 Q = (T2 != null ? w51.b0(T2) : w51.Y()).Q(R.raw.ic_delete, 36, oo6.M0(2131750094, null));
                Q.u = true;
                Q.j();
                return;
        }
    }

    public /* synthetic */ i07(byte b) {
        this.a = b;
    }

    public /* synthetic */ i07(Object obj, byte b) {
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
