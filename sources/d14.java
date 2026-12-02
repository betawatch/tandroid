// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
