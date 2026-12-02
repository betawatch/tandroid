// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class rve {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, ft5 ft5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new dt5(inputConnection, ft5Var) : cw3.a(editorInfo).length == 0 ? inputConnection : new et5(inputConnection, ft5Var);
        }
        u5d.j("editorInfo must be non-null");
        return null;
    }
}
