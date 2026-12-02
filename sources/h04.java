// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class h04 extends ype {
    public final g04 a;

    public h04(TextView textView) {
        this.a = new g04(textView);
    }

    @Override // ype
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(py3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // ype
    public final void b(boolean z) {
        if (py3.j != null) {
            this.a.b(z);
        }
    }

    @Override // ype
    public final void c(boolean z) {
        boolean z2 = py3.j != null;
        g04 g04Var = this.a;
        if (z2) {
            g04Var.c(z);
        } else {
            g04Var.c = z;
        }
    }
}
