// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class qw5 extends InputConnectionWrapper {
    public final /* synthetic */ sw5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw5(InputConnection inputConnection, sw5 sw5Var) {
        super(inputConnection, false);
        this.a = sw5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        xl4 xl4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            xl4Var = new xl4((Object) new tw5(inputContentInfo), (byte) 10);
        }
        if (this.a.d(xl4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
