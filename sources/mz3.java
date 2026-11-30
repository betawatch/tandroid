// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class mz3 extends px3 {
    public final WeakReference a;

    public mz3(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // px3
    public final void a() {
        nz3.a((EditText) this.a.get(), 1);
    }
}
