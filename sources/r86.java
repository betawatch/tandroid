// default package

import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class r86 {
    public qt2 a;
    public int b;
    public int c;
    public boolean d;
    public boolean e;

    public final void a() {
        boolean z = this.d;
        qt2 qt2Var = this.a;
        this.c = z ? qt2Var.f() : qt2Var.j();
    }

    public final void b(int i, View view) {
        qt2 qt2Var = this.a;
        int k = Integer.MIN_VALUE == qt2Var.a ? 0 : qt2Var.k() - qt2Var.a;
        if (k >= 0) {
            boolean z = this.d;
            qt2 qt2Var2 = this.a;
            if (z) {
                int a = qt2Var2.a(view);
                qt2 qt2Var3 = this.a;
                this.c = (Integer.MIN_VALUE != qt2Var3.a ? qt2Var3.k() - qt2Var3.a : 0) + a;
            } else {
                this.c = qt2Var2.d(view);
            }
            this.b = i;
            return;
        }
        this.b = i;
        boolean z2 = this.d;
        qt2 qt2Var4 = this.a;
        if (!z2) {
            int d = qt2Var4.d(view);
            int j = d - this.a.j();
            this.c = d;
            if (j > 0) {
                int f = (this.a.f() - Math.min(0, (this.a.f() - k) - this.a.a(view))) - (this.a.b(view) + d);
                if (f < 0) {
                    this.c -= Math.min(j, -f);
                    return;
                }
                return;
            }
            return;
        }
        int f2 = (qt2Var4.f() - k) - this.a.a(view);
        this.c = this.a.f() - f2;
        if (f2 > 0) {
            int b = this.c - this.a.b(view);
            int j2 = this.a.j();
            int min = b - (Math.min(this.a.d(view) - j2, 0) + j2);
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
        return "AnchorInfo{mPosition=" + this.b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.e + '}';
    }
}
