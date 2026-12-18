// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l16 extends InputConnectionWrapper {
    public final /* synthetic */ n16 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l16(InputConnection inputConnection, n16 n16Var) {
        super(inputConnection, false);
        this.a = n16Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        kn4 kn4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            kn4Var = new kn4(new o16(inputContentInfo));
        }
        if (this.a.b(kn4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
