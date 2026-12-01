// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class i04 extends xpe {
    public final h04 a;

    public i04(TextView textView) {
        this.a = new h04(textView);
    }

    @Override // xpe
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(qy3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // xpe
    public final void b(boolean z) {
        if (qy3.j != null) {
            this.a.b(z);
        }
    }

    @Override // xpe
    public final void c(boolean z) {
        boolean z2 = qy3.j != null;
        h04 h04Var = this.a;
        if (z2) {
            h04Var.c(z);
        } else {
            h04Var.c = z;
        }
    }
}
