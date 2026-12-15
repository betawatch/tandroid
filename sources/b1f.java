// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class b1f {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, qw5 qw5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new ow5(inputConnection, qw5Var) : vx3.a(editorInfo).length == 0 ? inputConnection : new pw5(inputConnection, qw5Var);
        }
        zad.f("editorInfo must be non-null");
        return null;
    }
}
