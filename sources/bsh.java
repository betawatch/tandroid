// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class bsh {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, yw5 yw5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new ww5(inputConnection, yw5Var) : py3.a(editorInfo).length == 0 ? inputConnection : new xw5(inputConnection, yw5Var);
        }
        i3g.j("editorInfo must be non-null");
        return null;
    }
}
