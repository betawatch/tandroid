// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class iz3 extends sme {
    public final hz3 a;

    public iz3(TextView textView) {
        this.a = new hz3(textView);
    }

    @Override // sme
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(px3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // sme
    public final void b(boolean z) {
        if (px3.j != null) {
            this.a.b(z);
        }
    }

    @Override // sme
    public final void c(boolean z) {
        boolean z2 = px3.j != null;
        hz3 hz3Var = this.a;
        if (z2) {
            hz3Var.c(z);
        } else {
            hz3Var.c = z;
        }
    }
}
