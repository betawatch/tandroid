// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class lxg {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, m26 m26Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new k26(inputConnection, m26Var) : q14.a(editorInfo).length == 0 ? inputConnection : new l26(inputConnection, m26Var);
        }
        yaf.i("editorInfo must be non-null");
        return null;
    }
}
