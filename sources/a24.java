// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class a24 extends lve {
    public final z14 a;

    public a24(TextView textView) {
        this.a = new z14(textView);
    }

    @Override // lve
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(i04.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // lve
    public final void b(boolean z) {
        if (i04.j != null) {
            this.a.b(z);
        }
    }

    @Override // lve
    public final void c(boolean z) {
        boolean z2 = i04.j != null;
        z14 z14Var = this.a;
        if (z2) {
            z14Var.c(z);
        } else {
            z14Var.c = z;
        }
    }
}
