// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class pwe {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, au5 au5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new yt5(inputConnection, au5Var) : ww3.a(editorInfo).length == 0 ? inputConnection : new zt5(inputConnection, au5Var);
        }
        h7d.j("editorInfo must be non-null");
        return null;
    }
}
