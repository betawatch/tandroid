// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class i14 extends mz3 {
    public final WeakReference a;

    public i14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // mz3
    public final void a() {
        j14.a((EditText) this.a.get(), 1);
    }
}
