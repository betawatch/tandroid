// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class pi2 implements ResultCallback {
    public final /* synthetic */ fj2 a;
    public final /* synthetic */ ti2 b;

    public pi2(ti2 ti2Var, fj2 fj2Var) {
        this.b = ti2Var;
        this.a = fj2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        fj2 fj2Var = this.a;
        ArrayList d = fj2Var.d((fj2Var.f.c ? 2 : 0) | 5);
        ti2 ti2Var = this.b;
        e38.f(ti2Var.a).d(new ce2(this, d, (byte) 10));
        ti2Var.T1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
