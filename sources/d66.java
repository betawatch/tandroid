// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class d66 {
    public final /* synthetic */ byte a = 0;
    public int b;
    public int c;
    public boolean d;
    public boolean e;
    public Object f;

    public d66(oic oicVar, int i, int i2, boolean z, boolean z2) {
        this.f = oicVar;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }

    public final void a() {
        boolean z = this.d;
        mr2 mr2Var = (mr2) this.f;
        this.c = z ? mr2Var.f() : mr2Var.j();
    }

    public final void b(int i, View view) {
        mr2 mr2Var = (mr2) this.f;
        int k = Integer.MIN_VALUE == mr2Var.a ? 0 : mr2Var.k() - mr2Var.a;
        if (k >= 0) {
            boolean z = this.d;
            mr2 mr2Var2 = (mr2) this.f;
            if (z) {
                int a = mr2Var2.a(view);
                mr2 mr2Var3 = (mr2) this.f;
                this.c = (Integer.MIN_VALUE != mr2Var3.a ? mr2Var3.k() - mr2Var3.a : 0) + a;
            } else {
                this.c = mr2Var2.d(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        mr2 mr2Var4 = (mr2) this.f;
        if (!z2) {
            int d = mr2Var4.d(view);
            int j = d - ((mr2) this.f).j();
            this.c = d;
            if (j > 0) {
                int f = (((mr2) this.f).f() - Math.min(0, (((mr2) this.f).f() - k) - ((mr2) this.f).a(view))) - (((mr2) this.f).b(view) + d);
                if (f < 0) {
                    this.c -= Math.min(j, -f);
                    return;
                }
                return;
            }
            return;
        }
        int f2 = (mr2Var4.f() - k) - ((mr2) this.f).a(view);
        this.c = ((mr2) this.f).f() - f2;
        if (f2 > 0) {
            int b = this.c - ((mr2) this.f).b(view);
            int j2 = ((mr2) this.f).j();
            int min = b - (Math.min(((mr2) this.f).d(view) - j2, 0) + j2);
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

    public d66(oic oicVar, int i, int i2) {
        this(oicVar, i, i2, false, false);
    }

    public /* synthetic */ d66() {
    }
}
