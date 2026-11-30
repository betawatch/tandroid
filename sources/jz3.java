// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class jz3 extends mx3 {
    public final WeakReference a;

    public jz3(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // mx3
    public final void a() {
        kz3.a((EditText) this.a.get(), 1);
    }
}
