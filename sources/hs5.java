// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class hs5 extends InputConnectionWrapper {
    public final /* synthetic */ js5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs5(InputConnection inputConnection, js5 js5Var) {
        super(inputConnection, false);
        this.a = js5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        bj4 bj4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            bj4Var = new bj4((Object) new ks5(inputContentInfo), (byte) 8);
        }
        if (this.a.e(bj4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
