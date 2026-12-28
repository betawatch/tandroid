// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class koh {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, ww5 ww5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new uw5(inputConnection, ww5Var) : oy3.a(editorInfo).length == 0 ? inputConnection : new vw5(inputConnection, ww5Var);
        }
        i1g.h("editorInfo must be non-null");
        return null;
    }
}
