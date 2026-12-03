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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ngb implements cb9 {
    public final /* synthetic */ nhb a;

    public ngb(nhb nhbVar) {
        this.a = nhbVar;
    }

    public final void a() {
        vdb a;
        nhb nhbVar = this.a;
        ArrayList<vdb> content = nhbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            nhbVar.L1 = a;
        } else {
            a = vdb.a(nhbVar.B0.getLayout(), nhbVar.B0.getContent());
            nhbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        nhbVar.P1 = i;
        kgb kgbVar = nhbVar.R0;
        if (kgbVar != null) {
            kgbVar.a(i);
        }
        tfb.a(nhbVar.c, nhbVar.L1);
        nhbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        nhb nhbVar = this.a;
        sgb sgbVar = nhbVar.C0;
        if (sgbVar == null || nhbVar.T1 || nhbVar.Q1 || !sgbVar.isInited()) {
            return;
        }
        nhb nhbVar2 = this.a;
        if (nhbVar2.g0 == 0) {
            ek5 ek5Var = nhbVar2.n1;
            if (ek5Var != null) {
                ek5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                nhb nhbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) nhbVar3.v2.get(nhbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            yg7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            in4 in4Var = this.a.s;
            if (q0) {
                in4Var.c(null);
            } else {
                in4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        nhb nhbVar = this.a;
        if (nhbVar.g0 != 0 || nhbVar.Q1 || nhbVar.R1) {
            return;
        }
        Activity activity = nhbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, ds7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ds7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            nhbVar.d(true);
        }
    }

    public final void d() {
        sgb sgbVar;
        nhb nhbVar = this.a;
        if (nhbVar.Q1 || nhbVar.T1 || nhbVar.g0 != 0 || (sgbVar = nhbVar.C0) == null || !sgbVar.isInited()) {
            return;
        }
        nhbVar.X0.f(true);
        File file = nhbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            nhbVar.H1 = null;
        }
        gd1 gd1Var = nhbVar.D0;
        if (gd1Var != null) {
            gd1Var.g(true);
        }
        nhbVar.H1 = vdb.w(nhbVar.c, "jpg");
        nhbVar.Q1 = true;
        nhbVar.n();
        byte b = 0;
        nhbVar.d2 = false;
        if (nhbVar.C0.isFrontface() && nhbVar.u2 == 1) {
            nhbVar.o();
        }
        if (!nhbVar.q0()) {
            h(null);
            return;
        }
        in4 in4Var = nhbVar.s;
        an9 an9Var = new an9(this, (byte) 18);
        in4Var.h(in4Var.p);
        in4Var.e(1.0f, 320L, new dn4(in4Var, an9Var, b));
    }

    public final void e(boolean z) {
        nhb nhbVar = this.a;
        if (nhbVar.S1 || !nhbVar.R1) {
            return;
        }
        nhbVar.S1 = true;
        ol.e3(new lgb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        sgb sgbVar;
        nhb nhbVar = this.a;
        if (nhbVar.R1 || nhbVar.S1 || nhbVar.T1 || nhbVar.g0 != 0 || (sgbVar = nhbVar.C0) == null || sgbVar.getCameraSession() == null) {
            return;
        }
        ek5 ek5Var = nhbVar.m1;
        if (ek5Var != null) {
            ek5Var.f(true);
        }
        ek5 ek5Var2 = nhbVar.n1;
        if (ek5Var2 != null) {
            ek5Var2.f(true);
        }
        nhbVar.X0.f(true);
        nhbVar.R1 = true;
        gd1 gd1Var = nhbVar.D0;
        if (gd1Var != null) {
            gd1Var.g(true);
        }
        File file = nhbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            nhbVar.H1 = null;
        }
        nhbVar.H1 = vdb.w(nhbVar.c, "mp4");
        nhbVar.n();
        nhbVar.d2 = false;
        if (nhbVar.C0.isFrontface() && nhbVar.u2 == 1) {
            nhbVar.o();
        }
        if (nhbVar.q0()) {
            nhbVar.s.c(new mgb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        nhb nhbVar = this.a;
        if (nhbVar.C0 != null) {
            CameraController.getInstance().recordVideo(nhbVar.C0.getCameraSessionObject(), nhbVar.H1, false, new woa(this, (byte) 20), new mgb(this, runnable, z), nhbVar.C0, true);
            if (nhbVar.P1 != 1) {
                nhbVar.P1 = 1;
                nhbVar.J0.a(false, true);
                nhbVar.i0(nhbVar.P1 == 1, true);
                nhbVar.R0.a(nhbVar.P1);
                db9 db9Var = nhbVar.P0;
                boolean z2 = nhbVar.P1 == 1;
                db9Var.o0 = -1.0f;
                db9Var.p0 = z2;
                db9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(pic picVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        nhb nhbVar = this.a;
        int i = nhbVar.c;
        byte b = 1;
        if (!nhbVar.q0()) {
            nhbVar.C0.startTakePictureAnimation(true);
        }
        if ((nhbVar.C0.isDual() && TextUtils.equals(nhbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || nhbVar.B0.i()) {
            if (!nhbVar.B0.i()) {
                nhbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = nhbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(nhbVar.H1.getAbsoluteFile());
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
                ue4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            gd1 gd1Var = nhbVar.D0;
            if (gd1Var != null) {
                gd1Var.g(true);
            }
            nhbVar.Q1 = CameraController.getInstance().takePicture(nhbVar.H1, true, nhbVar.C0.getCameraSessionObject(), new ow9(this, picVar, (byte) 16));
            return;
        }
        nhbVar.Q1 = false;
        gd1 gd1Var2 = nhbVar.D0;
        if (gd1Var2 != null) {
            gd1Var2.g(false);
        }
        vdb m = vdb.m(nhbVar.H1, 0);
        m.J0 = nhbVar.w0;
        m.K0 = nhbVar.x0;
        if (!nhbVar.B0.i()) {
            nhbVar.L1 = m;
            tfb.a(i, m);
            nhbVar.M1 = false;
            if (picVar != null) {
                picVar.a(new lgb(this, b));
                return;
            } else {
                nhbVar.J(1, true);
                return;
            }
        }
        nhbVar.H1 = null;
        if (nhbVar.B0.l(m)) {
            vdb a = vdb.a(nhbVar.B0.getLayout(), nhbVar.B0.getContent());
            nhbVar.L1 = a;
            tfb.a(i, a);
            nhbVar.M1 = false;
            if (picVar != null) {
                picVar.a(null);
            }
        } else if (picVar != null) {
            picVar.a(null);
        }
        nhbVar.m0(true);
    }
}
