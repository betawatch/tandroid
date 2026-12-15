// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a24 extends nve {
    public final z14 a;

    public a24(TextView textView) {
        this.a = new z14(textView);
    }

    @Override // nve
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(i04.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // nve
    public final void b(boolean z) {
        if (i04.j != null) {
            this.a.b(z);
        }
    }

    @Override // nve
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
