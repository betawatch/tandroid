// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class e14 extends hz3 {
    public final WeakReference a;

    public e14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // hz3
    public final void a() {
        f14.a((EditText) this.a.get(), 1);
    }
}
