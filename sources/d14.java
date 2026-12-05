// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d14 extends mse {
    public final c14 a;

    public d14(TextView textView) {
        this.a = new c14(textView);
    }

    @Override // mse
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(lz3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // mse
    public final void b(boolean z) {
        if (lz3.j != null) {
            this.a.b(z);
        }
    }

    @Override // mse
    public final void c(boolean z) {
        boolean z2 = lz3.j != null;
        c14 c14Var = this.a;
        if (z2) {
            c14Var.c(z);
        } else {
            c14Var.c = z;
        }
    }
}
