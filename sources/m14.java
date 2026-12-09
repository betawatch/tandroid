// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class m14 extends kte {
    public final l14 a;

    public m14(TextView textView) {
        this.a = new l14(textView);
    }

    @Override // kte
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(tz3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // kte
    public final void b(boolean z) {
        if (tz3.j != null) {
            this.a.b(z);
        }
    }

    @Override // kte
    public final void c(boolean z) {
        boolean z2 = tz3.j != null;
        l14 l14Var = this.a;
        if (z2) {
            l14Var.c(z);
        } else {
            l14Var.c = z;
        }
    }
}
