// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class kg2 implements ResultCallback {
    public final /* synthetic */ zg2 a;
    public final /* synthetic */ ng2 b;

    public kg2(ng2 ng2Var, zg2 zg2Var) {
        this.b = ng2Var;
        this.a = zg2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        zg2 zg2Var = this.a;
        ArrayList d = zg2Var.d((zg2Var.f.c ? 2 : 0) | 5);
        ng2 ng2Var = this.b;
        dv7.f(ng2Var.a).d(new dc2(this, d, (byte) 10));
        ng2Var.Q1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
