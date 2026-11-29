// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class rf2 implements ResultCallback {
    public final /* synthetic */ gg2 a;
    public final /* synthetic */ uf2 b;

    public rf2(uf2 uf2Var, gg2 gg2Var) {
        this.b = uf2Var;
        this.a = gg2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        gg2 gg2Var = this.a;
        ArrayList d = gg2Var.d((gg2Var.f.c ? 2 : 0) | 5);
        uf2 uf2Var = this.b;
        op7.f(uf2Var.a).d(new hb2(this, d, (byte) 11));
        uf2Var.U1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
