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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class jdb implements b89 {
    public final /* synthetic */ jeb a;

    public jdb(jeb jebVar) {
        this.a = jebVar;
    }

    public final void a() {
        rab a;
        jeb jebVar = this.a;
        ArrayList<rab> content = jebVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            jebVar.L1 = a;
        } else {
            a = rab.a(jebVar.B0.getLayout(), jebVar.B0.getContent());
            jebVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        jebVar.P1 = i;
        gdb gdbVar = jebVar.R0;
        if (gdbVar != null) {
            gdbVar.a(i);
        }
        qcb.a(jebVar.c, jebVar.L1);
        jebVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        jeb jebVar = this.a;
        odb odbVar = jebVar.C0;
        if (odbVar == null || jebVar.T1 || jebVar.Q1 || !odbVar.isInited()) {
            return;
        }
        jeb jebVar2 = this.a;
        if (jebVar2.g0 == 0) {
            jh5 jh5Var = jebVar2.n1;
            if (jh5Var != null) {
                jh5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                jeb jebVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) jebVar3.v2.get(jebVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            ce7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            nl4 nl4Var = this.a.s;
            if (q0) {
                nl4Var.c(null);
            } else {
                nl4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        jeb jebVar = this.a;
        if (jebVar.g0 != 0 || jebVar.Q1 || jebVar.R1) {
            return;
        }
        Activity activity = jebVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, ep7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ep7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            jebVar.d(true);
        }
    }

    public final void d() {
        odb odbVar;
        jeb jebVar = this.a;
        if (jebVar.Q1 || jebVar.T1 || jebVar.g0 != 0 || (odbVar = jebVar.C0) == null || !odbVar.isInited()) {
            return;
        }
        jebVar.X0.f(true);
        File file = jebVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            jebVar.H1 = null;
        }
        v09 v09Var = jebVar.D0;
        if (v09Var != null) {
            v09Var.f(true);
        }
        jebVar.H1 = rab.w(jebVar.c, "jpg");
        jebVar.Q1 = true;
        jebVar.n();
        byte b = 0;
        jebVar.d2 = false;
        if (jebVar.C0.isFrontface() && jebVar.u2 == 1) {
            jebVar.o();
        }
        if (!jebVar.q0()) {
            h(null);
            return;
        }
        nl4 nl4Var = jebVar.s;
        ak9 ak9Var = new ak9(this, (byte) 18);
        nl4Var.h(nl4Var.p);
        nl4Var.e(1.0f, 320L, new il4(nl4Var, ak9Var, b));
    }

    public final void e(boolean z) {
        jeb jebVar = this.a;
        if (jebVar.S1 || !jebVar.R1) {
            return;
        }
        jebVar.S1 = true;
        gl.e3(new hdb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        odb odbVar;
        jeb jebVar = this.a;
        if (jebVar.R1 || jebVar.S1 || jebVar.T1 || jebVar.g0 != 0 || (odbVar = jebVar.C0) == null || odbVar.getCameraSession() == null) {
            return;
        }
        jh5 jh5Var = jebVar.m1;
        if (jh5Var != null) {
            jh5Var.f(true);
        }
        jh5 jh5Var2 = jebVar.n1;
        if (jh5Var2 != null) {
            jh5Var2.f(true);
        }
        jebVar.X0.f(true);
        jebVar.R1 = true;
        v09 v09Var = jebVar.D0;
        if (v09Var != null) {
            v09Var.f(true);
        }
        File file = jebVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            jebVar.H1 = null;
        }
        jebVar.H1 = rab.w(jebVar.c, "mp4");
        jebVar.n();
        jebVar.d2 = false;
        if (jebVar.C0.isFrontface() && jebVar.u2 == 1) {
            jebVar.o();
        }
        if (jebVar.q0()) {
            jebVar.s.c(new idb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        jeb jebVar = this.a;
        if (jebVar.C0 != null) {
            CameraController.getInstance().recordVideo(jebVar.C0.getCameraSessionObject(), jebVar.H1, false, new qia(this, (byte) 21), new idb(this, runnable, z), jebVar.C0, true);
            if (jebVar.P1 != 1) {
                jebVar.P1 = 1;
                jebVar.J0.a(false, true);
                jebVar.i0(jebVar.P1 == 1, true);
                jebVar.R0.a(jebVar.P1);
                c89 c89Var = jebVar.P0;
                boolean z2 = jebVar.P1 == 1;
                c89Var.o0 = -1.0f;
                c89Var.p0 = z2;
                c89Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(gfc gfcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        jeb jebVar = this.a;
        int i = jebVar.c;
        byte b = 1;
        if (!jebVar.q0()) {
            jebVar.C0.startTakePictureAnimation(true);
        }
        if ((jebVar.C0.isDual() && TextUtils.equals(jebVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || jebVar.B0.i()) {
            if (!jebVar.B0.i()) {
                jebVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = jebVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(jebVar.H1.getAbsoluteFile());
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
                yc4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            v09 v09Var = jebVar.D0;
            if (v09Var != null) {
                v09Var.f(true);
            }
            jebVar.Q1 = CameraController.getInstance().takePicture(jebVar.H1, true, jebVar.C0.getCameraSessionObject(), new tw9(this, gfcVar, (byte) 15));
            return;
        }
        jebVar.Q1 = false;
        v09 v09Var2 = jebVar.D0;
        if (v09Var2 != null) {
            v09Var2.f(false);
        }
        rab m = rab.m(jebVar.H1, 0);
        m.J0 = jebVar.w0;
        m.K0 = jebVar.x0;
        if (!jebVar.B0.i()) {
            jebVar.L1 = m;
            qcb.a(i, m);
            jebVar.M1 = false;
            if (gfcVar != null) {
                gfcVar.a(new hdb(this, b));
                return;
            } else {
                jebVar.J(1, true);
                return;
            }
        }
        jebVar.H1 = null;
        if (jebVar.B0.l(m)) {
            rab a = rab.a(jebVar.B0.getLayout(), jebVar.B0.getContent());
            jebVar.L1 = a;
            qcb.a(i, a);
            jebVar.M1 = false;
            if (gfcVar != null) {
                gfcVar.a(null);
            }
        } else if (gfcVar != null) {
            gfcVar.a(null);
        }
        jebVar.m0(true);
    }
}
