// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class of2 implements ResultCallback {
    public final /* synthetic */ dg2 a;
    public final /* synthetic */ rf2 b;

    public of2(rf2 rf2Var, dg2 dg2Var) {
        this.b = rf2Var;
        this.a = dg2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        dg2 dg2Var = this.a;
        ArrayList d = dg2Var.d((dg2Var.f.c ? 2 : 0) | 5);
        rf2 rf2Var = this.b;
        or7.f(rf2Var.a).d(new kb2(this, d, (byte) 9));
        rf2Var.Q1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
