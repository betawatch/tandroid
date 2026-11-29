// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class f04 extends jy3 {
    public final WeakReference a;

    public f04(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // jy3
    public final void a() {
        g04.a((EditText) this.a.get(), 1);
    }
}
