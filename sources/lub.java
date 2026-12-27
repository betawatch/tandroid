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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lub implements gn9 {
    public final /* synthetic */ lvb a;

    public lub(lvb lvbVar) {
        this.a = lvbVar;
    }

    public final void a() {
        urb a;
        lvb lvbVar = this.a;
        ArrayList<urb> content = lvbVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            lvbVar.O1 = a;
        } else {
            a = urb.a(lvbVar.E0.getLayout(), lvbVar.E0.getContent());
            lvbVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        lvbVar.S1 = i;
        iub iubVar = lvbVar.U0;
        if (iubVar != null) {
            iubVar.a(i);
        }
        rtb.a(lvbVar.c, lvbVar.O1);
        lvbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        lvb lvbVar = this.a;
        rub rubVar = lvbVar.F0;
        if (rubVar == null || lvbVar.W1 || lvbVar.T1 || !rubVar.isInited()) {
            return;
        }
        lvb lvbVar2 = this.a;
        if (lvbVar2.j0 == 0) {
            ns5 ns5Var = lvbVar2.q1;
            if (ns5Var != null) {
                ns5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                lvb lvbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) lvbVar3.y2.get(lvbVar3.x2)).commit();
            }
            this.a.F0.switchCamera();
            kq7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            gt4 gt4Var = this.a.s;
            if (q0) {
                gt4Var.c(null);
            } else {
                gt4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        lvb lvbVar = this.a;
        if (lvbVar.j0 != 0 || lvbVar.T1 || lvbVar.U1) {
            return;
        }
        Activity activity = lvbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, e38.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, e38.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            lvbVar.d(true);
        }
    }

    public final void d() {
        rub rubVar;
        lvb lvbVar = this.a;
        if (lvbVar.T1 || lvbVar.W1 || lvbVar.j0 != 0 || (rubVar = lvbVar.F0) == null || !rubVar.isInited()) {
            return;
        }
        lvbVar.a1.f(true);
        File file = lvbVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            lvbVar.K1 = null;
        }
        ff1 ff1Var = lvbVar.G0;
        if (ff1Var != null) {
            ff1Var.g(true);
        }
        lvbVar.K1 = urb.w(lvbVar.c, "jpg");
        lvbVar.T1 = true;
        lvbVar.n();
        byte b = 0;
        lvbVar.g2 = false;
        if (lvbVar.F0.isFrontface() && lvbVar.x2 == 1) {
            lvbVar.o();
        }
        if (!lvbVar.q0()) {
            h(null);
            return;
        }
        gt4 gt4Var = lvbVar.s;
        rx9 rx9Var = new rx9(this, (byte) 22);
        gt4Var.h(gt4Var.p);
        gt4Var.e(1.0f, 320L, new bt4(gt4Var, rx9Var, b));
    }

    public final void e(boolean z) {
        lvb lvbVar = this.a;
        if (lvbVar.V1 || !lvbVar.U1) {
            return;
        }
        lvbVar.V1 = true;
        an.i3(new jub(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        rub rubVar;
        lvb lvbVar = this.a;
        if (lvbVar.U1 || lvbVar.V1 || lvbVar.W1 || lvbVar.j0 != 0 || (rubVar = lvbVar.F0) == null || rubVar.getCameraSession() == null) {
            return;
        }
        ns5 ns5Var = lvbVar.p1;
        if (ns5Var != null) {
            ns5Var.f(true);
        }
        ns5 ns5Var2 = lvbVar.q1;
        if (ns5Var2 != null) {
            ns5Var2.f(true);
        }
        lvbVar.a1.f(true);
        lvbVar.U1 = true;
        ff1 ff1Var = lvbVar.G0;
        if (ff1Var != null) {
            ff1Var.g(true);
        }
        File file = lvbVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            lvbVar.K1 = null;
        }
        lvbVar.K1 = urb.w(lvbVar.c, "mp4");
        lvbVar.n();
        lvbVar.g2 = false;
        if (lvbVar.F0.isFrontface() && lvbVar.x2 == 1) {
            lvbVar.o();
        }
        if (lvbVar.q0()) {
            lvbVar.s.c(new kub(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        lvb lvbVar = this.a;
        if (lvbVar.F0 != null) {
            CameraController.getInstance().recordVideo(lvbVar.F0.getCameraSessionObject(), lvbVar.K1, false, new qha(this, (byte) 28), new kub(this, runnable, z), lvbVar.F0, true);
            if (lvbVar.S1 != 1) {
                lvbVar.S1 = 1;
                lvbVar.M0.a(false, true);
                lvbVar.i0(lvbVar.S1 == 1, true);
                lvbVar.U0.a(lvbVar.S1);
                hn9 hn9Var = lvbVar.S0;
                boolean z2 = lvbVar.S1 == 1;
                hn9Var.r0 = -1.0f;
                hn9Var.s0 = z2;
                hn9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(qhe qheVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        lvb lvbVar = this.a;
        int i = lvbVar.c;
        byte b = 1;
        if (!lvbVar.q0()) {
            lvbVar.F0.startTakePictureAnimation(true);
        }
        if ((lvbVar.F0.isDual() && TextUtils.equals(lvbVar.F0.getCameraSession().getCurrentFlashMode(), "off")) || lvbVar.E0.i()) {
            if (!lvbVar.E0.i()) {
                lvbVar.F0.pauseAsTakingPicture();
            }
            Bitmap bitmap = lvbVar.F0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(lvbVar.K1.getAbsoluteFile());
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
                mk4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            ff1 ff1Var = lvbVar.G0;
            if (ff1Var != null) {
                ff1Var.g(true);
            }
            lvbVar.T1 = CameraController.getInstance().takePicture(lvbVar.K1, true, lvbVar.F0.getCameraSessionObject(), new pu9(this, qheVar, (byte) 24));
            return;
        }
        lvbVar.T1 = false;
        ff1 ff1Var2 = lvbVar.G0;
        if (ff1Var2 != null) {
            ff1Var2.g(false);
        }
        urb m = urb.m(lvbVar.K1, 0);
        m.J0 = lvbVar.z0;
        m.K0 = lvbVar.A0;
        if (!lvbVar.E0.i()) {
            lvbVar.O1 = m;
            rtb.a(i, m);
            lvbVar.P1 = false;
            if (qheVar != null) {
                qheVar.a(new jub(this, b));
                return;
            } else {
                lvbVar.J(1, true);
                return;
            }
        }
        lvbVar.K1 = null;
        if (lvbVar.E0.l(m)) {
            urb a = urb.a(lvbVar.E0.getLayout(), lvbVar.E0.getContent());
            lvbVar.O1 = a;
            rtb.a(i, a);
            lvbVar.P1 = false;
            if (qheVar != null) {
                qheVar.a(null);
            }
        } else if (qheVar != null) {
            qheVar.a(null);
        }
        lvbVar.m0(true);
    }
}
