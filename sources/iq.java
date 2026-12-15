// default package

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class iq {
    public final TextView a;
    public final aj9 b;

    public iq(TextView textView) {
        this.a = textView;
        aj9 aj9Var = new aj9();
        aj9Var.a = new a24(textView);
        this.b = aj9Var;
    }

    public final void a(AttributeSet attributeSet, int i) {
        TypedArray obtainStyledAttributes = this.a.getContext().obtainStyledAttributes(attributeSet, bb9.i, i, 0);
        try {
            boolean z = obtainStyledAttributes.hasValue(14) ? obtainStyledAttributes.getBoolean(14, true) : true;
            obtainStyledAttributes.recycle();
            c(z);
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void b(boolean z) {
        ((nve) this.b.a).b(z);
    }

    public final void c(boolean z) {
        ((nve) this.b.a).c(z);
    }
}
