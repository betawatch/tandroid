// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class j4f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, cx5 cx5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new ax5(inputConnection, cx5Var) : wx3.a(editorInfo).length == 0 ? inputConnection : new bx5(inputConnection, cx5Var);
        }
        hed.f("editorInfo must be non-null");
        return null;
    }
}
