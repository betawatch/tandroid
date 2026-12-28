// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uw5 extends InputConnectionWrapper {
    public final /* synthetic */ ww5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw5(InputConnection inputConnection, ww5 ww5Var) {
        super(inputConnection, false);
        this.a = ww5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        mk4 mk4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            mk4Var = new mk4(new xw5(inputContentInfo));
        }
        if (this.a.b(mk4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
