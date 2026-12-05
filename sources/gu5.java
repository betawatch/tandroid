// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class gu5 extends InputConnectionWrapper {
    public final /* synthetic */ iu5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu5(InputConnection inputConnection, iu5 iu5Var) {
        super(inputConnection, false);
        this.a = iu5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        yi4 yi4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            yi4Var = new yi4((Object) new ju5(inputContentInfo), (byte) 10);
        }
        if (this.a.d(yi4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
