// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class dt5 extends InputConnectionWrapper {
    public final /* synthetic */ ft5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt5(InputConnection inputConnection, ft5 ft5Var) {
        super(inputConnection, false);
        this.a = ft5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        th4 th4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            th4Var = new th4((Object) new gt5(inputContentInfo), (byte) 10);
        }
        if (this.a.g(th4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
