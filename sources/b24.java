// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class b24 extends f04 {
    public final WeakReference a;

    public b24(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // f04
    public final void a() {
        c24.a((EditText) this.a.get(), 1);
    }
}
