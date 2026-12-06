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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class kib implements tc9 {
    public final /* synthetic */ kjb a;

    public kib(kjb kjbVar) {
        this.a = kjbVar;
    }

    public final void a() {
        ufb a;
        kjb kjbVar = this.a;
        ArrayList<ufb> content = kjbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            kjbVar.L1 = a;
        } else {
            a = ufb.a(kjbVar.B0.getLayout(), kjbVar.B0.getContent());
            kjbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        kjbVar.P1 = i;
        hib hibVar = kjbVar.R0;
        if (hibVar != null) {
            hibVar.a(i);
        }
        qhb.a(kjbVar.c, kjbVar.L1);
        kjbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        kjb kjbVar = this.a;
        pib pibVar = kjbVar.C0;
        if (pibVar == null || kjbVar.T1 || kjbVar.Q1 || !pibVar.isInited()) {
            return;
        }
        kjb kjbVar2 = this.a;
        if (kjbVar2.g0 == 0) {
            uk5 uk5Var = kjbVar2.n1;
            if (uk5Var != null) {
                uk5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                kjb kjbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) kjbVar3.v2.get(kjbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            qh7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            un4 un4Var = this.a.s;
            if (q0) {
                un4Var.c(null);
            } else {
                un4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        kjb kjbVar = this.a;
        if (kjbVar.g0 != 0 || kjbVar.Q1 || kjbVar.R1) {
            return;
        }
        Activity activity = kjbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, yt7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, yt7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            kjbVar.d(true);
        }
    }

    public final void d() {
        pib pibVar;
        kjb kjbVar = this.a;
        if (kjbVar.Q1 || kjbVar.T1 || kjbVar.g0 != 0 || (pibVar = kjbVar.C0) == null || !pibVar.isInited()) {
            return;
        }
        kjbVar.X0.f(true);
        File file = kjbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            kjbVar.H1 = null;
        }
        md1 md1Var = kjbVar.D0;
        if (md1Var != null) {
            md1Var.g(true);
        }
        kjbVar.H1 = ufb.w(kjbVar.c, "jpg");
        kjbVar.Q1 = true;
        kjbVar.n();
        byte b = 0;
        kjbVar.d2 = false;
        if (kjbVar.C0.isFrontface() && kjbVar.u2 == 1) {
            kjbVar.o();
        }
        if (!kjbVar.q0()) {
            h(null);
            return;
        }
        un4 un4Var = kjbVar.s;
        ax9 ax9Var = new ax9(this, (byte) 17);
        un4Var.h(un4Var.p);
        un4Var.e(1.0f, 320L, new pn4(un4Var, ax9Var, b));
    }

    public final void e(boolean z) {
        kjb kjbVar = this.a;
        if (kjbVar.S1 || !kjbVar.R1) {
            return;
        }
        kjbVar.S1 = true;
        ul.f3(new iib(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        pib pibVar;
        kjb kjbVar = this.a;
        if (kjbVar.R1 || kjbVar.S1 || kjbVar.T1 || kjbVar.g0 != 0 || (pibVar = kjbVar.C0) == null || pibVar.getCameraSession() == null) {
            return;
        }
        uk5 uk5Var = kjbVar.m1;
        if (uk5Var != null) {
            uk5Var.f(true);
        }
        uk5 uk5Var2 = kjbVar.n1;
        if (uk5Var2 != null) {
            uk5Var2.f(true);
        }
        kjbVar.X0.f(true);
        kjbVar.R1 = true;
        md1 md1Var = kjbVar.D0;
        if (md1Var != null) {
            md1Var.g(true);
        }
        File file = kjbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            kjbVar.H1 = null;
        }
        kjbVar.H1 = ufb.w(kjbVar.c, "mp4");
        kjbVar.n();
        kjbVar.d2 = false;
        if (kjbVar.C0.isFrontface() && kjbVar.u2 == 1) {
            kjbVar.o();
        }
        if (kjbVar.q0()) {
            kjbVar.s.c(new jib(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        kjb kjbVar = this.a;
        if (kjbVar.C0 != null) {
            CameraController.getInstance().recordVideo(kjbVar.C0.getCameraSessionObject(), kjbVar.H1, false, new rqa(this, (byte) 20), new jib(this, runnable, z), kjbVar.C0, true);
            if (kjbVar.P1 != 1) {
                kjbVar.P1 = 1;
                kjbVar.J0.a(false, true);
                kjbVar.i0(kjbVar.P1 == 1, true);
                kjbVar.R0.a(kjbVar.P1);
                uc9 uc9Var = kjbVar.P0;
                boolean z2 = kjbVar.P1 == 1;
                uc9Var.o0 = -1.0f;
                uc9Var.p0 = z2;
                uc9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(mkc mkcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        kjb kjbVar = this.a;
        int i = kjbVar.c;
        byte b = 1;
        if (!kjbVar.q0()) {
            kjbVar.C0.startTakePictureAnimation(true);
        }
        if ((kjbVar.C0.isDual() && TextUtils.equals(kjbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || kjbVar.B0.i()) {
            if (!kjbVar.B0.i()) {
                kjbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = kjbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(kjbVar.H1.getAbsoluteFile());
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
                if4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            md1 md1Var = kjbVar.D0;
            if (md1Var != null) {
                md1Var.g(true);
            }
            kjbVar.Q1 = CameraController.getInstance().takePicture(kjbVar.H1, true, kjbVar.C0.getCameraSessionObject(), new iy9(this, mkcVar, (byte) 16));
            return;
        }
        kjbVar.Q1 = false;
        md1 md1Var2 = kjbVar.D0;
        if (md1Var2 != null) {
            md1Var2.g(false);
        }
        ufb m = ufb.m(kjbVar.H1, 0);
        m.J0 = kjbVar.w0;
        m.K0 = kjbVar.x0;
        if (!kjbVar.B0.i()) {
            kjbVar.L1 = m;
            qhb.a(i, m);
            kjbVar.M1 = false;
            if (mkcVar != null) {
                mkcVar.a(new iib(this, b));
                return;
            } else {
                kjbVar.J(1, true);
                return;
            }
        }
        kjbVar.H1 = null;
        if (kjbVar.B0.l(m)) {
            ufb a = ufb.a(kjbVar.B0.getLayout(), kjbVar.B0.getContent());
            kjbVar.L1 = a;
            qhb.a(i, a);
            kjbVar.M1 = false;
            if (mkcVar != null) {
                mkcVar.a(null);
            }
        } else if (mkcVar != null) {
            mkcVar.a(null);
        }
        kjbVar.m0(true);
    }
}
