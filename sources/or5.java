// default package

import android.os.Build;
import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class or5 extends InputConnectionWrapper {
    public final /* synthetic */ qr5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public or5(InputConnection inputConnection, qr5 qr5Var) {
        super(inputConnection, false);
        this.a = qr5Var;
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean commitContent(InputContentInfo inputContentInfo, int i, Bundle bundle) {
        ya3 ya3Var = null;
        if (inputContentInfo != null && Build.VERSION.SDK_INT >= 25) {
            ya3Var = new ya3((Object) new rr5(inputContentInfo), (byte) 16);
        }
        if (this.a.b(ya3Var, i, bundle)) {
            return true;
        }
        return super.commitContent(inputContentInfo, i, bundle);
    }
}
