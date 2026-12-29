// default package

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class et9 implements ax7 {
    public final int a;
    public final cc7 b;
    public dc7 c;
    public ydf d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public et9(int i, bw6 bw6Var, cc7 cc7Var) {
        this.a = i;
        this.b = cc7Var;
    }

    public static boolean c(bw6 bw6Var) {
        if (!bw6Var.b) {
            ArrayList arrayList = bw6Var.q;
            ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? bw6Var.p : bw6Var.q;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    wdf wdfVar = (wdf) arrayList2.get(i);
                    if (wdfVar != null) {
                        if (wdfVar.a == 0) {
                            byte b = wdfVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = wdfVar.k;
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
        cc7 cc7Var = this.b;
        fs9 fs9Var = (fs9) cc7Var.d;
        IdentityHashMap identityHashMap = fs9Var.l4;
        c87 c87Var = (c87) cc7Var.b;
        identityHashMap.remove(c87Var);
        c87Var.a = (byte) 3;
        fs9Var.A4((nm0) cc7Var.c, c87Var);
        fs9Var.s3.onContentChanged();
    }

    public final void d() {
        ex7 f = ex7.f(this.a);
        f.n(this, ex7.c2);
        f.n(this, ex7.d2);
        f.n(this, ex7.e2);
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cc7 cc7Var = this.b;
        nm0 nm0Var = (nm0) cc7Var.c;
        c87 c87Var = (c87) cc7Var.b;
        fs9 fs9Var = (fs9) cc7Var.d;
        if (this.h || this.n || i2 != this.a || objArr.length == 0 || objArr[0] != this.c) {
            return;
        }
        if (i != ex7.d2) {
            if (i == ex7.e2) {
                b();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[3]).longValue();
        c87Var.f = ((Float) objArr[4]).floatValue();
        View L1 = fs9Var.L1(nm0Var);
        if (L1 instanceof ct9) {
            L1.requestLayout();
            L1.invalidate();
        }
        if (longValue > 0) {
            this.n = true;
            d();
            String str = this.e;
            ydf ydfVar = this.d;
            int i3 = ydfVar.k;
            int i4 = ydfVar.l;
            int ceil = (int) Math.ceil(ydfVar.r / 1000.0d);
            fs9Var.l4.remove(c87Var);
            c87Var.b = true;
            c87Var.e = str;
            if (i3 > 0) {
                c87Var.j = i3;
            }
            if (i4 > 0) {
                c87Var.k = i4;
            }
            c87Var.l = 0;
            c87Var.m = 0;
            c87Var.f = 0.0f;
            fs9Var.x4(nm0Var);
            fs9Var.X4((nm0) cc7Var.c, c87Var, str, true, c87Var.j, c87Var.k, ceil);
        }
    }
}
