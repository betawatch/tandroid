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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class qeb implements h99 {
    public final /* synthetic */ qfb a;

    public qeb(qfb qfbVar) {
        this.a = qfbVar;
    }

    public final void a() {
        zbb a;
        qfb qfbVar = this.a;
        ArrayList<zbb> content = qfbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            qfbVar.L1 = a;
        } else {
            a = zbb.a(qfbVar.B0.getLayout(), qfbVar.B0.getContent());
            qfbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        qfbVar.P1 = i;
        neb nebVar = qfbVar.R0;
        if (nebVar != null) {
            nebVar.a(i);
        }
        wdb.a(qfbVar.c, qfbVar.L1);
        qfbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        qfb qfbVar = this.a;
        veb vebVar = qfbVar.C0;
        if (vebVar == null || qfbVar.T1 || qfbVar.Q1 || !vebVar.isInited()) {
            return;
        }
        qfb qfbVar2 = this.a;
        if (qfbVar2.g0 == 0) {
            ni5 ni5Var = qfbVar2.n1;
            if (ni5Var != null) {
                ni5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                qfb qfbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) qfbVar3.v2.get(qfbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            ef7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            sl4 sl4Var = this.a.s;
            if (q0) {
                sl4Var.c(null);
            } else {
                sl4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        qfb qfbVar = this.a;
        if (qfbVar.g0 != 0 || qfbVar.Q1 || qfbVar.R1) {
            return;
        }
        Activity activity = qfbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, lq7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, lq7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            qfbVar.d(true);
        }
    }

    public final void d() {
        veb vebVar;
        qfb qfbVar = this.a;
        if (qfbVar.Q1 || qfbVar.T1 || qfbVar.g0 != 0 || (vebVar = qfbVar.C0) == null || !vebVar.isInited()) {
            return;
        }
        qfbVar.X0.f(true);
        File file = qfbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            qfbVar.H1 = null;
        }
        jc1 jc1Var = qfbVar.D0;
        if (jc1Var != null) {
            jc1Var.g(true);
        }
        qfbVar.H1 = zbb.w(qfbVar.c, "jpg");
        qfbVar.Q1 = true;
        qfbVar.n();
        byte b = 0;
        qfbVar.d2 = false;
        if (qfbVar.C0.isFrontface() && qfbVar.u2 == 1) {
            qfbVar.o();
        }
        if (!qfbVar.q0()) {
            h(null);
            return;
        }
        sl4 sl4Var = qfbVar.s;
        hl9 hl9Var = new hl9(this, (byte) 18);
        sl4Var.h(sl4Var.p);
        sl4Var.e(1.0f, 320L, new nl4(sl4Var, hl9Var, b));
    }

    public final void e(boolean z) {
        qfb qfbVar = this.a;
        if (qfbVar.S1 || !qfbVar.R1) {
            return;
        }
        qfbVar.S1 = true;
        hl.e3(new oeb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        veb vebVar;
        qfb qfbVar = this.a;
        if (qfbVar.R1 || qfbVar.S1 || qfbVar.T1 || qfbVar.g0 != 0 || (vebVar = qfbVar.C0) == null || vebVar.getCameraSession() == null) {
            return;
        }
        ni5 ni5Var = qfbVar.m1;
        if (ni5Var != null) {
            ni5Var.f(true);
        }
        ni5 ni5Var2 = qfbVar.n1;
        if (ni5Var2 != null) {
            ni5Var2.f(true);
        }
        qfbVar.X0.f(true);
        qfbVar.R1 = true;
        jc1 jc1Var = qfbVar.D0;
        if (jc1Var != null) {
            jc1Var.g(true);
        }
        File file = qfbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            qfbVar.H1 = null;
        }
        qfbVar.H1 = zbb.w(qfbVar.c, "mp4");
        qfbVar.n();
        qfbVar.d2 = false;
        if (qfbVar.C0.isFrontface() && qfbVar.u2 == 1) {
            qfbVar.o();
        }
        if (qfbVar.q0()) {
            qfbVar.s.c(new peb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        qfb qfbVar = this.a;
        if (qfbVar.C0 != null) {
            CameraController.getInstance().recordVideo(qfbVar.C0.getCameraSessionObject(), qfbVar.H1, false, new bna(this, (byte) 20), new peb(this, runnable, z), qfbVar.C0, true);
            if (qfbVar.P1 != 1) {
                qfbVar.P1 = 1;
                qfbVar.J0.a(false, true);
                qfbVar.i0(qfbVar.P1 == 1, true);
                qfbVar.R0.a(qfbVar.P1);
                i99 i99Var = qfbVar.P0;
                boolean z2 = qfbVar.P1 == 1;
                i99Var.o0 = -1.0f;
                i99Var.p0 = z2;
                i99Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(ngc ngcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        qfb qfbVar = this.a;
        int i = qfbVar.c;
        byte b = 1;
        if (!qfbVar.q0()) {
            qfbVar.C0.startTakePictureAnimation(true);
        }
        if ((qfbVar.C0.isDual() && TextUtils.equals(qfbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || qfbVar.B0.i()) {
            if (!qfbVar.B0.i()) {
                qfbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = qfbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(qfbVar.H1.getAbsoluteFile());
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
                ed4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            jc1 jc1Var = qfbVar.D0;
            if (jc1Var != null) {
                jc1Var.g(true);
            }
            qfbVar.Q1 = CameraController.getInstance().takePicture(qfbVar.H1, true, qfbVar.C0.getCameraSessionObject(), new wu9(this, ngcVar, (byte) 16));
            return;
        }
        qfbVar.Q1 = false;
        jc1 jc1Var2 = qfbVar.D0;
        if (jc1Var2 != null) {
            jc1Var2.g(false);
        }
        zbb m = zbb.m(qfbVar.H1, 0);
        m.J0 = qfbVar.w0;
        m.K0 = qfbVar.x0;
        if (!qfbVar.B0.i()) {
            qfbVar.L1 = m;
            wdb.a(i, m);
            qfbVar.M1 = false;
            if (ngcVar != null) {
                ngcVar.a(new oeb(this, b));
                return;
            } else {
                qfbVar.J(1, true);
                return;
            }
        }
        qfbVar.H1 = null;
        if (qfbVar.B0.l(m)) {
            zbb a = zbb.a(qfbVar.B0.getLayout(), qfbVar.B0.getContent());
            qfbVar.L1 = a;
            wdb.a(i, a);
            qfbVar.M1 = false;
            if (ngcVar != null) {
                ngcVar.a(null);
            }
        } else if (ngcVar != null) {
            ngcVar.a(null);
        }
        qfbVar.m0(true);
    }
}
