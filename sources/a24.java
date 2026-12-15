// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class a24 extends e04 {
    public final WeakReference a;

    public a24(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // e04
    public final void a() {
        b24.a((EditText) this.a.get(), 1);
    }
}
