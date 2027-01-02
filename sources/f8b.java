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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class f8b implements t69 {
    public final /* synthetic */ e9b a;

    public f8b(e9b e9bVar) {
        this.a = e9bVar;
    }

    public final void a() {
        s5b a;
        e9b e9bVar = this.a;
        ArrayList<s5b> content = e9bVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            e9bVar.O1 = a;
        } else {
            a = s5b.a(e9bVar.E0.getLayout(), e9bVar.E0.getContent());
            e9bVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        e9bVar.S1 = i;
        c8b c8bVar = e9bVar.U0;
        if (c8bVar != null) {
            c8bVar.a(i);
        }
        la1.a(e9bVar.c, e9bVar.O1);
        e9bVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        e9b e9bVar = this.a;
        k8b k8bVar = e9bVar.F0;
        if (k8bVar == null || e9bVar.W1 || e9bVar.T1 || !k8bVar.isInited()) {
            return;
        }
        e9b e9bVar2 = this.a;
        if (e9bVar2.j0 == 0) {
            yh5 yh5Var = e9bVar2.q1;
            if (yh5Var != null) {
                yh5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                e9b e9bVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) e9bVar3.y2.get(e9bVar3.x2)).commit();
            }
            this.a.F0.switchCamera();
            rd7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            dl4 dl4Var = this.a.s;
            if (q0) {
                dl4Var.c(null);
            } else {
                dl4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        e9b e9bVar = this.a;
        if (e9bVar.j0 != 0 || e9bVar.T1 || e9bVar.U1) {
            return;
        }
        Activity activity = e9bVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, jq7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, jq7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            e9bVar.d(true);
        }
    }

    public final void d() {
        k8b k8bVar;
        e9b e9bVar = this.a;
        if (e9bVar.T1 || e9bVar.W1 || e9bVar.j0 != 0 || (k8bVar = e9bVar.F0) == null || !k8bVar.isInited()) {
            return;
        }
        e9bVar.a1.f(true);
        File file = e9bVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            e9bVar.K1 = null;
        }
        e09 e09Var = e9bVar.G0;
        if (e09Var != null) {
            e09Var.f(true);
        }
        e9bVar.K1 = s5b.w(e9bVar.c, "jpg");
        e9bVar.T1 = true;
        e9bVar.n();
        byte b = 0;
        e9bVar.g2 = false;
        if (e9bVar.F0.isFrontface() && e9bVar.x2 == 1) {
            e9bVar.o();
        }
        if (!e9bVar.q0()) {
            h(null);
            return;
        }
        dl4 dl4Var = e9bVar.s;
        tg9 tg9Var = new tg9(this, (byte) 22);
        dl4Var.h(dl4Var.p);
        dl4Var.e(1.0f, 320L, new yk4(dl4Var, tg9Var, b));
    }

    public final void e(boolean z) {
        e9b e9bVar = this.a;
        if (e9bVar.V1 || !e9bVar.U1) {
            return;
        }
        e9bVar.V1 = true;
        pm.i3(new d8b(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        k8b k8bVar;
        e9b e9bVar = this.a;
        if (e9bVar.U1 || e9bVar.V1 || e9bVar.W1 || e9bVar.j0 != 0 || (k8bVar = e9bVar.F0) == null || k8bVar.getCameraSession() == null) {
            return;
        }
        yh5 yh5Var = e9bVar.p1;
        if (yh5Var != null) {
            yh5Var.f(true);
        }
        yh5 yh5Var2 = e9bVar.q1;
        if (yh5Var2 != null) {
            yh5Var2.f(true);
        }
        e9bVar.a1.f(true);
        e9bVar.U1 = true;
        e09 e09Var = e9bVar.G0;
        if (e09Var != null) {
            e09Var.f(true);
        }
        File file = e9bVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            e9bVar.K1 = null;
        }
        e9bVar.K1 = s5b.w(e9bVar.c, "mp4");
        e9bVar.n();
        e9bVar.g2 = false;
        if (e9bVar.F0.isFrontface() && e9bVar.x2 == 1) {
            e9bVar.o();
        }
        if (e9bVar.q0()) {
            e9bVar.s.c(new e8b(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        e9b e9bVar = this.a;
        if (e9bVar.F0 != null) {
            CameraController.getInstance().recordVideo(e9bVar.F0.getCameraSessionObject(), e9bVar.K1, false, new d4b((Object) this, (byte) 2), new e8b(this, runnable, z), e9bVar.F0, true);
            if (e9bVar.S1 != 1) {
                e9bVar.S1 = 1;
                e9bVar.M0.a(false, true);
                e9bVar.i0(e9bVar.S1 == 1, true);
                e9bVar.U0.a(e9bVar.S1);
                u69 u69Var = e9bVar.S0;
                boolean z2 = e9bVar.S1 == 1;
                u69Var.r0 = -1.0f;
                u69Var.s0 = z2;
                u69Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(xjf xjfVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        e9b e9bVar = this.a;
        int i = e9bVar.c;
        byte b = 1;
        if (!e9bVar.q0()) {
            e9bVar.F0.startTakePictureAnimation(true);
        }
        if ((e9bVar.F0.isDual() && TextUtils.equals(e9bVar.F0.getCameraSession().getCurrentFlashMode(), "off")) || e9bVar.E0.i()) {
            if (!e9bVar.E0.i()) {
                e9bVar.F0.pauseAsTakingPicture();
            }
            Bitmap bitmap = e9bVar.F0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(e9bVar.K1.getAbsoluteFile());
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
                xc4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            e09 e09Var = e9bVar.G0;
            if (e09Var != null) {
                e09Var.f(true);
            }
            e9bVar.T1 = CameraController.getInstance().takePicture(e9bVar.K1, true, e9bVar.F0.getCameraSessionObject(), new qe9(this, xjfVar, (byte) 23));
            return;
        }
        e9bVar.T1 = false;
        e09 e09Var2 = e9bVar.G0;
        if (e09Var2 != null) {
            e09Var2.f(false);
        }
        s5b m = s5b.m(e9bVar.K1, 0);
        m.J0 = e9bVar.z0;
        m.K0 = e9bVar.A0;
        if (!e9bVar.E0.i()) {
            e9bVar.O1 = m;
            la1.a(i, m);
            e9bVar.P1 = false;
            if (xjfVar != null) {
                xjfVar.a(new d8b(this, b));
                return;
            } else {
                e9bVar.J(1, true);
                return;
            }
        }
        e9bVar.K1 = null;
        if (e9bVar.E0.l(m)) {
            s5b a = s5b.a(e9bVar.E0.getLayout(), e9bVar.E0.getContent());
            e9bVar.O1 = a;
            la1.a(i, a);
            e9bVar.P1 = false;
            if (xjfVar != null) {
                xjfVar.a(null);
            }
        } else if (xjfVar != null) {
            xjfVar.a(null);
        }
        e9bVar.m0(true);
    }
}
