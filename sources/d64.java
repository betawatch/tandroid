// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class d64 extends h44 {
    public final WeakReference a;

    public d64(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // h44
    public final void a() {
        e64.a((EditText) this.a.get(), 1);
    }
}
