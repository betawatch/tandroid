// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class u24 extends a14 {
    public final WeakReference a;

    public u24(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // a14
    public final void a() {
        v24.a((EditText) this.a.get(), 1);
    }
}
