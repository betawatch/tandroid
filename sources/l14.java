// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class l14 extends oz3 {
    public final WeakReference a;

    public l14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // oz3
    public final void a() {
        m14.a((EditText) this.a.get(), 1);
    }
}
