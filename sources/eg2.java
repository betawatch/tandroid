// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eg2 implements ResultCallback {
    public final /* synthetic */ sg2 a;
    public final /* synthetic */ hg2 b;

    public eg2(hg2 hg2Var, sg2 sg2Var) {
        this.b = hg2Var;
        this.a = sg2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        sg2 sg2Var = this.a;
        ArrayList d = sg2Var.d((sg2Var.f.c ? 2 : 0) | 5);
        hg2 hg2Var = this.b;
        yv7.f(hg2Var.a).d(new zb2(this, d, (byte) 10));
        hg2Var.T1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
