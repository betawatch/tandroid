// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class c14 extends wqe {
    public final b14 a;

    public c14(TextView textView) {
        this.a = new b14(textView);
    }

    @Override // wqe
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(jz3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // wqe
    public final void b(boolean z) {
        if (jz3.j != null) {
            this.a.b(z);
        }
    }

    @Override // wqe
    public final void c(boolean z) {
        boolean z2 = jz3.j != null;
        b14 b14Var = this.a;
        if (z2) {
            b14Var.c(z);
        } else {
            b14Var.c = z;
        }
    }
}
