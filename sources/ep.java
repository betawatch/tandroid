// default package

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ep {
    public final /* synthetic */ byte a;
    public int[] b;
    public int c;
    public int d;
    public int e;

    public ep(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                break;
            default:
                this.e = 7;
                this.b = new int[8];
                break;
        }
    }

    public final void a(int i) {
        int[] iArr = this.b;
        int i2 = this.d;
        iArr[i2] = i;
        int i3 = (i2 + 1) & this.e;
        this.d = i3;
        int i4 = this.c;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            int[] iArr2 = new int[i6];
            System.arraycopy(iArr, i4, iArr2, 0, i5);
            System.arraycopy(this.b, 0, iArr2, i5, this.c);
            this.b = iArr2;
            this.c = 0;
            this.d = length;
            this.e = i6 - 1;
        }
    }

    public final void b(int i, int i2) {
        if (i < 0) {
            ld6.l("Layout positions must be non-negative");
            return;
        }
        if (i2 < 0) {
            ld6.l("Pixel distance must be non-negative");
            return;
        }
        int i3 = this.e;
        int i4 = i3 << 1;
        int[] iArr = this.b;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.b = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i4 >= iArr.length) {
            int[] iArr3 = new int[i3 << 2];
            this.b = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.b;
        iArr4[i4] = i;
        iArr4[i4 + 1] = i2;
        this.e++;
    }

    public final void c(RecyclerView recyclerView, boolean z) {
        boolean z2;
        int i;
        this.e = 0;
        int[] iArr = this.b;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        k89 k89Var = recyclerView.y;
        if (recyclerView.x == null || k89Var == null || !k89Var.h) {
            return;
        }
        if (z) {
            if (!recyclerView.d.g()) {
                int b = recyclerView.x.b();
                h66 h66Var = (h66) k89Var;
                g66 g66Var = h66Var.B;
                if (g66Var == null || (i = g66Var.a) < 0) {
                    h66Var.e1();
                    z2 = h66Var.v;
                    i = h66Var.y;
                    if (i == -1) {
                        i = z2 ? b - 1 : 0;
                    }
                } else {
                    z2 = g66Var.c;
                }
                int i2 = z2 ? -1 : 1;
                for (int i3 = 0; i3 < h66Var.E && i >= 0 && i < b; i3++) {
                    b(i, 0);
                    i += i2;
                }
            }
        } else if (!recyclerView.d0()) {
            int i4 = this.c;
            int i5 = this.d;
            w89 w89Var = recyclerView.y0;
            h66 h66Var2 = (h66) k89Var;
            if (h66Var2.o) {
                i4 = i5;
            }
            if (h66Var2.r() != 0 && i4 != 0) {
                h66Var2.F0();
                h66Var2.l1(i4 > 0 ? 1 : -1, Math.abs(i4), true, w89Var);
                h66Var2.z0(w89Var, h66Var2.p, this);
            }
        }
        int i6 = this.e;
        if (i6 > k89Var.i) {
            k89Var.i = i6;
            k89Var.j = z;
            recyclerView.b.m();
        }
    }

    public final void d() {
        int[] iArr = this.b;
        int i = yhf.w0;
        if (this.c != i) {
            jq7.f(i).j(this.d);
            this.d = -1;
            this.c = i;
        }
        this.d = jq7.f(i).p(iArr, this.d, true);
        this.e = jq7.e().p(iArr, this.e, true);
    }

    public final void e() {
        jq7.f(this.c).j(this.d);
        jq7.e().j(this.e);
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                int[] iArr = this.b;
                StringBuilder sb = new StringBuilder("GalleryDiff[");
                for (int i = 0; i < this.c; i++) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    int i2 = i * 3;
                    sb.append("RIC".charAt(iArr[i2]));
                    sb.append(iArr[i2 + 1]);
                    sb.append('x');
                    sb.append(iArr[i2 + 2]);
                }
                sb.append(']');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ep(int i, int i2, int i3, int[] iArr) {
        this.a = (byte) 2;
        this.b = iArr;
        this.c = i;
        this.d = i2;
        this.e = i3;
    }

    public ep(int[] iArr) {
        this.a = (byte) 0;
        this.c = yhf.w0;
        this.d = -1;
        this.e = -1;
        this.b = iArr;
    }
}
