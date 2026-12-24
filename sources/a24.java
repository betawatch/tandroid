// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class a24 extends f04 {
    public final WeakReference a;

    public a24(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // f04
    public final void a() {
        b24.a((EditText) this.a.get(), 1);
    }
}
