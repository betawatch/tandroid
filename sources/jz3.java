// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jz3 extends yvh {
    public final iz3 a;

    public jz3(TextView textView) {
        this.a = new iz3(textView);
    }

    @Override // yvh
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(zx3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // yvh
    public final void b(boolean z) {
        if (zx3.j != null) {
            this.a.b(z);
        }
    }

    @Override // yvh
    public final void c(boolean z) {
        boolean z2 = zx3.j != null;
        iz3 iz3Var = this.a;
        if (z2) {
            iz3Var.c(z);
        } else {
            iz3Var.c = z;
        }
    }
}
