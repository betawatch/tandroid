// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ue2 implements ResultCallback {
    public final /* synthetic */ jf2 a;
    public final /* synthetic */ xe2 b;

    public ue2(xe2 xe2Var, jf2 jf2Var) {
        this.b = xe2Var;
        this.a = jf2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        jf2 jf2Var = this.a;
        ArrayList d = jf2Var.d((jf2Var.f.c ? 2 : 0) | 5);
        xe2 xe2Var = this.b;
        ep7.f(xe2Var.a).d(new la2(this, d, (byte) 10));
        xe2Var.U1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
