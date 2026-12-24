// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class a24 extends f04 {
    public final WeakReference a;

    public a24(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // f04
    public final void a() {
        b24.a((EditText) this.a.get(), 1);
    }
}
