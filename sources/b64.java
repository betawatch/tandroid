// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class b64 extends f44 {
    public final WeakReference a;

    public b64(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // f44
    public final void a() {
        c64.a((EditText) this.a.get(), 1);
    }
}
