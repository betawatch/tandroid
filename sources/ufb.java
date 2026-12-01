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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class ufb implements ka9 {
    public final /* synthetic */ ugb a;

    public ufb(ugb ugbVar) {
        this.a = ugbVar;
    }

    public final void a() {
        cdb a;
        ugb ugbVar = this.a;
        ArrayList<cdb> content = ugbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            ugbVar.L1 = a;
        } else {
            a = cdb.a(ugbVar.B0.getLayout(), ugbVar.B0.getContent());
            ugbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        ugbVar.P1 = i;
        rfb rfbVar = ugbVar.R0;
        if (rfbVar != null) {
            rfbVar.a(i);
        }
        afb.a(ugbVar.c, ugbVar.L1);
        ugbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        ugb ugbVar = this.a;
        zfb zfbVar = ugbVar.C0;
        if (zfbVar == null || ugbVar.T1 || ugbVar.Q1 || !zfbVar.isInited()) {
            return;
        }
        ugb ugbVar2 = this.a;
        if (ugbVar2.g0 == 0) {
            lj5 lj5Var = ugbVar2.n1;
            if (lj5Var != null) {
                lj5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                ugb ugbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) ugbVar3.v2.get(ugbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            fg7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            qm4 qm4Var = this.a.s;
            if (q0) {
                qm4Var.c(null);
            } else {
                qm4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        ugb ugbVar = this.a;
        if (ugbVar.g0 != 0 || ugbVar.Q1 || ugbVar.R1) {
            return;
        }
        Activity activity = ugbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, nr7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, nr7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            ugbVar.d(true);
        }
    }

    public final void d() {
        zfb zfbVar;
        ugb ugbVar = this.a;
        if (ugbVar.Q1 || ugbVar.T1 || ugbVar.g0 != 0 || (zfbVar = ugbVar.C0) == null || !zfbVar.isInited()) {
            return;
        }
        ugbVar.X0.f(true);
        File file = ugbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            ugbVar.H1 = null;
        }
        uc1 uc1Var = ugbVar.D0;
        if (uc1Var != null) {
            uc1Var.g(true);
        }
        ugbVar.H1 = cdb.w(ugbVar.c, "jpg");
        ugbVar.Q1 = true;
        ugbVar.n();
        byte b = 0;
        ugbVar.d2 = false;
        if (ugbVar.C0.isFrontface() && ugbVar.u2 == 1) {
            ugbVar.o();
        }
        if (!ugbVar.q0()) {
            h(null);
            return;
        }
        qm4 qm4Var = ugbVar.s;
        km9 km9Var = new km9(this, (byte) 18);
        qm4Var.h(qm4Var.p);
        qm4Var.e(1.0f, 320L, new lm4(qm4Var, km9Var, b));
    }

    public final void e(boolean z) {
        ugb ugbVar = this.a;
        if (ugbVar.S1 || !ugbVar.R1) {
            return;
        }
        ugbVar.S1 = true;
        gl.e3(new sfb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        zfb zfbVar;
        ugb ugbVar = this.a;
        if (ugbVar.R1 || ugbVar.S1 || ugbVar.T1 || ugbVar.g0 != 0 || (zfbVar = ugbVar.C0) == null || zfbVar.getCameraSession() == null) {
            return;
        }
        lj5 lj5Var = ugbVar.m1;
        if (lj5Var != null) {
            lj5Var.f(true);
        }
        lj5 lj5Var2 = ugbVar.n1;
        if (lj5Var2 != null) {
            lj5Var2.f(true);
        }
        ugbVar.X0.f(true);
        ugbVar.R1 = true;
        uc1 uc1Var = ugbVar.D0;
        if (uc1Var != null) {
            uc1Var.g(true);
        }
        File file = ugbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            ugbVar.H1 = null;
        }
        ugbVar.H1 = cdb.w(ugbVar.c, "mp4");
        ugbVar.n();
        ugbVar.d2 = false;
        if (ugbVar.C0.isFrontface() && ugbVar.u2 == 1) {
            ugbVar.o();
        }
        if (ugbVar.q0()) {
            ugbVar.s.c(new tfb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        ugb ugbVar = this.a;
        if (ugbVar.C0 != null) {
            CameraController.getInstance().recordVideo(ugbVar.C0.getCameraSessionObject(), ugbVar.H1, false, new cla(this, (byte) 21), new tfb(this, runnable, z), ugbVar.C0, true);
            if (ugbVar.P1 != 1) {
                ugbVar.P1 = 1;
                ugbVar.J0.a(false, true);
                ugbVar.i0(ugbVar.P1 == 1, true);
                ugbVar.R0.a(ugbVar.P1);
                la9 la9Var = ugbVar.P0;
                boolean z2 = ugbVar.P1 == 1;
                la9Var.o0 = -1.0f;
                la9Var.p0 = z2;
                la9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(shc shcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        ugb ugbVar = this.a;
        int i = ugbVar.c;
        byte b = 1;
        if (!ugbVar.q0()) {
            ugbVar.C0.startTakePictureAnimation(true);
        }
        if ((ugbVar.C0.isDual() && TextUtils.equals(ugbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || ugbVar.B0.i()) {
            if (!ugbVar.B0.i()) {
                ugbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = ugbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(ugbVar.H1.getAbsoluteFile());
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
                ae4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            uc1 uc1Var = ugbVar.D0;
            if (uc1Var != null) {
                uc1Var.g(true);
            }
            ugbVar.Q1 = CameraController.getInstance().takePicture(ugbVar.H1, true, ugbVar.C0.getCameraSessionObject(), new yv9(this, shcVar, (byte) 16));
            return;
        }
        ugbVar.Q1 = false;
        uc1 uc1Var2 = ugbVar.D0;
        if (uc1Var2 != null) {
            uc1Var2.g(false);
        }
        cdb m = cdb.m(ugbVar.H1, 0);
        m.J0 = ugbVar.w0;
        m.K0 = ugbVar.x0;
        if (!ugbVar.B0.i()) {
            ugbVar.L1 = m;
            afb.a(i, m);
            ugbVar.M1 = false;
            if (shcVar != null) {
                shcVar.a(new sfb(this, b));
                return;
            } else {
                ugbVar.J(1, true);
                return;
            }
        }
        ugbVar.H1 = null;
        if (ugbVar.B0.l(m)) {
            cdb a = cdb.a(ugbVar.B0.getLayout(), ugbVar.B0.getContent());
            ugbVar.L1 = a;
            afb.a(i, a);
            ugbVar.M1 = false;
            if (shcVar != null) {
                shcVar.a(null);
            }
        } else if (shcVar != null) {
            shcVar.a(null);
        }
        ugbVar.m0(true);
    }
}
