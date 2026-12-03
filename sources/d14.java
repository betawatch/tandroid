// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
