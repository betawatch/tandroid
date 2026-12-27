// default package

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class tz9 implements m28 {
    public final int a;
    public final sg8 b;
    public hh7 c;
    public die d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public tz9(int i, f17 f17Var, sg8 sg8Var) {
        this.a = i;
        this.b = sg8Var;
    }

    public static boolean c(f17 f17Var) {
        if (!f17Var.b) {
            ArrayList arrayList = f17Var.q;
            ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? f17Var.p : f17Var.q;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    bie bieVar = (bie) arrayList2.get(i);
                    if (bieVar != null) {
                        if (bieVar.a == 0) {
                            byte b = bieVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = bieVar.k;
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
        sg8 sg8Var = this.b;
        uy9 uy9Var = (uy9) sg8Var.d;
        IdentityHashMap identityHashMap = uy9Var.l4;
        ed7 ed7Var = (ed7) sg8Var.b;
        identityHashMap.remove(ed7Var);
        ed7Var.a = (byte) 3;
        uy9Var.A4((jn0) sg8Var.c, ed7Var);
        uy9Var.s3.onContentChanged();
    }

    public final void d() {
        q28 f = q28.f(this.a);
        f.n(this, q28.c2);
        f.n(this, q28.d2);
        f.n(this, q28.e2);
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        sg8 sg8Var = this.b;
        jn0 jn0Var = (jn0) sg8Var.c;
        ed7 ed7Var = (ed7) sg8Var.b;
        uy9 uy9Var = (uy9) sg8Var.d;
        if (this.h || this.n || i2 != this.a || objArr.length == 0 || objArr[0] != this.c) {
            return;
        }
        if (i != q28.d2) {
            if (i == q28.e2) {
                b();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[3]).longValue();
        ed7Var.f = ((Float) objArr[4]).floatValue();
        View L1 = uy9Var.L1(jn0Var);
        if (L1 instanceof rz9) {
            L1.requestLayout();
            L1.invalidate();
        }
        if (longValue > 0) {
            this.n = true;
            d();
            String str = this.e;
            die dieVar = this.d;
            int i3 = dieVar.k;
            int i4 = dieVar.l;
            int ceil = (int) Math.ceil(dieVar.r / 1000.0d);
            uy9Var.l4.remove(ed7Var);
            ed7Var.b = true;
            ed7Var.e = str;
            if (i3 > 0) {
                ed7Var.j = i3;
            }
            if (i4 > 0) {
                ed7Var.k = i4;
            }
            ed7Var.l = 0;
            ed7Var.m = 0;
            ed7Var.f = 0.0f;
            uy9Var.x4(jn0Var);
            uy9Var.X4((jn0) sg8Var.c, ed7Var, str, true, ed7Var.j, ed7Var.k, ceil);
        }
    }
}
