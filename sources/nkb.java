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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class nkb implements re9 {
    public final /* synthetic */ nlb a;

    public nkb(nlb nlbVar) {
        this.a = nlbVar;
    }

    public final void a() {
        whb a;
        nlb nlbVar = this.a;
        ArrayList<whb> content = nlbVar.B0.getContent();
        int i = 0;
        if (content.size() == 1) {
            a = content.get(0);
            nlbVar.L1 = a;
        } else {
            a = whb.a(nlbVar.B0.getLayout(), nlbVar.B0.getContent());
            nlbVar.L1 = a;
        }
        if (a != null && a.K) {
            i = 1;
        }
        nlbVar.P1 = i;
        kkb kkbVar = nlbVar.R0;
        if (kkbVar != null) {
            kkbVar.a(i);
        }
        tjb.a(nlbVar.c, nlbVar.L1);
        nlbVar.J(1, true);
    }

    public final void b() {
        ArrayList arrayList;
        nlb nlbVar = this.a;
        skb skbVar = nlbVar.C0;
        if (skbVar == null || nlbVar.T1 || nlbVar.Q1 || !skbVar.isInited()) {
            return;
        }
        nlb nlbVar2 = this.a;
        if (nlbVar2.g0 == 0) {
            sm5 sm5Var = nlbVar2.n1;
            if (sm5Var != null) {
                sm5Var.f(true);
            }
            if (this.a.q0() && (arrayList = this.a.v2) != null && !arrayList.isEmpty()) {
                nlb nlbVar3 = this.a;
                a.b.getSharedPreferences("camera", 0).edit().putString("flashMode", (String) nlbVar3.v2.get(nlbVar3.u2)).commit();
            }
            this.a.C0.switchCamera();
            ij7.e1().edit().putBoolean("stories_camera", this.a.C0.isFrontface()).apply();
            boolean q0 = this.a.q0();
            mo4 mo4Var = this.a.s;
            if (q0) {
                mo4Var.c(null);
            } else {
                mo4Var.d();
            }
        }
    }

    public final void c() {
        boolean z;
        boolean z2;
        nlb nlbVar = this.a;
        if (nlbVar.g0 != 0 || nlbVar.Q1 || nlbVar.R1) {
            return;
        }
        Activity activity = nlbVar.b;
        if (activity != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                z2 = (activity.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0 && activity.checkSelfPermission("android.permission.READ_MEDIA_VIDEO") == 0) ? false : true;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"}, ov7.y1);
                }
            } else {
                z2 = activity.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") != 0;
                if (z2) {
                    activity.requestPermissions(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ov7.y1);
                }
            }
            z = !z2;
        } else {
            z = true;
        }
        if (z) {
            nlbVar.d(true);
        }
    }

    public final void d() {
        skb skbVar;
        nlb nlbVar = this.a;
        if (nlbVar.Q1 || nlbVar.T1 || nlbVar.g0 != 0 || (skbVar = nlbVar.C0) == null || !skbVar.isInited()) {
            return;
        }
        nlbVar.X0.f(true);
        File file = nlbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            nlbVar.H1 = null;
        }
        ud1 ud1Var = nlbVar.D0;
        if (ud1Var != null) {
            ud1Var.h(true);
        }
        nlbVar.H1 = whb.w(nlbVar.c, "jpg");
        nlbVar.Q1 = true;
        nlbVar.n();
        byte b = 0;
        nlbVar.d2 = false;
        if (nlbVar.C0.isFrontface() && nlbVar.u2 == 1) {
            nlbVar.o();
        }
        if (!nlbVar.q0()) {
            h(null);
            return;
        }
        mo4 mo4Var = nlbVar.s;
        kq9 kq9Var = new kq9(this, (byte) 19);
        mo4Var.h(mo4Var.p);
        mo4Var.e(1.0f, 320L, new ho4(mo4Var, kq9Var, b));
    }

    public final void e(boolean z) {
        nlb nlbVar = this.a;
        if (nlbVar.S1 || !nlbVar.R1) {
            return;
        }
        nlbVar.S1 = true;
        bm.g3(new lkb(this, (byte) 0), z ? 0L : 400L);
    }

    public final void f(Runnable runnable, boolean z) {
        skb skbVar;
        nlb nlbVar = this.a;
        if (nlbVar.R1 || nlbVar.S1 || nlbVar.T1 || nlbVar.g0 != 0 || (skbVar = nlbVar.C0) == null || skbVar.getCameraSession() == null) {
            return;
        }
        sm5 sm5Var = nlbVar.m1;
        if (sm5Var != null) {
            sm5Var.f(true);
        }
        sm5 sm5Var2 = nlbVar.n1;
        if (sm5Var2 != null) {
            sm5Var2.f(true);
        }
        nlbVar.X0.f(true);
        nlbVar.R1 = true;
        ud1 ud1Var = nlbVar.D0;
        if (ud1Var != null) {
            ud1Var.h(true);
        }
        File file = nlbVar.H1;
        if (file != null) {
            try {
                file.delete();
            } catch (Exception unused) {
            }
            nlbVar.H1 = null;
        }
        nlbVar.H1 = whb.w(nlbVar.c, "mp4");
        nlbVar.n();
        nlbVar.d2 = false;
        if (nlbVar.C0.isFrontface() && nlbVar.u2 == 1) {
            nlbVar.o();
        }
        if (nlbVar.q0()) {
            nlbVar.s.c(new mkb(this, z, runnable));
        } else {
            g(runnable, z);
        }
    }

    public final void g(Runnable runnable, boolean z) {
        nlb nlbVar = this.a;
        if (nlbVar.C0 != null) {
            CameraController.getInstance().recordVideo(nlbVar.C0.getCameraSessionObject(), nlbVar.H1, false, new jpa(this, (byte) 21), new mkb(this, runnable, z), nlbVar.C0, true);
            if (nlbVar.P1 != 1) {
                nlbVar.P1 = 1;
                nlbVar.J0.a(false, true);
                nlbVar.i0(nlbVar.P1 == 1, true);
                nlbVar.R0.a(nlbVar.P1);
                se9 se9Var = nlbVar.P0;
                boolean z2 = nlbVar.P1 == 1;
                se9Var.o0 = -1.0f;
                se9Var.p0 = z2;
                se9Var.invalidate();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(qmc qmcVar) {
        boolean z;
        FileOutputStream fileOutputStream;
        nlb nlbVar = this.a;
        int i = nlbVar.c;
        byte b = 1;
        if (!nlbVar.q0()) {
            nlbVar.C0.startTakePictureAnimation(true);
        }
        if ((nlbVar.C0.isDual() && TextUtils.equals(nlbVar.C0.getCameraSession().getCurrentFlashMode(), "off")) || nlbVar.B0.i()) {
            if (!nlbVar.B0.i()) {
                nlbVar.C0.pauseAsTakingPicture();
            }
            Bitmap bitmap = nlbVar.C0.getTextureView().getBitmap();
            try {
                fileOutputStream = new FileOutputStream(nlbVar.H1.getAbsoluteFile());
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
                zf4.g(e, true);
                bitmap.recycle();
                if (z) {
                }
            }
            bitmap.recycle();
        } else {
            z = false;
        }
        if (z) {
            ud1 ud1Var = nlbVar.D0;
            if (ud1Var != null) {
                ud1Var.h(true);
            }
            nlbVar.Q1 = CameraController.getInstance().takePicture(nlbVar.H1, true, nlbVar.C0.getCameraSessionObject(), new qo9(this, qmcVar, (byte) 19));
            return;
        }
        nlbVar.Q1 = false;
        ud1 ud1Var2 = nlbVar.D0;
        if (ud1Var2 != null) {
            ud1Var2.h(false);
        }
        whb m = whb.m(nlbVar.H1, 0);
        m.J0 = nlbVar.w0;
        m.K0 = nlbVar.x0;
        if (!nlbVar.B0.i()) {
            nlbVar.L1 = m;
            tjb.a(i, m);
            nlbVar.M1 = false;
            if (qmcVar != null) {
                qmcVar.a(new lkb(this, b));
                return;
            } else {
                nlbVar.J(1, true);
                return;
            }
        }
        nlbVar.H1 = null;
        if (nlbVar.B0.l(m)) {
            whb a = whb.a(nlbVar.B0.getLayout(), nlbVar.B0.getContent());
            nlbVar.L1 = a;
            tjb.a(i, a);
            nlbVar.M1 = false;
            if (qmcVar != null) {
                qmcVar.a(null);
            }
        } else if (qmcVar != null) {
            qmcVar.a(null);
        }
        nlbVar.m0(true);
    }
}
