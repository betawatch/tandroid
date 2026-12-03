// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class d14 extends gz3 {
    public final WeakReference a;

    public d14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // gz3
    public final void a() {
        e14.a((EditText) this.a.get(), 1);
    }
}
