// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class nw5 extends InputConnectionWrapper {
    public final /* synthetic */ pw5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw5(InputConnection inputConnection, pw5 pw5Var) {
        super(inputConnection, false);
        this.a = pw5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        wl4 wl4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            wl4Var = new wl4((Object) new qw5(inputContentInfo), (byte) 10);
        }
        if (this.a.d(wl4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
