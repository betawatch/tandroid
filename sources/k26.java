// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class k26 extends InputConnectionWrapper {
    public final /* synthetic */ m26 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k26(InputConnection inputConnection, m26 m26Var) {
        super(inputConnection, false);
        this.a = m26Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        hk3 hk3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            hk3Var = new hk3((Object) new n26(inputContentInfo), (byte) 16);
        }
        if (this.a.b(hk3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
