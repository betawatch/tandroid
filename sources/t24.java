// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class t24 extends rmh {
    public final s24 a;

    public t24(TextView textView) {
        this.a = new s24(textView);
    }

    @Override // rmh
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(d14.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // rmh
    public final void b(boolean z) {
        if (d14.j != null) {
            this.a.b(z);
        }
    }

    @Override // rmh
    public final void c(boolean z) {
        boolean z2 = d14.j != null;
        s24 s24Var = this.a;
        if (z2) {
            s24Var.c(z);
        } else {
            s24Var.c = z;
        }
    }
}
