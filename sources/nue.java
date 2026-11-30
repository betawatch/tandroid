// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class nue {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, js5 js5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new hs5(inputConnection, js5Var) : fv3.a(editorInfo).length == 0 ? inputConnection : new is5(inputConnection, js5Var);
        }
        p4d.j("editorInfo must be non-null");
        return null;
    }
}
