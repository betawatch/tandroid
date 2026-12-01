// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class qve {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, gt5 gt5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new et5(inputConnection, gt5Var) : dw3.a(editorInfo).length == 0 ? inputConnection : new ft5(inputConnection, gt5Var);
        }
        s5d.j("editorInfo must be non-null");
        return null;
    }
}
