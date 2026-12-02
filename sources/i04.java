// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class i04 extends my3 {
    public final WeakReference a;

    public i04(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // my3
    public final void a() {
        j04.a((EditText) this.a.get(), 1);
    }
}
