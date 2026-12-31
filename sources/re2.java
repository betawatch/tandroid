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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class re2 implements m12, vf7 {
    public long a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object h;

    @Override // m12
    public final boolean G1() {
        System.currentTimeMillis();
        return true;
    }

    @Override // m12
    public final void I0(Object obj) {
        qe2 qe2Var = new qe2(obj, null, true, (byte) 1);
        qe2Var.a2 = (osd) this.c;
        qe2Var.a.a = (wue) this.d;
        qe2Var.u1 = (jt2) this.e;
        qe2Var.p1(this.a);
        qe2Var.N1 = new pe2((s12) this.b, (xh1) this.f, (byte) 1);
        uh0 uh0Var = new uh0();
        uh0Var.a = true;
        uh0Var.e = true;
        ((ti1) this.h).showAsSheet(qe2Var, uh0Var);
    }

    @Override // m12
    public final boolean Z() {
        return false;
    }

    @Override // vf7
    public final void a() {
        LaunchActivity launchActivity = (LaunchActivity) this.h;
        if (!launchActivity.isFinishing()) {
            sk.r0((e) c50.g(1, launchActivity.h0), null, rf6.M0(2131748717, null), null);
        }
        try {
            ((b36) this.b).run();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // vf7
    public final void h() {
        long j = this.a;
        LaunchActivity launchActivity = (LaunchActivity) this.h;
        e eVar = (e) this.d;
        try {
            ((b36) this.b).run();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        if (launchActivity.isFinishing()) {
            return;
        }
        if (((String) this.c) == null || !(eVar instanceof wu1) || ((wu1) eVar).a() != j) {
            if (eVar instanceof wu1) {
                wu1 wu1Var = (wu1) eVar;
                if (wu1Var.a() == j && ((Integer) this.e) == null) {
                    pm.F3(5.0f, wu1Var.E0, null);
                    dy0.H.a();
                    xr1 xr1Var = wu1Var.e0;
                    for (int i = 0; i < xr1Var.getChildCount(); i++) {
                        pm.F3(5.0f, xr1Var.getChildAt(i), null);
                    }
                    a actionBar = wu1Var.getActionBar();
                    for (int i2 = 0; i2 < actionBar.getChildCount(); i2++) {
                        pm.F3(5.0f, actionBar.getChildAt(i2), null);
                    }
                }
            }
            eVar = new wu1((Bundle) this.f);
            ((ActionBarLayout) launchActivity.O()).S(eVar);
        }
        pm.i3(new dd7((Object) this, this.c, this.a, (Object) eVar, (byte) 13), 150L);
    }

    @Override // m12
    public final void l1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        s12 s12Var = (s12) this.b;
        try {
            HashMap<Object, Object> selectedPhotos = s12Var.s1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            ds6 ds6Var = (ds6) selectedPhotos.values().iterator().next();
            String str = ds6Var.h;
            if (str == null) {
                str = ds6Var.I;
            }
            if (str != null) {
                File file = new File(le4.B(4), Utilities.b.nextInt() + ".jpg");
                Point f1 = pm.f1();
                Bitmap H = sq5.H(str, null, (float) f1.x, (float) f1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                qe2 qe2Var = new qe2(new h5g(file, file, ""), H, false, (byte) 0);
                qe2Var.a2 = (osd) this.c;
                qe2Var.a.a = (wue) this.d;
                qe2Var.u1 = (jt2) this.e;
                qe2Var.q1(false, false, 0.2f);
                qe2Var.p1(this.a);
                qe2Var.N1 = new pe2(s12Var, (xh1) this.f, (byte) 0);
                uh0 uh0Var = new uh0();
                uh0Var.a = true;
                uh0Var.e = true;
                ((ti1) this.h).showAsSheet(qe2Var, uh0Var);
                s12Var.dismiss();
            }
        } catch (Throwable th) {
            qe4.g(th, true);
        }
    }

    @Override // m12
    public final void x(o1 o1Var) {
        o1Var.run();
    }

    @Override // m12
    public final void A0() {
    }

    @Override // m12
    public final void n0() {
    }

    @Override // m12
    public final void V(s8d s8dVar) {
    }

    @Override // m12
    public final void K0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
