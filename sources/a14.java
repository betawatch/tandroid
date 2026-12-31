// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class a14 extends jz3 {
    public final WeakReference a;

    public a14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // jz3
    public final void a() {
        b14.a((EditText) this.a.get(), 1);
    }
}
