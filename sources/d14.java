// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class d14 extends gz3 {
    public final WeakReference a;

    public d14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // gz3
    public final void a() {
        e14.a((EditText) this.a.get(), 1);
    }
}
