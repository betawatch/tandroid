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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class ogb implements db9 {
    public final /* synthetic */ ohb a;

    public ogb(ohb ohbVar) {
        this.a = ohbVar;
    }

    public final void a() {
        wdb a;
        ohb ohbVar = this.a;
        ArrayList<wdb> content = ohbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            ohbVar.L1 = a;
        } else {
            a = wdb.a(ohbVar.B0.getLayout(), ohbVar.B0.getContent());
            ohbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        ohbVar.P1 = i;
        lgb lgbVar = ohbVar.R0;
        if (lgbVar != null) {
            lgbVar.a(i);
        }
        ufb.a(ohbVar.c, ohbVar.L1);
        ohbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        ohb ohbVar = this.a;
        tgb tgbVar = ohbVar.C0;
        if (tgbVar == null || ohbVar.T1 || ohbVar.Q1 || !tgbVar.isInited()) {
            return;
        }
        ohb ohbVar2 = this.a;
        if (ohbVar2.g0 == 0) {
            fk5 fk5Var = ohbVar2.n1;
            if (fk5Var != null) {
                fk5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                ohb ohbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) ohbVar3.v2.get(ohbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            zg7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            jn4 jn4Var = this.a.s;
            if (q0) {
                jn4Var.c(null);
            } else {
                jn4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        ohb ohbVar = this.a;
        if (ohbVar.g0 != 0 || ohbVar.Q1 || ohbVar.R1) {
            return;
        }
        Activity activity = ohbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, es7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, es7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            ohbVar.d(true);
        }
    }

    public final void d() {
        tgb tgbVar;
        ohb ohbVar = this.a;
        if (ohbVar.Q1 || ohbVar.T1 || ohbVar.g0 != 0 || (tgbVar = ohbVar.C0) == null || !tgbVar.isInited()) {
            return;
        }
        ohbVar.X0.f(true);
        File file = ohbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            ohbVar.H1 = null;
        }
        gd1 gd1Var = ohbVar.D0;
        if (gd1Var != null) {
            gd1Var.g(true);
        }
        ohbVar.H1 = wdb.w(ohbVar.c, "jpg");
        ohbVar.Q1 = true;
        ohbVar.n();
        byte b = 0;
        ohbVar.d2 = false;
        if (ohbVar.C0.isFrontface() && ohbVar.u2 == 1) {
            ohbVar.o();
        }
        if (!ohbVar.q0()) {
            h(null);
            return;
        }
        jn4 jn4Var = ohbVar.s;
        bn9 bn9Var = new bn9(this, (byte) 18);
        jn4Var.h(jn4Var.p);
        jn4Var.e(1.0f, 320L, new en4(jn4Var, bn9Var, b));
    }

    public final void e(boolean z) {
        ohb ohbVar = this.a;
        if (ohbVar.S1 || !ohbVar.R1) {
            return;
        }
        ohbVar.S1 = true;
        ol.e3(new mgb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        tgb tgbVar;
        ohb ohbVar = this.a;
        if (ohbVar.R1 || ohbVar.S1 || ohbVar.T1 || ohbVar.g0 != 0 || (tgbVar = ohbVar.C0) == null || tgbVar.getCameraSession() == null) {
            return;
        }
        fk5 fk5Var = ohbVar.m1;
        if (fk5Var != null) {
            fk5Var.f(true);
        }
        fk5 fk5Var2 = ohbVar.n1;
        if (fk5Var2 != null) {
            fk5Var2.f(true);
        }
        ohbVar.X0.f(true);
        ohbVar.R1 = true;
        gd1 gd1Var = ohbVar.D0;
        if (gd1Var != null) {
            gd1Var.g(true);
        }
        File file = ohbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            ohbVar.H1 = null;
        }
        ohbVar.H1 = wdb.w(ohbVar.c, "mp4");
        ohbVar.n();
        ohbVar.d2 = false;
        if (ohbVar.C0.isFrontface() && ohbVar.u2 == 1) {
            ohbVar.o();
        }
        if (ohbVar.q0()) {
            ohbVar.s.c(new ngb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        ohb ohbVar = this.a;
        if (ohbVar.C0 != null) {
            CameraController.getInstance().recordVideo(ohbVar.C0.getCameraSessionObject(), ohbVar.H1, false, new xoa(this, (byte) 20), new ngb(this, runnable, z), ohbVar.C0, true);
            if (ohbVar.P1 != 1) {
                ohbVar.P1 = 1;
                ohbVar.J0.a(false, true);
                ohbVar.i0(ohbVar.P1 == 1, true);
                ohbVar.R0.a(ohbVar.P1);
                eb9 eb9Var = ohbVar.P0;
                boolean z2 = ohbVar.P1 == 1;
                eb9Var.o0 = -1.0f;
                eb9Var.p0 = z2;
                eb9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(qic qicVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        ohb ohbVar = this.a;
        int i = ohbVar.c;
        byte b = 1;
        if (!ohbVar.q0()) {
            ohbVar.C0.startTakePictureAnimation(true);
        }
        if ((ohbVar.C0.isDual() && TextUtils.equals(ohbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || ohbVar.B0.i()) {
            if (!ohbVar.B0.i()) {
                ohbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = ohbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(ohbVar.H1.getAbsoluteFile());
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
                ve4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            gd1 gd1Var = ohbVar.D0;
            if (gd1Var != null) {
                gd1Var.g(true);
            }
            ohbVar.Q1 = CameraController.getInstance().takePicture(ohbVar.H1, true, ohbVar.C0.getCameraSessionObject(), new pw9(this, qicVar, (byte) 16));
            return;
        }
        ohbVar.Q1 = false;
        gd1 gd1Var2 = ohbVar.D0;
        if (gd1Var2 != null) {
            gd1Var2.g(false);
        }
        wdb m = wdb.m(ohbVar.H1, 0);
        m.J0 = ohbVar.w0;
        m.K0 = ohbVar.x0;
        if (!ohbVar.B0.i()) {
            ohbVar.L1 = m;
            ufb.a(i, m);
            ohbVar.M1 = false;
            if (qicVar != null) {
                qicVar.a(new mgb(this, b));
                return;
            } else {
                ohbVar.J(1, true);
                return;
            }
        }
        ohbVar.H1 = null;
        if (ohbVar.B0.l(m)) {
            wdb a = wdb.a(ohbVar.B0.getLayout(), ohbVar.B0.getContent());
            ohbVar.L1 = a;
            ufb.a(i, a);
            ohbVar.M1 = false;
            if (qicVar != null) {
                qicVar.a(null);
            }
        } else if (qicVar != null) {
            qicVar.a(null);
        }
        ohbVar.m0(true);
    }
}
