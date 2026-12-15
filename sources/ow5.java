// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ow5 extends InputConnectionWrapper {
    public final /* synthetic */ qw5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ow5(InputConnection inputConnection, qw5 qw5Var) {
        super(inputConnection, false);
        this.a = qw5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        xl4 xl4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            xl4Var = new xl4((Object) new rw5(inputContentInfo), (byte) 10);
        }
        if (this.a.d(xl4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
