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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class rsb implements sl9 {
    public final /* synthetic */ qtb a;

    public rsb(qtb qtbVar) {
        this.a = qtbVar;
    }

    public final void a() {
        aqb a;
        qtb qtbVar = this.a;
        ArrayList<aqb> content = qtbVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            qtbVar.O1 = a;
        } else {
            a = aqb.a(qtbVar.E0.getLayout(), qtbVar.E0.getContent());
            qtbVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        qtbVar.S1 = i;
        osb osbVar = qtbVar.U0;
        if (osbVar != null) {
            osbVar.a(i);
        }
        wrb.a(qtbVar.c, qtbVar.O1);
        qtbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        qtb qtbVar = this.a;
        wsb wsbVar = qtbVar.F0;
        if (wsbVar == null || qtbVar.W1 || qtbVar.T1 || !wsbVar.isInited()) {
            return;
        }
        qtb qtbVar2 = this.a;
        if (qtbVar2.j0 == 0) {
            pr5 pr5Var = qtbVar2.q1;
            if (pr5Var != null) {
                pr5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                qtb qtbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) qtbVar3.y2.get(qtbVar3.x2)).commit();
            }
            this.a.F0.switchCamera();
            ep7.e1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            hs4 hs4Var = this.a.s;
            if (q0) {
                hs4Var.c(null);
            } else {
                hs4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        qtb qtbVar = this.a;
        if (qtbVar.j0 != 0 || qtbVar.T1 || qtbVar.U1) {
            return;
        }
        Activity activity = qtbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, v18.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, v18.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            qtbVar.d(true);
        }
    }

    public final void d() {
        wsb wsbVar;
        qtb qtbVar = this.a;
        if (qtbVar.T1 || qtbVar.W1 || qtbVar.j0 != 0 || (wsbVar = qtbVar.F0) == null || !wsbVar.isInited()) {
            return;
        }
        qtbVar.a1.f(true);
        File file = qtbVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            qtbVar.K1 = null;
        }
        le1 le1Var = qtbVar.G0;
        if (le1Var != null) {
            le1Var.h(true);
        }
        qtbVar.K1 = aqb.w(qtbVar.c, "jpg");
        qtbVar.T1 = true;
        qtbVar.n();
        byte b = 0;
        qtbVar.g2 = false;
        if (qtbVar.F0.isFrontface() && qtbVar.x2 == 1) {
            qtbVar.o();
        }
        if (!qtbVar.q0()) {
            h(null);
            return;
        }
        hs4 hs4Var = qtbVar.s;
        nx9 nx9Var = new nx9(this, (byte) 19);
        hs4Var.h(hs4Var.p);
        hs4Var.e(1.0f, 320L, new cs4(hs4Var, nx9Var, b));
    }

    public final void e(boolean z) {
        qtb qtbVar = this.a;
        if (qtbVar.V1 || !qtbVar.U1) {
            return;
        }
        qtbVar.V1 = true;
        cm.g3(new psb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        wsb wsbVar;
        qtb qtbVar = this.a;
        if (qtbVar.U1 || qtbVar.V1 || qtbVar.W1 || qtbVar.j0 != 0 || (wsbVar = qtbVar.F0) == null || wsbVar.getCameraSession() == null) {
            return;
        }
        pr5 pr5Var = qtbVar.p1;
        if (pr5Var != null) {
            pr5Var.f(true);
        }
        pr5 pr5Var2 = qtbVar.q1;
        if (pr5Var2 != null) {
            pr5Var2.f(true);
        }
        qtbVar.a1.f(true);
        qtbVar.U1 = true;
        le1 le1Var = qtbVar.G0;
        if (le1Var != null) {
            le1Var.h(true);
        }
        File file = qtbVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            qtbVar.K1 = null;
        }
        qtbVar.K1 = aqb.w(qtbVar.c, "mp4");
        qtbVar.n();
        qtbVar.g2 = false;
        if (qtbVar.F0.isFrontface() && qtbVar.x2 == 1) {
            qtbVar.o();
        }
        if (qtbVar.q0()) {
            qtbVar.s.c(new qsb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        qtb qtbVar = this.a;
        if (qtbVar.F0 != null) {
            CameraController.getInstance().recordVideo(qtbVar.F0.getCameraSessionObject(), qtbVar.K1, false, new uva(this, (byte) 23), new qsb(this, runnable, z), qtbVar.F0, true);
            if (qtbVar.S1 != 1) {
                qtbVar.S1 = 1;
                qtbVar.M0.a(false, true);
                qtbVar.i0(qtbVar.S1 == 1, true);
                qtbVar.U0.a(qtbVar.S1);
                tl9 tl9Var = qtbVar.S0;
                boolean z2 = qtbVar.S1 == 1;
                tl9Var.r0 = -1.0f;
                tl9Var.s0 = z2;
                tl9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(yvc yvcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        qtb qtbVar = this.a;
        int i = qtbVar.c;
        byte b = 1;
        if (!qtbVar.q0()) {
            qtbVar.F0.startTakePictureAnimation(true);
        }
        if ((qtbVar.F0.isDual() && TextUtils.equals(qtbVar.F0.getCameraSession().getCurrentFlashMode(), "off")) || qtbVar.E0.i()) {
            if (!qtbVar.E0.i()) {
                qtbVar.F0.pauseAsTakingPicture();
            }
            Bitmap bitmap = qtbVar.F0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(qtbVar.K1.getAbsoluteFile());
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
                pj4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            le1 le1Var = qtbVar.G0;
            if (le1Var != null) {
                le1Var.h(true);
            }
            qtbVar.T1 = CameraController.getInstance().takePicture(qtbVar.K1, true, qtbVar.F0.getCameraSessionObject(), new tv9(this, yvcVar, (byte) 19));
            return;
        }
        qtbVar.T1 = false;
        le1 le1Var2 = qtbVar.G0;
        if (le1Var2 != null) {
            le1Var2.h(false);
        }
        aqb m = aqb.m(qtbVar.K1, 0);
        m.J0 = qtbVar.z0;
        m.K0 = qtbVar.A0;
        if (!qtbVar.E0.i()) {
            qtbVar.O1 = m;
            wrb.a(i, m);
            qtbVar.P1 = false;
            if (yvcVar != null) {
                yvcVar.a(new psb(this, b));
                return;
            } else {
                qtbVar.J(1, true);
                return;
            }
        }
        qtbVar.K1 = null;
        if (qtbVar.E0.l(m)) {
            aqb a = aqb.a(qtbVar.E0.getLayout(), qtbVar.E0.getContent());
            qtbVar.O1 = a;
            wrb.a(i, a);
            qtbVar.P1 = false;
            if (yvcVar != null) {
                yvcVar.a(null);
            }
        } else if (yvcVar != null) {
            yvcVar.a(null);
        }
        qtbVar.m0(true);
    }
}
