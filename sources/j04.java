// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class j04 extends ny3 {
    public final WeakReference a;

    public j04(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // ny3
    public final void a() {
        k04.a((EditText) this.a.get(), 1);
    }
}
