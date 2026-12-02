// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
