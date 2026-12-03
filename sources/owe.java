// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
