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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class mtb implements hm9 {
    public final /* synthetic */ nub a;

    public mtb(nub nubVar) {
        this.a = nubVar;
    }

    public final void a() {
        vqb a;
        nub nubVar = this.a;
        ArrayList<vqb> content = nubVar.E0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            nubVar.O1 = a;
        } else {
            a = vqb.a(nubVar.E0.getLayout(), nubVar.E0.getContent());
            nubVar.O1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        nubVar.S1 = i;
        jtb jtbVar = nubVar.U0;
        if (jtbVar != null) {
            jtbVar.a(i);
        }
        ssb.a(nubVar.c, nubVar.O1);
        nubVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        nub nubVar = this.a;
        stb stbVar = nubVar.F0;
        if (stbVar == null || nubVar.W1 || nubVar.T1 || !stbVar.isInited()) {
            return;
        }
        nub nubVar2 = this.a;
        if (nubVar2.j0 == 0) {
            ls5 ls5Var = nubVar2.q1;
            if (ls5Var != null) {
                ls5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.y2) != null && !arrayList.isEmpty()) {
                nub nubVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) nubVar3.y2.get(nubVar3.x2)).commit();
            }
            this.a.F0.switchCamera();
            wp7.g1().edit().putBoolean("stories_camera", this.a.F0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            ft4 ft4Var = this.a.s;
            if (q0) {
                ft4Var.c(null);
            } else {
                ft4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        nub nubVar = this.a;
        if (nubVar.j0 != 0 || nubVar.T1 || nubVar.U1) {
            return;
        }
        Activity activity = nubVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, q28.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, q28.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            nubVar.d(true);
        }
    }

    public final void d() {
        stb stbVar;
        nub nubVar = this.a;
        if (nubVar.T1 || nubVar.W1 || nubVar.j0 != 0 || (stbVar = nubVar.F0) == null || !stbVar.isInited()) {
            return;
        }
        nubVar.a1.f(true);
        File file = nubVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            nubVar.K1 = null;
        }
        ef1 ef1Var = nubVar.G0;
        if (ef1Var != null) {
            ef1Var.g(true);
        }
        nubVar.K1 = vqb.w(nubVar.c, "jpg");
        nubVar.T1 = true;
        nubVar.n();
        byte b = 0;
        nubVar.g2 = false;
        if (nubVar.F0.isFrontface() && nubVar.x2 == 1) {
            nubVar.o();
        }
        if (!nubVar.q0()) {
            h(null);
            return;
        }
        ft4 ft4Var = nubVar.s;
        sw9 sw9Var = new sw9(this, (byte) 22);
        ft4Var.h(ft4Var.p);
        ft4Var.e(1.0f, 320L, new at4(ft4Var, sw9Var, b));
    }

    public final void e(boolean z) {
        nub nubVar = this.a;
        if (nubVar.V1 || !nubVar.U1) {
            return;
        }
        nubVar.V1 = true;
        an.i3(new ktb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        stb stbVar;
        nub nubVar = this.a;
        if (nubVar.U1 || nubVar.V1 || nubVar.W1 || nubVar.j0 != 0 || (stbVar = nubVar.F0) == null || stbVar.getCameraSession() == null) {
            return;
        }
        ls5 ls5Var = nubVar.p1;
        if (ls5Var != null) {
            ls5Var.f(true);
        }
        ls5 ls5Var2 = nubVar.q1;
        if (ls5Var2 != null) {
            ls5Var2.f(true);
        }
        nubVar.a1.f(true);
        nubVar.U1 = true;
        ef1 ef1Var = nubVar.G0;
        if (ef1Var != null) {
            ef1Var.g(true);
        }
        File file = nubVar.K1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            nubVar.K1 = null;
        }
        nubVar.K1 = vqb.w(nubVar.c, "mp4");
        nubVar.n();
        nubVar.g2 = false;
        if (nubVar.F0.isFrontface() && nubVar.x2 == 1) {
            nubVar.o();
        }
        if (nubVar.q0()) {
            nubVar.s.c(new ltb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        nub nubVar = this.a;
        if (nubVar.F0 != null) {
            CameraController.getInstance().recordVideo(nubVar.F0.getCameraSessionObject(), nubVar.K1, false, new vja(this, (byte) 26), new ltb(this, runnable, z), nubVar.F0, true);
            if (nubVar.S1 != 1) {
                nubVar.S1 = 1;
                nubVar.M0.a(false, true);
                nubVar.i0(nubVar.S1 == 1, true);
                nubVar.U0.a(nubVar.S1);
                im9 im9Var = nubVar.S0;
                boolean z2 = nubVar.S1 == 1;
                im9Var.r0 = -1.0f;
                im9Var.s0 = z2;
                im9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(ege egeVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        nub nubVar = this.a;
        int i = nubVar.c;
        byte b = 1;
        if (!nubVar.q0()) {
            nubVar.F0.startTakePictureAnimation(true);
        }
        if ((nubVar.F0.isDual() && TextUtils.equals(nubVar.F0.getCameraSession().getCurrentFlashMode(), "off")) || nubVar.E0.i()) {
            if (!nubVar.E0.i()) {
                nubVar.F0.pauseAsTakingPicture();
            }
            Bitmap bitmap = nubVar.F0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(nubVar.K1.getAbsoluteFile());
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
                lk4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            ef1 ef1Var = nubVar.G0;
            if (ef1Var != null) {
                ef1Var.g(true);
            }
            nubVar.T1 = CameraController.getInstance().takePicture(nubVar.K1, true, nubVar.F0.getCameraSessionObject(), new qt9(this, egeVar, (byte) 24));
            return;
        }
        nubVar.T1 = false;
        ef1 ef1Var2 = nubVar.G0;
        if (ef1Var2 != null) {
            ef1Var2.g(false);
        }
        vqb m = vqb.m(nubVar.K1, 0);
        m.J0 = nubVar.z0;
        m.K0 = nubVar.A0;
        if (!nubVar.E0.i()) {
            nubVar.O1 = m;
            ssb.a(i, m);
            nubVar.P1 = false;
            if (egeVar != null) {
                egeVar.a(new ktb(this, b));
                return;
            } else {
                nubVar.J(1, true);
                return;
            }
        }
        nubVar.K1 = null;
        if (nubVar.E0.l(m)) {
            vqb a = vqb.a(nubVar.E0.getLayout(), nubVar.E0.getContent());
            nubVar.O1 = a;
            ssb.a(i, a);
            nubVar.P1 = false;
            if (egeVar != null) {
                egeVar.a(null);
            }
        } else if (egeVar != null) {
            egeVar.a(null);
        }
        nubVar.m0(true);
    }
}
