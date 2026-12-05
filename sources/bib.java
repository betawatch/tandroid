// default package

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class bib implements kc9 {
    public final /* synthetic */ bjb a;

    public bib(bjb bjbVar) {
        this.a = bjbVar;
    }

    public final void a() {
        lfb a;
        bjb bjbVar = this.a;
        ArrayList<lfb> content = bjbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            bjbVar.L1 = a;
        } else {
            a = lfb.a(bjbVar.B0.getLayout(), bjbVar.B0.getContent());
            bjbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        bjbVar.P1 = i;
        yhb yhbVar = bjbVar.R0;
        if (yhbVar != null) {
            yhbVar.a(i);
        }
        hhb.a(bjbVar.c, bjbVar.L1);
        bjbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        bjb bjbVar = this.a;
        gib gibVar = bjbVar.C0;
        if (gibVar == null || bjbVar.T1 || bjbVar.Q1 || !gibVar.isInited()) {
            return;
        }
        bjb bjbVar2 = this.a;
        if (bjbVar2.g0 == 0) {
            ok5 ok5Var = bjbVar2.n1;
            if (ok5Var != null) {
                ok5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                bjb bjbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) bjbVar3.v2.get(bjbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            kh7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            tn4 tn4Var = this.a.s;
            if (q0) {
                tn4Var.c(null);
            } else {
                tn4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        bjb bjbVar = this.a;
        if (bjbVar.g0 != 0 || bjbVar.Q1 || bjbVar.R1) {
            return;
        }
        Activity activity = bjbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, rt7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, rt7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            bjbVar.d(true);
        }
    }

    public final void d() {
        gib gibVar;
        bjb bjbVar = this.a;
        if (bjbVar.Q1 || bjbVar.T1 || bjbVar.g0 != 0 || (gibVar = bjbVar.C0) == null || !gibVar.isInited()) {
            return;
        }
        bjbVar.X0.f(true);
        File file = bjbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            bjbVar.H1 = null;
        }
        hd1 hd1Var = bjbVar.D0;
        if (hd1Var != null) {
            hd1Var.g(true);
        }
        bjbVar.H1 = lfb.w(bjbVar.c, "jpg");
        bjbVar.Q1 = true;
        bjbVar.n();
        byte b = 0;
        bjbVar.d2 = false;
        if (bjbVar.C0.isFrontface() && bjbVar.u2 == 1) {
            bjbVar.o();
        }
        if (!bjbVar.q0()) {
            h(null);
            return;
        }
        tn4 tn4Var = bjbVar.s;
        pw9 pw9Var = new pw9(this, (byte) 17);
        tn4Var.h(tn4Var.p);
        tn4Var.e(1.0f, 320L, new on4(tn4Var, pw9Var, b));
    }

    public final void e(boolean z) {
        bjb bjbVar = this.a;
        if (bjbVar.S1 || !bjbVar.R1) {
            return;
        }
        bjbVar.S1 = true;
        pl.f3(new zhb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        gib gibVar;
        bjb bjbVar = this.a;
        if (bjbVar.R1 || bjbVar.S1 || bjbVar.T1 || bjbVar.g0 != 0 || (gibVar = bjbVar.C0) == null || gibVar.getCameraSession() == null) {
            return;
        }
        ok5 ok5Var = bjbVar.m1;
        if (ok5Var != null) {
            ok5Var.f(true);
        }
        ok5 ok5Var2 = bjbVar.n1;
        if (ok5Var2 != null) {
            ok5Var2.f(true);
        }
        bjbVar.X0.f(true);
        bjbVar.R1 = true;
        hd1 hd1Var = bjbVar.D0;
        if (hd1Var != null) {
            hd1Var.g(true);
        }
        File file = bjbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            bjbVar.H1 = null;
        }
        bjbVar.H1 = lfb.w(bjbVar.c, "mp4");
        bjbVar.n();
        bjbVar.d2 = false;
        if (bjbVar.C0.isFrontface() && bjbVar.u2 == 1) {
            bjbVar.o();
        }
        if (bjbVar.q0()) {
            bjbVar.s.c(new aib(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        bjb bjbVar = this.a;
        if (bjbVar.C0 != null) {
            CameraController.getInstance().recordVideo(bjbVar.C0.getCameraSessionObject(), bjbVar.H1, false, new eqa(this, (byte) 20), new aib(this, runnable, z), bjbVar.C0, true);
            if (bjbVar.P1 != 1) {
                bjbVar.P1 = 1;
                bjbVar.J0.a(false, true);
                bjbVar.i0(bjbVar.P1 == 1, true);
                bjbVar.R0.a(bjbVar.P1);
                lc9 lc9Var = bjbVar.P0;
                boolean z2 = bjbVar.P1 == 1;
                lc9Var.o0 = -1.0f;
                lc9Var.p0 = z2;
                lc9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(fkc fkcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        bjb bjbVar = this.a;
        int i = bjbVar.c;
        byte b = 1;
        if (!bjbVar.q0()) {
            bjbVar.C0.startTakePictureAnimation(true);
        }
        if ((bjbVar.C0.isDual() && TextUtils.equals(bjbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || bjbVar.B0.i()) {
            if (!bjbVar.B0.i()) {
                bjbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = bjbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(bjbVar.H1.getAbsoluteFile());
                try {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                } finally {
                }
            } catch (Exception e) {
                e = e;
                z = false;
            }
            try {
                fileOutputStream.close();
                z = true;
            } catch (Exception e2) {
                e = e2;
                z = true;
                ef4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            hd1 hd1Var = bjbVar.D0;
            if (hd1Var != null) {
                hd1Var.g(true);
            }
            bjbVar.Q1 = CameraController.getInstance().takePicture(bjbVar.H1, true, bjbVar.C0.getCameraSessionObject(), new xx9(this, fkcVar, (byte) 16));
            return;
        }
        bjbVar.Q1 = false;
        hd1 hd1Var2 = bjbVar.D0;
        if (hd1Var2 != null) {
            hd1Var2.g(false);
        }
        lfb m = lfb.m(bjbVar.H1, 0);
        m.J0 = bjbVar.w0;
        m.K0 = bjbVar.x0;
        if (!bjbVar.B0.i()) {
            bjbVar.L1 = m;
            hhb.a(i, m);
            bjbVar.M1 = false;
            if (fkcVar != null) {
                fkcVar.a(new zhb(this, b));
                return;
            } else {
                bjbVar.J(1, true);
                return;
            }
        }
        bjbVar.H1 = null;
        if (bjbVar.B0.l(m)) {
            lfb a = lfb.a(bjbVar.B0.getLayout(), bjbVar.B0.getContent());
            bjbVar.L1 = a;
            hhb.a(i, a);
            bjbVar.M1 = false;
            if (fkcVar != null) {
                fkcVar.a(null);
            }
        } else if (fkcVar != null) {
            fkcVar.a(null);
        }
        bjbVar.m0(true);
    }
}
