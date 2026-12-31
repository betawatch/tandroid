// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class a1i {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, ot5 ot5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new mt5(inputConnection, ot5Var) : yw3.a(editorInfo).length == 0 ? inputConnection : new nt5(inputConnection, ot5Var);
        }
        scg.i("editorInfo must be non-null");
        return null;
    }
}
