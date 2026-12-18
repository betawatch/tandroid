// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class rbf {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, n16 n16Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new l16(inputConnection, n16Var) : o04.a(editorInfo).length == 0 ? inputConnection : new m16(inputConnection, n16Var);
        }
        ild.c("editorInfo must be non-null");
        return null;
    }
}
