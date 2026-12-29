// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.os.Bundle;
import android.text.Editable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class bg2 implements q22, bk7 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    @Override // q22
    public final void K0(Object obj) {
        ag2 ag2Var = new ag2(obj, null, true, (byte) 1);
        ag2Var.a2 = (ujd) this.c;
        ag2Var.a.a = (ule) this.d;
        ag2Var.u1 = (j75) this.e;
        ag2Var.p1(this.a);
        ag2Var.N1 = new zf2((w22) this.b, (ni1) this.f, (byte) 1);
        ai0 ai0Var = new ai0();
        ai0Var.a = true;
        ai0Var.e = true;
        ((kj1) this.h).showAsSheet(ag2Var, ai0Var);
    }

    @Override // q22
    public final boolean L1() {
        System.currentTimeMillis();
        return true;
    }

    @Override // q22
    public final boolean Z() {
        return false;
    }

    @Override // bk7
    public final void a() {
        LaunchActivity launchActivity = (LaunchActivity) this.h;
        if (!launchActivity.isFinishing()) {
            qk.r0((e) h50.g(1, launchActivity.h0), null, fj6.M0(2131748717, null), null);
        }
        try {
            ((m66) this.b).run();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // q22
    public final void k(o1 o1Var) {
        o1Var.run();
    }

    @Override // bk7
    public final void r(boolean z) {
        long j = this.a;
        LaunchActivity launchActivity = (LaunchActivity) this.h;
        e eVar = (e) this.d;
        try {
            ((m66) this.b).run();
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (launchActivity.isFinishing()) {
            return;
        }
        if (((String) this.c) == null || !(eVar instanceof yv1) || ((yv1) eVar).a() != j) {
            if (eVar instanceof yv1) {
                yv1 yv1Var = (yv1) eVar;
                if (yv1Var.a() == j && ((Integer) this.e) == null) {
                    nm.F3(5.0f, yv1Var.E0, null);
                    oy0.H.a();
                    ts1 ts1Var = yv1Var.e0;
                    for (int i = 0; i < ts1Var.getChildCount(); i++) {
                        nm.F3(5.0f, ts1Var.getChildAt(i), null);
                    }
                    a actionBar = yv1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        nm.F3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new yv1((Bundle) this.f);
            ((ActionBarLayout) launchActivity.O()).S(eVar);
        }
        nm.i3(new qh7((Object) this, this.c, this.a, (Object) eVar, (byte) 13), 150L);
    }

    @Override // q22
    public final void r1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var = (w22) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = w22Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            bw6 bw6Var = (bw6) selectedPhotos.values().iterator().next();
            String str = bw6Var.h;
            if (str == null) {
                str = bw6Var.I;
            }
            if (str != null) {
                File file = new File(pg4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = nm.f1();
                Bitmap H = zt5.H(str, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                ag2 ag2Var = new ag2(new nxf(file, file, ""), H, false, (byte) 0);
                ag2Var.a2 = (ujd) this.c;
                ag2Var.a.a = (ule) this.d;
                ag2Var.u1 = (j75) this.e;
                ag2Var.q1(false, false, 0.2f);
                ag2Var.p1(this.a);
                ag2Var.N1 = new zf2(w22Var, (ni1) this.f, (byte) 0);
                ai0 ai0Var = new ai0();
                ai0Var.a = true;
                ai0Var.e = true;
                ((kj1) this.h).showAsSheet(ag2Var, ai0Var);
                w22Var.dismiss();
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    @Override // q22
    public final void B0() {
    }

    @Override // q22
    public final void o0() {
    }

    @Override // q22
    public final void V(k2d k2dVar) {
    }

    @Override // q22
    public final void N0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
