// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class d1f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, sw5 sw5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new qw5(inputConnection, sw5Var) : vx3.a(editorInfo).length == 0 ? inputConnection : new rw5(inputConnection, sw5Var);
        }
        bbd.f("editorInfo must be non-null");
        return null;
    }
}
