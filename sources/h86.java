// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h86 {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public Object f;

    public h86(wjc wjcVar, int i, int i2, boolean z, boolean z2) {
        this.f = wjcVar;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final void a() {
        boolean z = this.d;
        is2 is2Var = (is2) this.f;
        this.c = z ? is2Var.f() : is2Var.j();
    }

    public final void b(int i, View view) {
        is2 is2Var = (is2) this.f;
        int k = Integer.MIN_VALUE == is2Var.a ? 0 : is2Var.k() - is2Var.a;
        if (k >= 0) {
            boolean z = this.d;
            is2 is2Var2 = (is2) this.f;
            if (z) {
                int a = is2Var2.a(view);
                is2 is2Var3 = (is2) this.f;
                this.c = (Integer.MIN_VALUE != is2Var3.a ? is2Var3.k() - is2Var3.a : 0) + a;
            } else {
                this.c = is2Var2.d(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        is2 is2Var4 = (is2) this.f;
        if (!z2) {
            int d = is2Var4.d(view);
            int j = d - ((is2) this.f).j();
            this.c = d;
            if (j > 0) {
                int f = (((is2) this.f).f() - Math.min(0, (((is2) this.f).f() - k) - ((is2) this.f).a(view))) - (((is2) this.f).b(view) + d);
                if (f < 0) {
                    this.c -= Math.min(j, -f);
                    return;
                }
                return;
            }
            return;
        }
        int f2 = (is2Var4.f() - k) - ((is2) this.f).a(view);
        this.c = ((is2) this.f).f() - f2;
        if (f2 > 0) {
            int b = this.c - ((is2) this.f).b(view);
            int j2 = ((is2) this.f).j();
            int min = b - (Math.min(((is2) this.f).d(view) - j2, 0) + j2);
            if (min < 0) {
                this.c = Math.min(f2, -min) + this.c;
            }
        }
    }

    public final void c() {
        this.b = -1;
        this.c = TLObject.FLAG_31;
        this.d = false;
        this.e = false;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
            default:
                return super.toString();
        }
    }

    public h86(wjc wjcVar, int i, int i2) {
        this(wjcVar, i, i2, false, false);
    }

    public /* synthetic */ h86() {
    }
}
