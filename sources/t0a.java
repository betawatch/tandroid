// default package

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class t0a implements a38 {
    public final int a;
    public final sh8 b;
    public vh7 c;
    public sje d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public t0a(int i, t17 t17Var, sh8 sh8Var) {
        this.a = i;
        this.b = sh8Var;
    }

    public static boolean c(t17 t17Var) {
        if (!t17Var.b) {
            ArrayList arrayList = t17Var.q;
            ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? t17Var.p : t17Var.q;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    qje qjeVar = (qje) arrayList2.get(i);
                    if (qjeVar != null) {
                        if (qjeVar.a == 0) {
                            byte b = qjeVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = qjeVar.k;
                        if (arrayList3 != null && !arrayList3.isEmpty()) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void a() {
        if (this.n || this.h) {
            return;
        }
        this.h = true;
        if (this.c != null && this.d != null) {
            try {
                MediaController.x().c(this.c);
            } catch (Throwable unused) {
            }
        }
        d();
    }

    public final void b() {
        if (this.n) {
            return;
        }
        this.n = true;
        d();
        sh8 sh8Var = this.b;
        uz9 uz9Var = (uz9) sh8Var.d;
        IdentityHashMap identityHashMap = uz9Var.l4;
        sd7 sd7Var = (sd7) sh8Var.b;
        identityHashMap.remove(sd7Var);
        sd7Var.a = (byte) 3;
        uz9Var.A4((jn0) sh8Var.c, sd7Var);
        uz9Var.s3.onContentChanged();
    }

    public final void d() {
        e38 f = e38.f(this.a);
        f.n(this, e38.c2);
        f.n(this, e38.d2);
        f.n(this, e38.e2);
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sh8 sh8Var = this.b;
        jn0 jn0Var = (jn0) sh8Var.c;
        sd7 sd7Var = (sd7) sh8Var.b;
        uz9 uz9Var = (uz9) sh8Var.d;
        if (this.h || this.n || i2 != this.a || objArr.length == 0 || objArr[0] != this.c) {
            return;
        }
        if (i != e38.d2) {
            if (i == e38.e2) {
                b();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[3]).longValue();
        sd7Var.f = ((Float) objArr[4]).floatValue();
        View L1 = uz9Var.L1(jn0Var);
        if (L1 instanceof r0a) {
            L1.requestLayout();
            L1.invalidate();
        }
        if (longValue > 0) {
            this.n = true;
            d();
            String str = this.e;
            sje sjeVar = this.d;
            int i3 = sjeVar.k;
            int i4 = sjeVar.l;
            int ceil = (int) Math.ceil(sjeVar.r / 1000.0d);
            uz9Var.l4.remove(sd7Var);
            sd7Var.b = true;
            sd7Var.e = str;
            if (i3 > 0) {
                sd7Var.j = i3;
            }
            if (i4 > 0) {
                sd7Var.k = i4;
            }
            sd7Var.l = 0;
            sd7Var.m = 0;
            sd7Var.f = 0.0f;
            uz9Var.x4(jn0Var);
            uz9Var.X4((jn0) sh8Var.c, sd7Var, str, true, sd7Var.j, sd7Var.k, ceil);
        }
    }
}
