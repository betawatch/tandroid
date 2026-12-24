// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class ax5 extends InputConnectionWrapper {
    public final /* synthetic */ cx5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax5(InputConnection inputConnection, cx5 cx5Var) {
        super(inputConnection, false);
        this.a = cx5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        pr4 pr4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            pr4Var = new pr4((Object) new dx5(inputContentInfo), (byte) 8);
        }
        if (this.a.a(pr4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
