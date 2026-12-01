// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
