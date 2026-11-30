// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class qse {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, fr5 fr5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new dr5(inputConnection, fr5Var) : cv3.a(editorInfo).length == 0 ? inputConnection : new er5(inputConnection, fr5Var);
        }
        m6d.h("editorInfo must be non-null");
        return null;
    }
}
