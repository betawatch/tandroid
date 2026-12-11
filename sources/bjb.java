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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class bjb implements pd9 {
    public final /* synthetic */ bkb a;

    public bjb(bkb bkbVar) {
        this.a = bkbVar;
    }

    public final void a() {
        kgb a;
        bkb bkbVar = this.a;
        ArrayList<kgb> content = bkbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            bkbVar.L1 = a;
        } else {
            a = kgb.a(bkbVar.B0.getLayout(), bkbVar.B0.getContent());
            bkbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        bkbVar.P1 = i;
        yib yibVar = bkbVar.R0;
        if (yibVar != null) {
            yibVar.a(i);
        }
        gib.a(bkbVar.c, bkbVar.L1);
        bkbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        bkb bkbVar = this.a;
        gjb gjbVar = bkbVar.C0;
        if (gjbVar == null || bkbVar.T1 || bkbVar.Q1 || !gjbVar.isInited()) {
            return;
        }
        bkb bkbVar2 = this.a;
        if (bkbVar2.g0 == 0) {
            xl5 xl5Var = bkbVar2.n1;
            if (xl5Var != null) {
                xl5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                bkb bkbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) bkbVar3.v2.get(bkbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            li7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            yn4 yn4Var = this.a.s;
            if (q0) {
                yn4Var.c(null);
            } else {
                yn4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        bkb bkbVar = this.a;
        if (bkbVar.g0 != 0 || bkbVar.Q1 || bkbVar.R1) {
            return;
        }
        Activity activity = bkbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, ru7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ru7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            bkbVar.d(true);
        }
    }

    public final void d() {
        gjb gjbVar;
        bkb bkbVar = this.a;
        if (bkbVar.Q1 || bkbVar.T1 || bkbVar.g0 != 0 || (gjbVar = bkbVar.C0) == null || !gjbVar.isInited()) {
            return;
        }
        bkbVar.X0.f(true);
        File file = bkbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            bkbVar.H1 = null;
        }
        rd1 rd1Var = bkbVar.D0;
        if (rd1Var != null) {
            rd1Var.g(true);
        }
        bkbVar.H1 = kgb.w(bkbVar.c, "jpg");
        bkbVar.Q1 = true;
        bkbVar.n();
        byte b = 0;
        bkbVar.d2 = false;
        if (bkbVar.C0.isFrontface() && bkbVar.u2 == 1) {
            bkbVar.o();
        }
        if (!bkbVar.q0()) {
            h(null);
            return;
        }
        yn4 yn4Var = bkbVar.s;
        ox9 ox9Var = new ox9(this, (byte) 18);
        yn4Var.h(yn4Var.p);
        yn4Var.e(1.0f, 320L, new tn4(yn4Var, ox9Var, b));
    }

    public final void e(boolean z) {
        bkb bkbVar = this.a;
        if (bkbVar.S1 || !bkbVar.R1) {
            return;
        }
        bkbVar.S1 = true;
        am.g3(new zib(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        gjb gjbVar;
        bkb bkbVar = this.a;
        if (bkbVar.R1 || bkbVar.S1 || bkbVar.T1 || bkbVar.g0 != 0 || (gjbVar = bkbVar.C0) == null || gjbVar.getCameraSession() == null) {
            return;
        }
        xl5 xl5Var = bkbVar.m1;
        if (xl5Var != null) {
            xl5Var.f(true);
        }
        xl5 xl5Var2 = bkbVar.n1;
        if (xl5Var2 != null) {
            xl5Var2.f(true);
        }
        bkbVar.X0.f(true);
        bkbVar.R1 = true;
        rd1 rd1Var = bkbVar.D0;
        if (rd1Var != null) {
            rd1Var.g(true);
        }
        File file = bkbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            bkbVar.H1 = null;
        }
        bkbVar.H1 = kgb.w(bkbVar.c, "mp4");
        bkbVar.n();
        bkbVar.d2 = false;
        if (bkbVar.C0.isFrontface() && bkbVar.u2 == 1) {
            bkbVar.o();
        }
        if (bkbVar.q0()) {
            bkbVar.s.c(new ajb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        bkb bkbVar = this.a;
        if (bkbVar.C0 != null) {
            CameraController.getInstance().recordVideo(bkbVar.C0.getCameraSessionObject(), bkbVar.H1, false, new una(this, (byte) 22), new ajb(this, runnable, z), bkbVar.C0, true);
            if (bkbVar.P1 != 1) {
                bkbVar.P1 = 1;
                bkbVar.J0.a(false, true);
                bkbVar.i0(bkbVar.P1 == 1, true);
                bkbVar.R0.a(bkbVar.P1);
                qd9 qd9Var = bkbVar.P0;
                boolean z2 = bkbVar.P1 == 1;
                qd9Var.o0 = -1.0f;
                qd9Var.p0 = z2;
                qd9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(xkc xkcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        bkb bkbVar = this.a;
        int i = bkbVar.c;
        byte b = 1;
        if (!bkbVar.q0()) {
            bkbVar.C0.startTakePictureAnimation(true);
        }
        if ((bkbVar.C0.isDual() && TextUtils.equals(bkbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || bkbVar.B0.i()) {
            if (!bkbVar.B0.i()) {
                bkbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = bkbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(bkbVar.H1.getAbsoluteFile());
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
                lf4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            rd1 rd1Var = bkbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(true);
            }
            bkbVar.Q1 = CameraController.getInstance().takePicture(bkbVar.H1, true, bkbVar.C0.getCameraSessionObject(), new yn9(this, xkcVar, (byte) 17));
            return;
        }
        bkbVar.Q1 = false;
        rd1 rd1Var2 = bkbVar.D0;
        if (rd1Var2 != null) {
            rd1Var2.g(false);
        }
        kgb m = kgb.m(bkbVar.H1, 0);
        m.J0 = bkbVar.w0;
        m.K0 = bkbVar.x0;
        if (!bkbVar.B0.i()) {
            bkbVar.L1 = m;
            gib.a(i, m);
            bkbVar.M1 = false;
            if (xkcVar != null) {
                xkcVar.a(new zib(this, b));
                return;
            } else {
                bkbVar.J(1, true);
                return;
            }
        }
        bkbVar.H1 = null;
        if (bkbVar.B0.l(m)) {
            kgb a = kgb.a(bkbVar.B0.getLayout(), bkbVar.B0.getContent());
            bkbVar.L1 = a;
            gib.a(i, a);
            bkbVar.M1 = false;
            if (xkcVar != null) {
                xkcVar.a(null);
            }
        } else if (xkcVar != null) {
            xkcVar.a(null);
        }
        bkbVar.m0(true);
    }
}
