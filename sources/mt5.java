// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class mt5 extends InputConnectionWrapper {
    public final /* synthetic */ ot5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mt5(InputConnection inputConnection, ot5 ot5Var) {
        super(inputConnection, false);
        this.a = ot5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        lh3 lh3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            lh3Var = new lh3((Object) new pt5(inputContentInfo), (byte) 13);
        }
        if (this.a.b(lh3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
