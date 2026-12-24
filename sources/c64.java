// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class c64 extends s8f {
    public final b64 a;

    public c64(TextView textView) {
        this.a = new b64(textView);
    }

    @Override // s8f
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(k44.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // s8f
    public final void b(boolean z) {
        if (k44.j != null) {
            this.a.b(z);
        }
    }

    @Override // s8f
    public final void c(boolean z) {
        boolean z2 = k44.j != null;
        b64 b64Var = this.a;
        if (z2) {
            b64Var.c(z);
        } else {
            b64Var.c = z;
        }
    }
}
