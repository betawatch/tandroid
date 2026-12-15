// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rg2 implements ResultCallback {
    public final /* synthetic */ hh2 a;
    public final /* synthetic */ vg2 b;

    public rg2(vg2 vg2Var, hh2 hh2Var) {
        this.b = vg2Var;
        this.a = hh2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ArrayList d = this.a.d(7);
        vg2 vg2Var = this.b;
        rv7.f(vg2Var.a).d(new kc2(this, d, (byte) 7));
        vg2Var.Q1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
