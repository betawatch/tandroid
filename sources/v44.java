// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class v44 extends f6f {
    public final u44 a;

    public v44(TextView textView) {
        this.a = new u44(textView);
    }

    @Override // f6f
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(c34.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // f6f
    public final void b(boolean z) {
        if (c34.j != null) {
            this.a.b(z);
        }
    }

    @Override // f6f
    public final void c(boolean z) {
        boolean z2 = c34.j != null;
        u44 u44Var = this.a;
        if (z2) {
            u44Var.c(z);
        } else {
            u44Var.c = z;
        }
    }
}
