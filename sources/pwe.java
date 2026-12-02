// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
