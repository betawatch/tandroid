// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class owe {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, zt5 zt5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new xt5(inputConnection, zt5Var) : ww3.a(editorInfo).length == 0 ? inputConnection : new yt5(inputConnection, zt5Var);
        }
        g7d.j("editorInfo must be non-null");
        return null;
    }
}
