// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class awg {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, k26 k26Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new i26(inputConnection, k26Var) : p14.a(editorInfo).length == 0 ? inputConnection : new j26(inputConnection, k26Var);
        }
        j9f.i("editorInfo must be non-null");
        return null;
    }
}
