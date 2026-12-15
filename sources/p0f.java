// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class p0f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, nw5 nw5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new lw5(inputConnection, nw5Var) : sx3.a(editorInfo).length == 0 ? inputConnection : new mw5(inputConnection, nw5Var);
        }
        oad.f("editorInfo must be non-null");
        return null;
    }
}
