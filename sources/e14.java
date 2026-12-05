// default package

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class e14 extends iz3 {
    public final WeakReference a;

    public e14(EditText editText) {
        this.a = new WeakReference(editText);
    }

    @Override // iz3
    public final void a() {
        f14.a((EditText) this.a.get(), 1);
    }
}
