// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class b1i {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, qr5 qr5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new or5(inputConnection, qr5Var) : nv3.a(editorInfo).length == 0 ? inputConnection : new pr5(inputConnection, qr5Var);
        }
        tag.j("editorInfo must be non-null");
        return null;
    }
}
