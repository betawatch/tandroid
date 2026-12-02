// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class bg2 implements ResultCallback {
    public final /* synthetic */ qg2 a;
    public final /* synthetic */ eg2 b;

    public bg2(eg2 eg2Var, qg2 qg2Var) {
        this.b = eg2Var;
        this.a = qg2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        qg2 qg2Var = this.a;
        ArrayList d = qg2Var.d((qg2Var.f.c ? 2 : 0) | 5);
        eg2 eg2Var = this.b;
        es7.f(eg2Var.a).d(new xb2(this, d, (byte) 9));
        eg2Var.Q1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
