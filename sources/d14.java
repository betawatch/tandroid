// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class d14 extends wqe {
    public final c14 a;

    public d14(TextView textView) {
        this.a = new c14(textView);
    }

    @Override // wqe
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(kz3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // wqe
    public final void b(boolean z) {
        if (kz3.j != null) {
            this.a.b(z);
        }
    }

    @Override // wqe
    public final void c(boolean z) {
        boolean z2 = kz3.j != null;
        c14 c14Var = this.a;
        if (z2) {
            c14Var.c(z);
        } else {
            c14Var.c = z;
        }
    }
}
