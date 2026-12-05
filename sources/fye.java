// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class fye {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, iu5 iu5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new gu5(inputConnection, iu5Var) : yw3.a(editorInfo).length == 0 ? inputConnection : new hu5(inputConnection, iu5Var);
        }
        b8d.i("editorInfo must be non-null");
        return null;
    }
}
