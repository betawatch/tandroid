// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
