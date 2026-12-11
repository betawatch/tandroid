// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class k14 extends cte {
    public final j14 a;

    public k14(TextView textView) {
        this.a = new j14(textView);
    }

    @Override // cte
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(rz3.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // cte
    public final void b(boolean z) {
        if (rz3.j != null) {
            this.a.b(z);
        }
    }

    @Override // cte
    public final void c(boolean z) {
        boolean z2 = rz3.j != null;
        j14 j14Var = this.a;
        if (z2) {
            j14Var.c(z);
        } else {
            j14Var.c = z;
        }
    }
}
