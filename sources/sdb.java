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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class sdb implements i89 {
    public final /* synthetic */ seb a;

    public sdb(seb sebVar) {
        this.a = sebVar;
    }

    public final void a() {
        zab a;
        seb sebVar = this.a;
        ArrayList<zab> content = sebVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            sebVar.L1 = a;
        } else {
            a = zab.a(sebVar.B0.getLayout(), sebVar.B0.getContent());
            sebVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        sebVar.P1 = i;
        pdb pdbVar = sebVar.R0;
        if (pdbVar != null) {
            pdbVar.a(i);
        }
        ycb.a(sebVar.c, sebVar.L1);
        sebVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        seb sebVar = this.a;
        xdb xdbVar = sebVar.C0;
        if (xdbVar == null || sebVar.T1 || sebVar.Q1 || !xdbVar.isInited()) {
            return;
        }
        seb sebVar2 = this.a;
        if (sebVar2.g0 == 0) {
            ei5 ei5Var = sebVar2.n1;
            if (ei5Var != null) {
                ei5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                seb sebVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) sebVar3.v2.get(sebVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            ye7.f1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            vl4 vl4Var = this.a.s;
            if (q0) {
                vl4Var.c(null);
            } else {
                vl4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        seb sebVar = this.a;
        if (sebVar.g0 != 0 || sebVar.Q1 || sebVar.R1) {
            return;
        }
        Activity activity = sebVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, op7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, op7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            sebVar.d(true);
        }
    }

    public final void d() {
        xdb xdbVar;
        seb sebVar = this.a;
        if (sebVar.Q1 || sebVar.T1 || sebVar.g0 != 0 || (xdbVar = sebVar.C0) == null || !xdbVar.isInited()) {
            return;
        }
        sebVar.X0.f(true);
        File file = sebVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            sebVar.H1 = null;
        }
        d19 d19Var = sebVar.D0;
        if (d19Var != null) {
            d19Var.f(true);
        }
        sebVar.H1 = zab.w(sebVar.c, "jpg");
        sebVar.Q1 = true;
        sebVar.n();
        byte b = 0;
        sebVar.d2 = false;
        if (sebVar.C0.isFrontface() && sebVar.u2 == 1) {
            sebVar.o();
        }
        if (!sebVar.q0()) {
            h(null);
            return;
        }
        vl4 vl4Var = sebVar.s;
        kk9 kk9Var = new kk9(this, (byte) 18);
        vl4Var.h(vl4Var.p);
        vl4Var.e(1.0f, 320L, new ql4(vl4Var, kk9Var, b));
    }

    public final void e(boolean z) {
        seb sebVar = this.a;
        if (sebVar.S1 || !sebVar.R1) {
            return;
        }
        sebVar.S1 = true;
        hm.d3(new qdb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        xdb xdbVar;
        seb sebVar = this.a;
        if (sebVar.R1 || sebVar.S1 || sebVar.T1 || sebVar.g0 != 0 || (xdbVar = sebVar.C0) == null || xdbVar.getCameraSession() == null) {
            return;
        }
        ei5 ei5Var = sebVar.m1;
        if (ei5Var != null) {
            ei5Var.f(true);
        }
        ei5 ei5Var2 = sebVar.n1;
        if (ei5Var2 != null) {
            ei5Var2.f(true);
        }
        sebVar.X0.f(true);
        sebVar.R1 = true;
        d19 d19Var = sebVar.D0;
        if (d19Var != null) {
            d19Var.f(true);
        }
        File file = sebVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            sebVar.H1 = null;
        }
        sebVar.H1 = zab.w(sebVar.c, "mp4");
        sebVar.n();
        sebVar.d2 = false;
        if (sebVar.C0.isFrontface() && sebVar.u2 == 1) {
            sebVar.o();
        }
        if (sebVar.q0()) {
            sebVar.s.c(new rdb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        seb sebVar = this.a;
        if (sebVar.C0 != null) {
            CameraController.getInstance().recordVideo(sebVar.C0.getCameraSessionObject(), sebVar.H1, false, new eha(this, (byte) 23), new rdb(this, runnable, z), sebVar.C0, true);
            if (sebVar.P1 != 1) {
                sebVar.P1 = 1;
                sebVar.J0.a(false, true);
                sebVar.i0(sebVar.P1 == 1, true);
                sebVar.R0.a(sebVar.P1);
                k89 k89Var = sebVar.P0;
                boolean z2 = sebVar.P1 == 1;
                k89Var.o0 = -1.0f;
                k89Var.p0 = z2;
                k89Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(rfc rfcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        seb sebVar = this.a;
        int i = sebVar.c;
        byte b = 1;
        if (!sebVar.q0()) {
            sebVar.C0.startTakePictureAnimation(true);
        }
        if ((sebVar.C0.isDual() && TextUtils.equals(sebVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || sebVar.B0.i()) {
            if (!sebVar.B0.i()) {
                sebVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = sebVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(sebVar.H1.getAbsoluteFile());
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
                fd4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            d19 d19Var = sebVar.D0;
            if (d19Var != null) {
                d19Var.f(true);
            }
            sebVar.Q1 = CameraController.getInstance().takePicture(sebVar.H1, true, sebVar.C0.getCameraSessionObject(), new xt9(this, rfcVar, (byte) 16));
            return;
        }
        sebVar.Q1 = false;
        d19 d19Var2 = sebVar.D0;
        if (d19Var2 != null) {
            d19Var2.f(false);
        }
        zab m = zab.m(sebVar.H1, 0);
        m.J0 = sebVar.w0;
        m.K0 = sebVar.x0;
        if (!sebVar.B0.i()) {
            sebVar.L1 = m;
            ycb.a(i, m);
            sebVar.M1 = false;
            if (rfcVar != null) {
                rfcVar.a(new qdb(this, b));
                return;
            } else {
                sebVar.J(1, true);
                return;
            }
        }
        sebVar.H1 = null;
        if (sebVar.B0.l(m)) {
            zab a = zab.a(sebVar.B0.getLayout(), sebVar.B0.getContent());
            sebVar.L1 = a;
            ycb.a(i, a);
            sebVar.M1 = false;
            if (rfcVar != null) {
                rfcVar.a(null);
            }
        } else if (rfcVar != null) {
            rfcVar.a(null);
        }
        sebVar.m0(true);
    }
}
