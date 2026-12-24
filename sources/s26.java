// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class s26 extends InputConnectionWrapper {
    public final /* synthetic */ u26 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s26(InputConnection inputConnection, u26 u26Var) {
        super(inputConnection, false);
        this.a = u26Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        oo4 oo4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            oo4Var = new oo4((Object) new v26(inputContentInfo), (byte) 10);
        }
        if (this.a.b(oo4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
