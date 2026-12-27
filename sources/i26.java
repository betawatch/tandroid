// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i26 extends InputConnectionWrapper {
    public final /* synthetic */ k26 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i26(InputConnection inputConnection, k26 k26Var) {
        super(inputConnection, false);
        this.a = k26Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        gk3 gk3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            gk3Var = new gk3((Object) new l26(inputContentInfo), (byte) 16);
        }
        if (this.a.b(gk3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
