// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class eze {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, tv5 tv5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new rv5(inputConnection, tv5Var) : gx3.a(editorInfo).length == 0 ? inputConnection : new sv5(inputConnection, tv5Var);
        }
        c9d.i("editorInfo must be non-null");
        return null;
    }
}
