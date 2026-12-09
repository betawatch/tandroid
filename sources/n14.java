// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class n14 extends qz3 {
    public final WeakReference a;

    public n14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // qz3
    public final void a() {
        o14.a((EditText) this.a.get(), 1);
    }
}
