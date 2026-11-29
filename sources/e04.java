// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class e04 extends kne {
    public final d04 a;

    public e04(TextView textView) {
        this.a = new d04(textView);
    }

    @Override // kne
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(my3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // kne
    public final void b(boolean z) {
        if (my3.j != null) {
            this.a.b(z);
        }
    }

    @Override // kne
    public final void c(boolean z) {
        boolean z2 = my3.j != null;
        d04 d04Var = this.a;
        if (z2) {
            d04Var.c(z);
        } else {
            d04Var.c = z;
        }
    }
}
