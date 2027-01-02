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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ph6 implements Runnable {
    public final /* synthetic */ byte a;

    public /* synthetic */ ph6(up8 up8Var, Long l) {
        this.a = (byte) 17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d41 b0;
        e R;
        switch (this.a) {
            case 0:
                return;
            case 1:
                CallReceiver.a();
                return;
            case 2:
                CallReceiver.a();
                return;
            case 3:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 4:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                iv4.a().b(0);
                return;
            case 5:
                try {
                    fia.o(a.b);
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 6:
                jq7.e().k(jq7.s5, new Object[0]);
                return;
            case 7:
                eve.B(false);
                return;
            case 8:
                d41.Y().O(md6.M0(2131745390, null), md6.M0(2131751028, null)).j();
                return;
            case 9:
                d41.Y().O(md6.M0(2131745390, null), md6.M0(2131751028, null)).j();
                return;
            case 10:
                jq7.e().k(jq7.m4, new Object[0]);
                return;
            case 11:
                w31 t = ew7.h().t(md6.M0(2131749422, null), null);
                t.u = true;
                t.j();
                return;
            case 12:
                OpusDred.downloadEnded();
                return;
            case 13:
                iz7.c();
                return;
            case 14:
                Looper myLooper2 = Looper.myLooper();
                if (myLooper2 != null) {
                    myLooper2.quit();
                    return;
                }
                return;
            case 15:
                return;
            case 16:
                Drawable[] drawableArr = PhotoViewer.m9;
                return;
            case 17:
                throw null;
            case 18:
                throw null;
            case 19:
                d41.Y().O(md6.M0(2131745390, null), md6.M0(2131751028, null)).j();
                return;
            case 20:
                mz4.c1(false, null);
                return;
            case 21:
                e T = LaunchActivity.T();
                if (T == null || (b0 = d41.b0(T)) == null) {
                    return;
                }
                w31 I = b0.I(R.raw.msg_antispam, md6.M0(2131745751, null), md6.M0(2131745714, null));
                I.j = 5000;
                I.j();
                return;
            case 22:
                return;
            case 23:
                ar9.i();
                return;
            case 24:
                jq7.e().k(jq7.G2, new Object[0]);
                return;
            case 25:
                return;
            case 26:
                e R2 = LaunchActivity.R();
                if (R2 != null) {
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    R2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), th0Var);
                    return;
                }
                return;
            case 27:
                yda.z();
                return;
            case 28:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (i21.b) {
                        if (file2.isDirectory()) {
                            pm.H(new File(file2, ".nomedia"));
                        }
                        if (file3.isDirectory()) {
                            pm.H(new File(file3, ".nomedia"));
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
                    xc4.g(th, true);
                    return;
                }
            default:
                if (yda.a || (R = LaunchActivity.R()) == null || R.getParentActivity() == null) {
                    return;
                }
                yda.c0 = null;
                yda.z();
                uo5.z().e(new ud((byte) 10));
                yda.a = true;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(R.getParentActivity());
                alertDialog$Builder.a.V = md6.M0(2131745367, null);
                alertDialog$Builder.a.W = md6.M0(2131745366, null);
                alertDialog$Builder.j(md6.M0(2131751278, null), new d7a((byte) 7));
                bf bfVar = alertDialog$Builder.a;
                bfVar.setCanceledOnTouchOutside(false);
                bfVar.show();
                return;
        }
    }

    public /* synthetic */ ph6(byte b) {
        this.a = b;
    }

    public /* synthetic */ ph6(Object obj, byte b) {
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
