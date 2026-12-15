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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ukb implements ue9 {
    public final /* synthetic */ ulb a;

    public ukb(ulb ulbVar) {
        this.a = ulbVar;
    }

    public final void a() {
        dib a;
        ulb ulbVar = this.a;
        ArrayList<dib> content = ulbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            ulbVar.L1 = a;
        } else {
            a = dib.a(ulbVar.B0.getLayout(), ulbVar.B0.getContent());
            ulbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        ulbVar.P1 = i;
        rkb rkbVar = ulbVar.R0;
        if (rkbVar != null) {
            rkbVar.a(i);
        }
        akb.a(ulbVar.c, ulbVar.L1);
        ulbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        ulb ulbVar = this.a;
        zkb zkbVar = ulbVar.C0;
        if (zkbVar == null || ulbVar.T1 || ulbVar.Q1 || !zkbVar.isInited()) {
            return;
        }
        ulb ulbVar2 = this.a;
        if (ulbVar2.g0 == 0) {
            um5 um5Var = ulbVar2.n1;
            if (um5Var != null) {
                um5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                ulb ulbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) ulbVar3.v2.get(ulbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            lj7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            oo4 oo4Var = this.a.s;
            if (q0) {
                oo4Var.c(null);
            } else {
                oo4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        ulb ulbVar = this.a;
        if (ulbVar.g0 != 0 || ulbVar.Q1 || ulbVar.R1) {
            return;
        }
        Activity activity = ulbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, rv7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, rv7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            ulbVar.d(true);
        }
    }

    public final void d() {
        zkb zkbVar;
        ulb ulbVar = this.a;
        if (ulbVar.Q1 || ulbVar.T1 || ulbVar.g0 != 0 || (zkbVar = ulbVar.C0) == null || !zkbVar.isInited()) {
            return;
        }
        ulbVar.X0.f(true);
        File file = ulbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            ulbVar.H1 = null;
        }
        ud1 ud1Var = ulbVar.D0;
        if (ud1Var != null) {
            ud1Var.h(true);
        }
        ulbVar.H1 = dib.w(ulbVar.c, "jpg");
        ulbVar.Q1 = true;
        ulbVar.n();
        byte b = 0;
        ulbVar.d2 = false;
        if (ulbVar.C0.isFrontface() && ulbVar.u2 == 1) {
            ulbVar.o();
        }
        if (!ulbVar.q0()) {
            h(null);
            return;
        }
        oo4 oo4Var = ulbVar.s;
        hp9 hp9Var = new hp9(this, (byte) 20);
        oo4Var.h(oo4Var.p);
        oo4Var.e(1.0f, 320L, new jo4(oo4Var, hp9Var, b));
    }

    public final void e(boolean z) {
        ulb ulbVar = this.a;
        if (ulbVar.S1 || !ulbVar.R1) {
            return;
        }
        ulbVar.S1 = true;
        bm.g3(new skb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        zkb zkbVar;
        ulb ulbVar = this.a;
        if (ulbVar.R1 || ulbVar.S1 || ulbVar.T1 || ulbVar.g0 != 0 || (zkbVar = ulbVar.C0) == null || zkbVar.getCameraSession() == null) {
            return;
        }
        um5 um5Var = ulbVar.m1;
        if (um5Var != null) {
            um5Var.f(true);
        }
        um5 um5Var2 = ulbVar.n1;
        if (um5Var2 != null) {
            um5Var2.f(true);
        }
        ulbVar.X0.f(true);
        ulbVar.R1 = true;
        ud1 ud1Var = ulbVar.D0;
        if (ud1Var != null) {
            ud1Var.h(true);
        }
        File file = ulbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            ulbVar.H1 = null;
        }
        ulbVar.H1 = dib.w(ulbVar.c, "mp4");
        ulbVar.n();
        ulbVar.d2 = false;
        if (ulbVar.C0.isFrontface() && ulbVar.u2 == 1) {
            ulbVar.o();
        }
        if (ulbVar.q0()) {
            ulbVar.s.c(new tkb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        ulb ulbVar = this.a;
        if (ulbVar.C0 != null) {
            CameraController.getInstance().recordVideo(ulbVar.C0.getCameraSessionObject(), ulbVar.H1, false, new mpa(this, (byte) 21), new tkb(this, runnable, z), ulbVar.C0, true);
            if (ulbVar.P1 != 1) {
                ulbVar.P1 = 1;
                ulbVar.J0.a(false, true);
                ulbVar.i0(ulbVar.P1 == 1, true);
                ulbVar.R0.a(ulbVar.P1);
                ve9 ve9Var = ulbVar.P0;
                boolean z2 = ulbVar.P1 == 1;
                ve9Var.o0 = -1.0f;
                ve9Var.p0 = z2;
                ve9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(xmc xmcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        ulb ulbVar = this.a;
        int i = ulbVar.c;
        byte b = 1;
        if (!ulbVar.q0()) {
            ulbVar.C0.startTakePictureAnimation(true);
        }
        if ((ulbVar.C0.isDual() && TextUtils.equals(ulbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || ulbVar.B0.i()) {
            if (!ulbVar.B0.i()) {
                ulbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = ulbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(ulbVar.H1.getAbsoluteFile());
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
                bg4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            ud1 ud1Var = ulbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            ulbVar.Q1 = CameraController.getInstance().takePicture(ulbVar.H1, true, ulbVar.C0.getCameraSessionObject(), new to9(this, xmcVar, (byte) 19));
            return;
        }
        ulbVar.Q1 = false;
        ud1 ud1Var2 = ulbVar.D0;
        if (ud1Var2 != null) {
            ud1Var2.h(false);
        }
        dib m = dib.m(ulbVar.H1, 0);
        m.J0 = ulbVar.w0;
        m.K0 = ulbVar.x0;
        if (!ulbVar.B0.i()) {
            ulbVar.L1 = m;
            akb.a(i, m);
            ulbVar.M1 = false;
            if (xmcVar != null) {
                xmcVar.a(new skb(this, b));
                return;
            } else {
                ulbVar.J(1, true);
                return;
            }
        }
        ulbVar.H1 = null;
        if (ulbVar.B0.l(m)) {
            dib a = dib.a(ulbVar.B0.getLayout(), ulbVar.B0.getContent());
            ulbVar.L1 = a;
            akb.a(i, a);
            ulbVar.M1 = false;
            if (xmcVar != null) {
                xmcVar.a(null);
            }
        } else if (xmcVar != null) {
            xmcVar.a(null);
        }
        ulbVar.m0(true);
    }
}
