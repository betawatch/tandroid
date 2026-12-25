// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class a64 extends n7f {
    public final z54 a;

    public a64(TextView textView) {
        this.a = new z54(textView);
    }

    @Override // n7f
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(i44.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // n7f
    public final void b(boolean z) {
        if (i44.j != null) {
            this.a.b(z);
        }
    }

    @Override // n7f
    public final void c(boolean z) {
        boolean z2 = i44.j != null;
        z54 z54Var = this.a;
        if (z2) {
            z54Var.c(z);
        } else {
            z54Var.c = z;
        }
    }
}
