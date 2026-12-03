// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
