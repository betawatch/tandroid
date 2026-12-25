// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class o26 extends InputConnectionWrapper {
    public final /* synthetic */ q26 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o26(InputConnection inputConnection, q26 q26Var) {
        super(inputConnection, false);
        this.a = q26Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        mo4 mo4Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            mo4Var = new mo4((Object) new r26(inputContentInfo), (byte) 10);
        }
        if (this.a.b(mo4Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
