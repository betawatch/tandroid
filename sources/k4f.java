// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class k4f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, cx5 cx5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new ax5(inputConnection, cx5Var) : wx3.a(editorInfo).length == 0 ? inputConnection : new bx5(inputConnection, cx5Var);
        }
        hed.e("editorInfo must be non-null");
        return null;
    }
}
