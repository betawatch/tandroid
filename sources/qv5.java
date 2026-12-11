// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class qv5 extends InputConnectionWrapper {
    public final /* synthetic */ sv5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv5(InputConnection inputConnection, sv5 sv5Var) {
        super(inputConnection, false);
        this.a = sv5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        dd3 dd3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            dd3Var = new dd3((Object) new tv5(inputContentInfo), (byte) 14);
        }
        if (this.a.e(dd3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
