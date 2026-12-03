// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class c14 extends xqe {
    public final b14 a;

    public c14(TextView textView) {
        this.a = new b14(textView);
    }

    @Override // xqe
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(jz3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // xqe
    public final void b(boolean z) {
        if (jz3.j != null) {
            this.a.b(z);
        }
    }

    @Override // xqe
    public final void c(boolean z) {
        boolean z2 = jz3.j != null;
        b14 b14Var = this.a;
        if (z2) {
            b14Var.c(z);
        } else {
            b14Var.c = z;
        }
    }
}
