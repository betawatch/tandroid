// default package

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class is9 implements nv7 {
    public final int a;
    public final bn9 b;
    public ab7 c;
    public xoc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public is9(int i, tu6 tu6Var, bn9 bn9Var) {
        this.a = i;
        this.b = bn9Var;
    }

    public static boolean c(tu6 tu6Var) {
        if (!tu6Var.b) {
            ArrayList arrayList = tu6Var.q;
            ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? tu6Var.p : tu6Var.q;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    voc vocVar = (voc) arrayList2.get(i);
                    if (vocVar != null) {
                        if (vocVar.a == 0) {
                            byte b = vocVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = vocVar.k;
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
                MediaController.y().c(this.c);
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
        bn9 bn9Var = this.b;
        jr9 jr9Var = (jr9) bn9Var.d;
        IdentityHashMap identityHashMap = jr9Var.j4;
        u67 u67Var = (u67) bn9Var.b;
        identityHashMap.remove(u67Var);
        u67Var.a = (byte) 3;
        jr9Var.y4((wl0) bn9Var.c, u67Var);
        jr9Var.q3.onContentChanged();
    }

    public final void d() {
        rv7 f = rv7.f(this.a);
        f.n(this, rv7.c2);
        f.n(this, rv7.d2);
        f.n(this, rv7.e2);
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bn9 bn9Var = this.b;
        wl0 wl0Var = (wl0) bn9Var.c;
        u67 u67Var = (u67) bn9Var.b;
        jr9 jr9Var = (jr9) bn9Var.d;
        if (this.h || this.n || i2 != this.a || objArr.length == 0 || objArr[0] != this.c) {
            return;
        }
        if (i != rv7.d2) {
            if (i == rv7.e2) {
                b();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[3]).longValue();
        u67Var.f = ((Float) objArr[4]).floatValue();
        View J1 = jr9Var.J1(wl0Var);
        if (J1 instanceof gs9) {
            J1.requestLayout();
            J1.invalidate();
        }
        if (longValue > 0) {
            this.n = true;
            d();
            String str = this.e;
            xoc xocVar = this.d;
            int i3 = xocVar.k;
            int i4 = xocVar.l;
            int ceil = (int) Math.ceil(xocVar.r / 1000.0d);
            jr9Var.j4.remove(u67Var);
            u67Var.b = true;
            u67Var.e = str;
            if (i3 > 0) {
                u67Var.j = i3;
            }
            if (i4 > 0) {
                u67Var.k = i4;
            }
            u67Var.l = 0;
            u67Var.m = 0;
            u67Var.f = 0.0f;
            jr9Var.v4(wl0Var);
            jr9Var.V4((wl0) bn9Var.c, u67Var, str, true, u67Var.j, u67Var.k, ceil);
        }
    }
}
