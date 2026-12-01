// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
