// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
