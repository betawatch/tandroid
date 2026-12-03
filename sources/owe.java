// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class owe {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, bu5 bu5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new zt5(inputConnection, bu5Var) : xw3.a(editorInfo).length == 0 ? inputConnection : new au5(inputConnection, bu5Var);
        }
        h7d.j("editorInfo must be non-null");
        return null;
    }
}
