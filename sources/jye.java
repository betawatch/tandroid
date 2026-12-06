// default package

import android.os.Build;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class jye {
    public static InputConnection a(InputConnection inputConnection, EditorInfo editorInfo, pu5 pu5Var) {
        if (editorInfo != null) {
            return Build.VERSION.SDK_INT >= 25 ? new nu5(inputConnection, pu5Var) : cx3.a(editorInfo).length == 0 ? inputConnection : new ou5(inputConnection, pu5Var);
        }
        i8d.i("editorInfo must be non-null");
        return null;
    }
}
