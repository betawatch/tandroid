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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class gjb implements yd9 {
    public final /* synthetic */ gkb a;

    public gjb(gkb gkbVar) {
        this.a = gkbVar;
    }

    public final void a() {
        pgb a;
        gkb gkbVar = this.a;
        ArrayList<pgb> content = gkbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            gkbVar.L1 = a;
        } else {
            a = pgb.a(gkbVar.B0.getLayout(), gkbVar.B0.getContent());
            gkbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        gkbVar.P1 = i;
        djb djbVar = gkbVar.R0;
        if (djbVar != null) {
            djbVar.a(i);
        }
        mib.a(gkbVar.c, gkbVar.L1);
        gkbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        gkb gkbVar = this.a;
        ljb ljbVar = gkbVar.C0;
        if (ljbVar == null || gkbVar.T1 || gkbVar.Q1 || !ljbVar.isInited()) {
            return;
        }
        gkb gkbVar2 = this.a;
        if (gkbVar2.g0 == 0) {
            yl5 yl5Var = gkbVar2.n1;
            if (yl5Var != null) {
                yl5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                gkb gkbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) gkbVar3.v2.get(gkbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            xi7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            zn4 zn4Var = this.a.s;
            if (q0) {
                zn4Var.c(null);
            } else {
                zn4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        gkb gkbVar = this.a;
        if (gkbVar.g0 != 0 || gkbVar.Q1 || gkbVar.R1) {
            return;
        }
        Activity activity = gkbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, dv7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, dv7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            gkbVar.d(true);
        }
    }

    public final void d() {
        ljb ljbVar;
        gkb gkbVar = this.a;
        if (gkbVar.Q1 || gkbVar.T1 || gkbVar.g0 != 0 || (ljbVar = gkbVar.C0) == null || !ljbVar.isInited()) {
            return;
        }
        gkbVar.X0.f(true);
        File file = gkbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            gkbVar.H1 = null;
        }
        rd1 rd1Var = gkbVar.D0;
        if (rd1Var != null) {
            rd1Var.g(true);
        }
        gkbVar.H1 = pgb.w(gkbVar.c, "jpg");
        gkbVar.Q1 = true;
        gkbVar.n();
        byte b = 0;
        gkbVar.d2 = false;
        if (gkbVar.C0.isFrontface() && gkbVar.u2 == 1) {
            gkbVar.o();
        }
        if (!gkbVar.q0()) {
            h(null);
            return;
        }
        zn4 zn4Var = gkbVar.s;
        xx9 xx9Var = new xx9(this, (byte) 18);
        zn4Var.h(zn4Var.p);
        zn4Var.e(1.0f, 320L, new un4(zn4Var, xx9Var, b));
    }

    public final void e(boolean z) {
        gkb gkbVar = this.a;
        if (gkbVar.S1 || !gkbVar.R1) {
            return;
        }
        gkbVar.S1 = true;
        bm.g3(new ejb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        ljb ljbVar;
        gkb gkbVar = this.a;
        if (gkbVar.R1 || gkbVar.S1 || gkbVar.T1 || gkbVar.g0 != 0 || (ljbVar = gkbVar.C0) == null || ljbVar.getCameraSession() == null) {
            return;
        }
        yl5 yl5Var = gkbVar.m1;
        if (yl5Var != null) {
            yl5Var.f(true);
        }
        yl5 yl5Var2 = gkbVar.n1;
        if (yl5Var2 != null) {
            yl5Var2.f(true);
        }
        gkbVar.X0.f(true);
        gkbVar.R1 = true;
        rd1 rd1Var = gkbVar.D0;
        if (rd1Var != null) {
            rd1Var.g(true);
        }
        File file = gkbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            gkbVar.H1 = null;
        }
        gkbVar.H1 = pgb.w(gkbVar.c, "mp4");
        gkbVar.n();
        gkbVar.d2 = false;
        if (gkbVar.C0.isFrontface() && gkbVar.u2 == 1) {
            gkbVar.o();
        }
        if (gkbVar.q0()) {
            gkbVar.s.c(new fjb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        gkb gkbVar = this.a;
        if (gkbVar.C0 != null) {
            CameraController.getInstance().recordVideo(gkbVar.C0.getCameraSessionObject(), gkbVar.H1, false, new hoa(this, (byte) 21), new fjb(this, runnable, z), gkbVar.C0, true);
            if (gkbVar.P1 != 1) {
                gkbVar.P1 = 1;
                gkbVar.J0.a(false, true);
                gkbVar.i0(gkbVar.P1 == 1, true);
                gkbVar.R0.a(gkbVar.P1);
                zd9 zd9Var = gkbVar.P0;
                boolean z2 = gkbVar.P1 == 1;
                zd9Var.o0 = -1.0f;
                zd9Var.p0 = z2;
                zd9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(glc glcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        gkb gkbVar = this.a;
        int i = gkbVar.c;
        byte b = 1;
        if (!gkbVar.q0()) {
            gkbVar.C0.startTakePictureAnimation(true);
        }
        if ((gkbVar.C0.isDual() && TextUtils.equals(gkbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || gkbVar.B0.i()) {
            if (!gkbVar.B0.i()) {
                gkbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = gkbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(gkbVar.H1.getAbsoluteFile());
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
                mf4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            rd1 rd1Var = gkbVar.D0;
            if (rd1Var != null) {
                rd1Var.g(true);
            }
            gkbVar.Q1 = CameraController.getInstance().takePicture(gkbVar.H1, true, gkbVar.C0.getCameraSessionObject(), new jp9(this, glcVar, (byte) 17));
            return;
        }
        gkbVar.Q1 = false;
        rd1 rd1Var2 = gkbVar.D0;
        if (rd1Var2 != null) {
            rd1Var2.g(false);
        }
        pgb m = pgb.m(gkbVar.H1, 0);
        m.J0 = gkbVar.w0;
        m.K0 = gkbVar.x0;
        if (!gkbVar.B0.i()) {
            gkbVar.L1 = m;
            mib.a(i, m);
            gkbVar.M1 = false;
            if (glcVar != null) {
                glcVar.a(new ejb(this, b));
                return;
            } else {
                gkbVar.J(1, true);
                return;
            }
        }
        gkbVar.H1 = null;
        if (gkbVar.B0.l(m)) {
            pgb a = pgb.a(gkbVar.B0.getLayout(), gkbVar.B0.getContent());
            gkbVar.L1 = a;
            mib.a(i, a);
            gkbVar.M1 = false;
            if (glcVar != null) {
                glcVar.a(null);
            }
        } else if (glcVar != null) {
            glcVar.a(null);
        }
        gkbVar.m0(true);
    }
}
