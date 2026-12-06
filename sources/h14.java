// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class h14 extends rse {
    public final g14 a;

    public h14(TextView textView) {
        this.a = new g14(textView);
    }

    @Override // rse
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(pz3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // rse
    public final void b(boolean z) {
        if (pz3.j != null) {
            this.a.b(z);
        }
    }

    @Override // rse
    public final void c(boolean z) {
        boolean z2 = pz3.j != null;
        g14 g14Var = this.a;
        if (z2) {
            g14Var.c(z);
        } else {
            g14Var.c = z;
        }
    }
}
