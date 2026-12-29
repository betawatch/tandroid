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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class skb implements uf9 {
    public final /* synthetic */ rlb a;

    public skb(rlb rlbVar) {
        this.a = rlbVar;
    }

    public final void a() {
        fib a;
        rlb rlbVar = this.a;
        ArrayList<fib> content = rlbVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            rlbVar.O1 = a;
        } else {
            a = fib.a(rlbVar.E0.getLayout(), rlbVar.E0.getContent());
            rlbVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        rlbVar.S1 = i;
        pkb pkbVar = rlbVar.U0;
        if (pkbVar != null) {
            pkbVar.a(i);
        }
        gb1.a(rlbVar.c, rlbVar.O1);
        rlbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        rlb rlbVar = this.a;
        xkb xkbVar = rlbVar.F0;
        if (xkbVar == null || rlbVar.W1 || rlbVar.T1 || !xkbVar.isInited()) {
            return;
        }
        rlb rlbVar2 = this.a;
        if (rlbVar2.j0 == 0) {
            an5 an5Var = rlbVar2.q1;
            if (an5Var != null) {
                an5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                rlb rlbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) rlbVar3.y2.get(rlbVar3.x2)).commit();
            }
            this.a.F0.switchCamera();
            mk7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            jp4 jp4Var = this.a.s;
            if (q0) {
                jp4Var.c(null);
            } else {
                jp4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        rlb rlbVar = this.a;
        if (rlbVar.j0 != 0 || rlbVar.T1 || rlbVar.U1) {
            return;
        }
        Activity activity = rlbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, ex7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ex7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            rlbVar.d(true);
        }
    }

    public final void d() {
        xkb xkbVar;
        rlb rlbVar = this.a;
        if (rlbVar.T1 || rlbVar.W1 || rlbVar.j0 != 0 || (xkbVar = rlbVar.F0) == null || !xkbVar.isInited()) {
            return;
        }
        rlbVar.a1.f(true);
        File file = rlbVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            rlbVar.K1 = null;
        }
        w89 w89Var = rlbVar.G0;
        if (w89Var != null) {
            w89Var.f(true);
        }
        rlbVar.K1 = fib.w(rlbVar.c, "jpg");
        rlbVar.T1 = true;
        rlbVar.n();
        byte b = 0;
        rlbVar.g2 = false;
        if (rlbVar.F0.isFrontface() && rlbVar.x2 == 1) {
            rlbVar.o();
        }
        if (!rlbVar.q0()) {
            h(null);
            return;
        }
        jp4 jp4Var = rlbVar.s;
        fq9 fq9Var = new fq9(this, (byte) 22);
        jp4Var.h(jp4Var.p);
        jp4Var.e(1.0f, 320L, new ep4(jp4Var, fq9Var, b));
    }

    public final void e(boolean z) {
        rlb rlbVar = this.a;
        if (rlbVar.V1 || !rlbVar.U1) {
            return;
        }
        rlbVar.V1 = true;
        nm.i3(new qkb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        xkb xkbVar;
        rlb rlbVar = this.a;
        if (rlbVar.U1 || rlbVar.V1 || rlbVar.W1 || rlbVar.j0 != 0 || (xkbVar = rlbVar.F0) == null || xkbVar.getCameraSession() == null) {
            return;
        }
        an5 an5Var = rlbVar.p1;
        if (an5Var != null) {
            an5Var.f(true);
        }
        an5 an5Var2 = rlbVar.q1;
        if (an5Var2 != null) {
            an5Var2.f(true);
        }
        rlbVar.a1.f(true);
        rlbVar.U1 = true;
        w89 w89Var = rlbVar.G0;
        if (w89Var != null) {
            w89Var.f(true);
        }
        File file = rlbVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            rlbVar.K1 = null;
        }
        rlbVar.K1 = fib.w(rlbVar.c, "mp4");
        rlbVar.n();
        rlbVar.g2 = false;
        if (rlbVar.F0.isFrontface() && rlbVar.x2 == 1) {
            rlbVar.o();
        }
        if (rlbVar.q0()) {
            rlbVar.s.c(new rkb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        rlb rlbVar = this.a;
        if (rlbVar.F0 != null) {
            CameraController.getInstance().recordVideo(rlbVar.F0.getCameraSessionObject(), rlbVar.K1, false, new w6a(this, (byte) 29), new rkb(this, runnable, z), rlbVar.F0, true);
            if (rlbVar.S1 != 1) {
                rlbVar.S1 = 1;
                rlbVar.M0.a(false, true);
                rlbVar.i0(rlbVar.S1 == 1, true);
                rlbVar.U0.a(rlbVar.S1);
                vf9 vf9Var = rlbVar.S0;
                boolean z2 = rlbVar.S1 == 1;
                vf9Var.r0 = -1.0f;
                vf9Var.s0 = z2;
                vf9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(ubf ubfVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        rlb rlbVar = this.a;
        int i = rlbVar.c;
        byte b = 1;
        if (!rlbVar.q0()) {
            rlbVar.F0.startTakePictureAnimation(true);
        }
        if ((rlbVar.F0.isDual() && TextUtils.equals(rlbVar.F0.getCameraSession().getCurrentFlashMode(), "off")) || rlbVar.E0.i()) {
            if (!rlbVar.E0.i()) {
                rlbVar.F0.pauseAsTakingPicture();
            }
            Bitmap bitmap = rlbVar.F0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(rlbVar.K1.getAbsoluteFile());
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
                ug4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            w89 w89Var = rlbVar.G0;
            if (w89Var != null) {
                w89Var.f(true);
            }
            rlbVar.T1 = CameraController.getInstance().takePicture(rlbVar.K1, true, rlbVar.F0.getCameraSessionObject(), new yn9(this, ubfVar, (byte) 23));
            return;
        }
        rlbVar.T1 = false;
        w89 w89Var2 = rlbVar.G0;
        if (w89Var2 != null) {
            w89Var2.f(false);
        }
        fib m = fib.m(rlbVar.K1, 0);
        m.J0 = rlbVar.z0;
        m.K0 = rlbVar.A0;
        if (!rlbVar.E0.i()) {
            rlbVar.O1 = m;
            gb1.a(i, m);
            rlbVar.P1 = false;
            if (ubfVar != null) {
                ubfVar.a(new qkb(this, b));
                return;
            } else {
                rlbVar.J(1, true);
                return;
            }
        }
        rlbVar.K1 = null;
        if (rlbVar.E0.l(m)) {
            fib a = fib.a(rlbVar.E0.getLayout(), rlbVar.E0.getContent());
            rlbVar.O1 = a;
            gb1.a(i, a);
            rlbVar.P1 = false;
            if (ubfVar != null) {
                ubfVar.a(null);
            }
        } else if (ubfVar != null) {
            ubfVar.a(null);
        }
        rlbVar.m0(true);
    }
}
