// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class lw5 extends InputConnectionWrapper {
    public final /* synthetic */ nw5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lw5(InputConnection inputConnection, nw5 nw5Var) {
        super(inputConnection, false);
        this.a = nw5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        ul4 ul4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            ul4Var = new ul4((Object) new ow5(inputContentInfo), (byte) 10);
        }
        if (this.a.d(ul4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
