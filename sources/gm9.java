// default package

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class gm9 implements kp7 {
    public final int a;
    public final wn3 b;
    public s67 c;
    public qhc d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public gm9(int i, lq6 lq6Var, wn3 wn3Var) {
        this.a = i;
        this.b = wn3Var;
    }

    public static boolean c(lq6 lq6Var) {
        if (!lq6Var.b) {
            ArrayList arrayList = lq6Var.q;
            ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? lq6Var.p : lq6Var.q;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ohc ohcVar = (ohc) arrayList2.get(i);
                    if (ohcVar != null) {
                        if (ohcVar.a == 0) {
                            byte b = ohcVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = ohcVar.k;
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
                MediaController.z().d(this.c);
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
        wn3 wn3Var = this.b;
        hl9 hl9Var = (hl9) wn3Var.d;
        IdentityHashMap identityHashMap = hl9Var.i4;
        n27 n27Var = (n27) wn3Var.b;
        identityHashMap.remove(n27Var);
        n27Var.a = (byte) 3;
        hl9Var.t4((ml0) wn3Var.c, n27Var);
        hl9Var.p3.onContentChanged();
    }

    public final void d() {
        op7 f = op7.f(this.a);
        f.n(this, op7.a2);
        f.n(this, op7.b2);
        f.n(this, op7.c2);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wn3 wn3Var = this.b;
        ml0 ml0Var = (ml0) wn3Var.c;
        n27 n27Var = (n27) wn3Var.b;
        hl9 hl9Var = (hl9) wn3Var.d;
        if (this.h || this.n || i2 != this.a || objArr.length == 0 || objArr[0] != this.c) {
            return;
        }
        if (i != op7.b2) {
            if (i == op7.c2) {
                b();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[3]).longValue();
        n27Var.f = ((Float) objArr[4]).floatValue();
        View E1 = hl9Var.E1(ml0Var);
        if (E1 instanceof em9) {
            E1.requestLayout();
            E1.invalidate();
        }
        if (longValue > 0) {
            this.n = true;
            d();
            String str = this.e;
            qhc qhcVar = this.d;
            int i3 = qhcVar.k;
            int i4 = qhcVar.l;
            int ceil = (int) Math.ceil(qhcVar.r / 1000.0d);
            hl9Var.i4.remove(n27Var);
            n27Var.b = true;
            n27Var.e = str;
            if (i3 > 0) {
                n27Var.j = i3;
            }
            if (i4 > 0) {
                n27Var.k = i4;
            }
            n27Var.l = 0;
            n27Var.m = 0;
            n27Var.f = 0.0f;
            hl9Var.q4(ml0Var);
            hl9Var.Q4((ml0) wn3Var.c, n27Var, str, true, n27Var.j, n27Var.k, ceil);
        }
    }
}
