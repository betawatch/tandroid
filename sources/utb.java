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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class utb implements mm9 {
    public final /* synthetic */ uub a;

    public utb(uub uubVar) {
        this.a = uubVar;
    }

    public final void a() {
        crb a;
        uub uubVar = this.a;
        ArrayList<crb> content = uubVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            uubVar.O1 = a;
        } else {
            a = crb.a(uubVar.E0.getLayout(), uubVar.E0.getContent());
            uubVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        uubVar.S1 = i;
        rtb rtbVar = uubVar.U0;
        if (rtbVar != null) {
            rtbVar.a(i);
        }
        atb.a(uubVar.c, uubVar.O1);
        uubVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        uub uubVar = this.a;
        ztb ztbVar = uubVar.F0;
        if (ztbVar == null || uubVar.W1 || uubVar.T1 || !ztbVar.isInited()) {
            return;
        }
        uub uubVar2 = this.a;
        if (uubVar2.j0 == 0) {
            ss5 ss5Var = uubVar2.q1;
            if (ss5Var != null) {
                ss5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                uub uubVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) uubVar3.y2.get(uubVar3.x2)).commit();
            }
            this.a.F0.switchCamera();
            cq7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            lt4 lt4Var = this.a.s;
            if (q0) {
                lt4Var.c(null);
            } else {
                lt4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        uub uubVar = this.a;
        if (uubVar.j0 != 0 || uubVar.T1 || uubVar.U1) {
            return;
        }
        Activity activity = uubVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, v28.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, v28.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            uubVar.d(true);
        }
    }

    public final void d() {
        ztb ztbVar;
        uub uubVar = this.a;
        if (uubVar.T1 || uubVar.W1 || uubVar.j0 != 0 || (ztbVar = uubVar.F0) == null || !ztbVar.isInited()) {
            return;
        }
        uubVar.a1.f(true);
        File file = uubVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            uubVar.K1 = null;
        }
        jf1 jf1Var = uubVar.G0;
        if (jf1Var != null) {
            jf1Var.g(true);
        }
        uubVar.K1 = crb.w(uubVar.c, "jpg");
        uubVar.T1 = true;
        uubVar.n();
        byte b = 0;
        uubVar.g2 = false;
        if (uubVar.F0.isFrontface() && uubVar.x2 == 1) {
            uubVar.o();
        }
        if (!uubVar.q0()) {
            h(null);
            return;
        }
        lt4 lt4Var = uubVar.s;
        yw9 yw9Var = new yw9(this, (byte) 22);
        lt4Var.h(lt4Var.p);
        lt4Var.e(1.0f, 320L, new gt4(lt4Var, yw9Var, b));
    }

    public final void e(boolean z) {
        uub uubVar = this.a;
        if (uubVar.V1 || !uubVar.U1) {
            return;
        }
        uubVar.V1 = true;
        cn.h3(new stb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        ztb ztbVar;
        uub uubVar = this.a;
        if (uubVar.U1 || uubVar.V1 || uubVar.W1 || uubVar.j0 != 0 || (ztbVar = uubVar.F0) == null || ztbVar.getCameraSession() == null) {
            return;
        }
        ss5 ss5Var = uubVar.p1;
        if (ss5Var != null) {
            ss5Var.f(true);
        }
        ss5 ss5Var2 = uubVar.q1;
        if (ss5Var2 != null) {
            ss5Var2.f(true);
        }
        uubVar.a1.f(true);
        uubVar.U1 = true;
        jf1 jf1Var = uubVar.G0;
        if (jf1Var != null) {
            jf1Var.g(true);
        }
        File file = uubVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            uubVar.K1 = null;
        }
        uubVar.K1 = crb.w(uubVar.c, "mp4");
        uubVar.n();
        uubVar.g2 = false;
        if (uubVar.F0.isFrontface() && uubVar.x2 == 1) {
            uubVar.o();
        }
        if (uubVar.q0()) {
            uubVar.s.c(new ttb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        uub uubVar = this.a;
        if (uubVar.F0 != null) {
            CameraController.getInstance().recordVideo(uubVar.F0.getCameraSessionObject(), uubVar.K1, false, new cka(this, (byte) 26), new ttb(this, runnable, z), uubVar.F0, true);
            if (uubVar.S1 != 1) {
                uubVar.S1 = 1;
                uubVar.M0.a(false, true);
                uubVar.i0(uubVar.S1 == 1, true);
                uubVar.U0.a(uubVar.S1);
                nm9 nm9Var = uubVar.S0;
                boolean z2 = uubVar.S1 == 1;
                nm9Var.r0 = -1.0f;
                nm9Var.s0 = z2;
                nm9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(cxc cxcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        uub uubVar = this.a;
        int i = uubVar.c;
        byte b = 1;
        if (!uubVar.q0()) {
            uubVar.F0.startTakePictureAnimation(true);
        }
        if ((uubVar.F0.isDual() && TextUtils.equals(uubVar.F0.getCameraSession().getCurrentFlashMode(), "off")) || uubVar.E0.i()) {
            if (!uubVar.E0.i()) {
                uubVar.F0.pauseAsTakingPicture();
            }
            Bitmap bitmap = uubVar.F0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(uubVar.K1.getAbsoluteFile());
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
                rk4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            jf1 jf1Var = uubVar.G0;
            if (jf1Var != null) {
                jf1Var.g(true);
            }
            uubVar.T1 = CameraController.getInstance().takePicture(uubVar.K1, true, uubVar.F0.getCameraSessionObject(), new ut9(this, cxcVar, (byte) 24));
            return;
        }
        uubVar.T1 = false;
        jf1 jf1Var2 = uubVar.G0;
        if (jf1Var2 != null) {
            jf1Var2.g(false);
        }
        crb m = crb.m(uubVar.K1, 0);
        m.J0 = uubVar.z0;
        m.K0 = uubVar.A0;
        if (!uubVar.E0.i()) {
            uubVar.O1 = m;
            atb.a(i, m);
            uubVar.P1 = false;
            if (cxcVar != null) {
                cxcVar.a(new stb(this, b));
                return;
            } else {
                uubVar.J(1, true);
                return;
            }
        }
        uubVar.K1 = null;
        if (uubVar.E0.l(m)) {
            crb a = crb.a(uubVar.E0.getLayout(), uubVar.E0.getContent());
            uubVar.O1 = a;
            atb.a(i, a);
            uubVar.P1 = false;
            if (cxcVar != null) {
                cxcVar.a(null);
            }
        } else if (cxcVar != null) {
            cxcVar.a(null);
        }
        uubVar.m0(true);
    }
}
