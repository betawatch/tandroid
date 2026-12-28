// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class t24 extends z04 {
    public final WeakReference a;

    public t24(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // z04
    public final void a() {
        u24.a((EditText) this.a.get(), 1);
    }
}
