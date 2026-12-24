// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class eef {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, u26 u26Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new s26(inputConnection, u26Var) : v14.a(editorInfo).length == 0 ? inputConnection : new t26(inputConnection, u26Var);
        }
        uod.j("editorInfo must be non-null");
        return null;
    }
}
