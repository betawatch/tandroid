// default package

import android.view.View;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import org.telegram.messenger.MediaController;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class kj9 implements fq7 {
    public final int a;
    public final bi9 b;
    public n57 c;
    public bmf d;
    public String e;
    public boolean f;
    public boolean h;
    public boolean n;

    public kj9(int i, vp6 vp6Var, bi9 bi9Var) {
        this.a = i;
        this.b = bi9Var;
    }

    public static boolean c(vp6 vp6Var) {
        if (!vp6Var.b) {
            ArrayList arrayList = vp6Var.q;
            ArrayList arrayList2 = (arrayList == null || arrayList.isEmpty()) ? vp6Var.p : vp6Var.q;
            if (arrayList2 != null) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    zlf zlfVar = (zlf) arrayList2.get(i);
                    if (zlfVar != null) {
                        if (zlfVar.a == 0) {
                            byte b = zlfVar.b;
                            if ((b & 1) != 0 || (b & 4) != 0) {
                                return true;
                            }
                        }
                        ArrayList arrayList3 = zlfVar.k;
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
        bi9 bi9Var = this.b;
        ni9 ni9Var = bi9Var.c;
        IdentityHashMap identityHashMap = ni9Var.l4;
        x17 x17Var = bi9Var.a;
        identityHashMap.remove(x17Var);
        x17Var.a = (byte) 3;
        ni9Var.A4(bi9Var.b, x17Var);
        ni9Var.s3.onContentChanged();
    }

    public final void d() {
        jq7 f = jq7.f(this.a);
        f.n(this, jq7.c2);
        f.n(this, jq7.d2);
        f.n(this, jq7.e2);
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        bi9 bi9Var = this.b;
        em0 em0Var = bi9Var.b;
        x17 x17Var = bi9Var.a;
        ni9 ni9Var = bi9Var.c;
        if (this.h || this.n || i2 != this.a || objArr.length == 0 || objArr[0] != this.c) {
            return;
        }
        if (i != jq7.d2) {
            if (i == jq7.e2) {
                b();
                return;
            }
            return;
        }
        long longValue = ((Long) objArr[3]).longValue();
        x17Var.f = ((Float) objArr[4]).floatValue();
        View L1 = ni9Var.L1(em0Var);
        if (L1 instanceof ij9) {
            L1.requestLayout();
            L1.invalidate();
        }
        if (longValue > 0) {
            this.n = true;
            d();
            String str = this.e;
            bmf bmfVar = this.d;
            int i3 = bmfVar.k;
            int i4 = bmfVar.l;
            int ceil = (int) Math.ceil(bmfVar.r / 1000.0d);
            ni9Var.l4.remove(x17Var);
            x17Var.b = true;
            x17Var.e = str;
            if (i3 > 0) {
                x17Var.j = i3;
            }
            if (i4 > 0) {
                x17Var.k = i4;
            }
            x17Var.l = 0;
            x17Var.m = 0;
            x17Var.f = 0.0f;
            ni9Var.x4(em0Var);
            ni9Var.X4(bi9Var.b, x17Var, str, true, x17Var.j, x17Var.k, ceil);
        }
    }
}
