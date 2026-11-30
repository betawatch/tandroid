// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class dr5 extends InputConnectionWrapper {
    public final /* synthetic */ fr5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dr5(InputConnection inputConnection, fr5 fr5Var) {
        super(inputConnection, false);
        this.a = fr5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        hk4 hk4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            hk4Var = new hk4((Object) new gr5(inputContentInfo), (byte) 8);
        }
        if (this.a.a(hk4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
