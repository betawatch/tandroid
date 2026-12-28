// default package

import android.text.InputFilter;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s24 extends djh {
    public final r24 a;

    public s24(TextView textView) {
        this.a = new r24(textView);
    }

    @Override // djh
    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return !(c14.j != null) ? inputFilterArr : this.a.a(inputFilterArr);
    }

    @Override // djh
    public final void b(boolean z) {
        if (c14.j != null) {
            this.a.b(z);
        }
    }

    @Override // djh
    public final void c(boolean z) {
        boolean z2 = c14.j != null;
        r24 r24Var = this.a;
        if (z2) {
            r24Var.c(z);
        } else {
            r24Var.c = z;
        }
    }
}
