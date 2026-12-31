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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class odb implements ja9 {
    public final /* synthetic */ neb a;

    public odb(neb nebVar) {
        this.a = nebVar;
    }

    public final void a() {
        bbb a;
        neb nebVar = this.a;
        ArrayList<bbb> content = nebVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            nebVar.O1 = a;
        } else {
            a = bbb.a(nebVar.E0.getLayout(), nebVar.E0.getContent());
            nebVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        nebVar.S1 = i;
        ldb ldbVar = nebVar.U0;
        if (ldbVar != null) {
            ldbVar.a(i);
        }
        ra1.a(nebVar.c, nebVar.O1);
        nebVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        neb nebVar = this.a;
        tdb tdbVar = nebVar.F0;
        if (tdbVar == null || nebVar.W1 || nebVar.T1 || !tdbVar.isInited()) {
            return;
        }
        neb nebVar2 = this.a;
        if (nebVar2.j0 == 0) {
            wj5 wj5Var = nebVar2.q1;
            if (wj5Var != null) {
                wj5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                neb nebVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) nebVar3.y2.get(nebVar3.x2)).commit();
            }
            this.a.F0.switchCamera();
            gg7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            xm4 xm4Var = this.a.s;
            if (q0) {
                xm4Var.c(null);
            } else {
                xm4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        neb nebVar = this.a;
        if (nebVar.j0 != 0 || nebVar.T1 || nebVar.U1) {
            return;
        }
        Activity activity = nebVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, ws7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ws7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            nebVar.d(true);
        }
    }

    public final void d() {
        tdb tdbVar;
        neb nebVar = this.a;
        if (nebVar.T1 || nebVar.W1 || nebVar.j0 != 0 || (tdbVar = nebVar.F0) == null || !tdbVar.isInited()) {
            return;
        }
        nebVar.a1.f(true);
        File file = nebVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            nebVar.K1 = null;
        }
        n39 n39Var = nebVar.G0;
        if (n39Var != null) {
            n39Var.f(true);
        }
        nebVar.K1 = bbb.w(nebVar.c, "jpg");
        nebVar.T1 = true;
        nebVar.n();
        byte b = 0;
        nebVar.g2 = false;
        if (nebVar.F0.isFrontface() && nebVar.x2 == 1) {
            nebVar.o();
        }
        if (!nebVar.q0()) {
            h(null);
            return;
        }
        xm4 xm4Var = nebVar.s;
        pk9 pk9Var = new pk9(this, (byte) 22);
        xm4Var.h(xm4Var.p);
        xm4Var.e(1.0f, 320L, new sm4(xm4Var, pk9Var, b));
    }

    public final void e(boolean z) {
        neb nebVar = this.a;
        if (nebVar.V1 || !nebVar.U1) {
            return;
        }
        nebVar.V1 = true;
        pm.i3(new mdb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        tdb tdbVar;
        neb nebVar = this.a;
        if (nebVar.U1 || nebVar.V1 || nebVar.W1 || nebVar.j0 != 0 || (tdbVar = nebVar.F0) == null || tdbVar.getCameraSession() == null) {
            return;
        }
        wj5 wj5Var = nebVar.p1;
        if (wj5Var != null) {
            wj5Var.f(true);
        }
        wj5 wj5Var2 = nebVar.q1;
        if (wj5Var2 != null) {
            wj5Var2.f(true);
        }
        nebVar.a1.f(true);
        nebVar.U1 = true;
        n39 n39Var = nebVar.G0;
        if (n39Var != null) {
            n39Var.f(true);
        }
        File file = nebVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            nebVar.K1 = null;
        }
        nebVar.K1 = bbb.w(nebVar.c, "mp4");
        nebVar.n();
        nebVar.g2 = false;
        if (nebVar.F0.isFrontface() && nebVar.x2 == 1) {
            nebVar.o();
        }
        if (nebVar.q0()) {
            nebVar.s.c(new ndb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        neb nebVar = this.a;
        if (nebVar.F0 != null) {
            CameraController.getInstance().recordVideo(nebVar.F0.getCameraSessionObject(), nebVar.K1, false, new i9b(this, (byte) 2), new ndb(this, runnable, z), nebVar.F0, true);
            if (nebVar.S1 != 1) {
                nebVar.S1 = 1;
                nebVar.M0.a(false, true);
                nebVar.i0(nebVar.S1 == 1, true);
                nebVar.U0.a(nebVar.S1);
                ka9 ka9Var = nebVar.S0;
                boolean z2 = nebVar.S1 == 1;
                ka9Var.r0 = -1.0f;
                ka9Var.s0 = z2;
                ka9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(yjf yjfVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        neb nebVar = this.a;
        int i = nebVar.c;
        byte b = 1;
        if (!nebVar.q0()) {
            nebVar.F0.startTakePictureAnimation(true);
        }
        if ((nebVar.F0.isDual() && TextUtils.equals(nebVar.F0.getCameraSession().getCurrentFlashMode(), "off")) || nebVar.E0.i()) {
            if (!nebVar.E0.i()) {
                nebVar.F0.pauseAsTakingPicture();
            }
            Bitmap bitmap = nebVar.F0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(nebVar.K1.getAbsoluteFile());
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
                qe4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            n39 n39Var = nebVar.G0;
            if (n39Var != null) {
                n39Var.f(true);
            }
            nebVar.T1 = CameraController.getInstance().takePicture(nebVar.K1, true, nebVar.F0.getCameraSessionObject(), new li9(this, yjfVar, (byte) 23));
            return;
        }
        nebVar.T1 = false;
        n39 n39Var2 = nebVar.G0;
        if (n39Var2 != null) {
            n39Var2.f(false);
        }
        bbb m = bbb.m(nebVar.K1, 0);
        m.J0 = nebVar.z0;
        m.K0 = nebVar.A0;
        if (!nebVar.E0.i()) {
            nebVar.O1 = m;
            ra1.a(i, m);
            nebVar.P1 = false;
            if (yjfVar != null) {
                yjfVar.a(new mdb(this, b));
                return;
            } else {
                nebVar.J(1, true);
                return;
            }
        }
        nebVar.K1 = null;
        if (nebVar.E0.l(m)) {
            bbb a = bbb.a(nebVar.E0.getLayout(), nebVar.E0.getContent());
            nebVar.O1 = a;
            ra1.a(i, a);
            nebVar.P1 = false;
            if (yjfVar != null) {
                yjfVar.a(null);
            }
        } else if (yjfVar != null) {
            yjfVar.a(null);
        }
        nebVar.m0(true);
    }
}
