// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rv5 extends InputConnectionWrapper {
    public final /* synthetic */ tv5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rv5(InputConnection inputConnection, tv5 tv5Var) {
        super(inputConnection, false);
        this.a = tv5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        wr3 wr3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            wr3Var = new wr3((Object) new uv5(inputContentInfo), (byte) 11);
        }
        if (this.a.e(wr3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
