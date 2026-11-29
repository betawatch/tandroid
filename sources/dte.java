// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class dte {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, bs5 bs5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new zr5(inputConnection, bs5Var) : yv3.a(editorInfo).length == 0 ? inputConnection : new as5(inputConnection, bs5Var);
        }
        w3d.j("editorInfo must be non-null");
        return null;
    }
}
