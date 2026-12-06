// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class nu5 extends InputConnectionWrapper {
    public final /* synthetic */ pu5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu5(InputConnection inputConnection, pu5 pu5Var) {
        super(inputConnection, false);
        this.a = pu5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        kt4 kt4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            kt4Var = new kt4((Object) new qu5(inputContentInfo), (byte) 6);
        }
        if (this.a.e(kt4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
