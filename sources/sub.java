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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class sub implements mn9 {
    public final /* synthetic */ svb a;

    public sub(svb svbVar) {
        this.a = svbVar;
    }

    public final void a() {
        bsb a;
        svb svbVar = this.a;
        ArrayList<bsb> content = svbVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            svbVar.O1 = a;
        } else {
            a = bsb.a(svbVar.E0.getLayout(), svbVar.E0.getContent());
            svbVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        svbVar.S1 = i;
        pub pubVar = svbVar.U0;
        if (pubVar != null) {
            pubVar.a(i);
        }
        ytb.a(svbVar.c, svbVar.O1);
        svbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        svb svbVar = this.a;
        yub yubVar = svbVar.F0;
        if (yubVar == null || svbVar.W1 || svbVar.T1 || !yubVar.isInited()) {
            return;
        }
        svb svbVar2 = this.a;
        if (svbVar2.j0 == 0) {
            ws5 ws5Var = svbVar2.q1;
            if (ws5Var != null) {
                ws5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                svb svbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) svbVar3.y2.get(svbVar3.x2)).commit();
            }
            this.a.F0.switchCamera();
            pq7.f1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            nt4 nt4Var = this.a.s;
            if (q0) {
                nt4Var.c(null);
            } else {
                nt4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        svb svbVar = this.a;
        if (svbVar.j0 != 0 || svbVar.T1 || svbVar.U1) {
            return;
        }
        Activity activity = svbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, j38.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, j38.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            svbVar.d(true);
        }
    }

    public final void d() {
        yub yubVar;
        svb svbVar = this.a;
        if (svbVar.T1 || svbVar.W1 || svbVar.j0 != 0 || (yubVar = svbVar.F0) == null || !yubVar.isInited()) {
            return;
        }
        svbVar.a1.f(true);
        File file = svbVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            svbVar.K1 = null;
        }
        lf1 lf1Var = svbVar.G0;
        if (lf1Var != null) {
            lf1Var.g(true);
        }
        svbVar.K1 = bsb.w(svbVar.c, "jpg");
        svbVar.T1 = true;
        svbVar.n();
        byte b = 0;
        svbVar.g2 = false;
        if (svbVar.F0.isFrontface() && svbVar.x2 == 1) {
            svbVar.o();
        }
        if (!svbVar.q0()) {
            h(null);
            return;
        }
        nt4 nt4Var = svbVar.s;
        fz9 fz9Var = new fz9(this, (byte) 22);
        nt4Var.h(nt4Var.p);
        nt4Var.e(1.0f, 320L, new it4(nt4Var, fz9Var, b));
    }

    public final void e(boolean z) {
        svb svbVar = this.a;
        if (svbVar.V1 || !svbVar.U1) {
            return;
        }
        svbVar.V1 = true;
        cn.h3(new qub(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        yub yubVar;
        svb svbVar = this.a;
        if (svbVar.U1 || svbVar.V1 || svbVar.W1 || svbVar.j0 != 0 || (yubVar = svbVar.F0) == null || yubVar.getCameraSession() == null) {
            return;
        }
        ws5 ws5Var = svbVar.p1;
        if (ws5Var != null) {
            ws5Var.f(true);
        }
        ws5 ws5Var2 = svbVar.q1;
        if (ws5Var2 != null) {
            ws5Var2.f(true);
        }
        svbVar.a1.f(true);
        svbVar.U1 = true;
        lf1 lf1Var = svbVar.G0;
        if (lf1Var != null) {
            lf1Var.g(true);
        }
        File file = svbVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            svbVar.K1 = null;
        }
        svbVar.K1 = bsb.w(svbVar.c, "mp4");
        svbVar.n();
        svbVar.g2 = false;
        if (svbVar.F0.isFrontface() && svbVar.x2 == 1) {
            svbVar.o();
        }
        if (svbVar.q0()) {
            svbVar.s.c(new rub(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        svb svbVar = this.a;
        if (svbVar.F0 != null) {
            CameraController.getInstance().recordVideo(svbVar.F0.getCameraSessionObject(), svbVar.K1, false, new wka(this, (byte) 27), new rub(this, runnable, z), svbVar.F0, true);
            if (svbVar.S1 != 1) {
                svbVar.S1 = 1;
                svbVar.M0.a(false, true);
                svbVar.i0(svbVar.S1 == 1, true);
                svbVar.U0.a(svbVar.S1);
                nn9 nn9Var = svbVar.S0;
                boolean z2 = svbVar.S1 == 1;
                nn9Var.r0 = -1.0f;
                nn9Var.s0 = z2;
                nn9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(kyc kycVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        svb svbVar = this.a;
        int i = svbVar.c;
        byte b = 1;
        if (!svbVar.q0()) {
            svbVar.F0.startTakePictureAnimation(true);
        }
        if ((svbVar.F0.isDual() && TextUtils.equals(svbVar.F0.getCameraSession().getCurrentFlashMode(), "off")) || svbVar.E0.i()) {
            if (!svbVar.E0.i()) {
                svbVar.F0.pauseAsTakingPicture();
            }
            Bitmap bitmap = svbVar.F0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(svbVar.K1.getAbsoluteFile());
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
                tk4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            lf1 lf1Var = svbVar.G0;
            if (lf1Var != null) {
                lf1Var.g(true);
            }
            svbVar.T1 = CameraController.getInstance().takePicture(svbVar.K1, true, svbVar.F0.getCameraSessionObject(), new vh9(this, kycVar, (byte) 25));
            return;
        }
        svbVar.T1 = false;
        lf1 lf1Var2 = svbVar.G0;
        if (lf1Var2 != null) {
            lf1Var2.g(false);
        }
        bsb m = bsb.m(svbVar.K1, 0);
        m.J0 = svbVar.z0;
        m.K0 = svbVar.A0;
        if (!svbVar.E0.i()) {
            svbVar.O1 = m;
            ytb.a(i, m);
            svbVar.P1 = false;
            if (kycVar != null) {
                kycVar.a(new qub(this, b));
                return;
            } else {
                svbVar.J(1, true);
                return;
            }
        }
        svbVar.K1 = null;
        if (svbVar.E0.l(m)) {
            bsb a = bsb.a(svbVar.E0.getLayout(), svbVar.E0.getContent());
            svbVar.O1 = a;
            ytb.a(i, a);
            svbVar.P1 = false;
            if (kycVar != null) {
                kycVar.a(null);
            }
        } else if (kycVar != null) {
            kycVar.a(null);
        }
        svbVar.m0(true);
    }
}
