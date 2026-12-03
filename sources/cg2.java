// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class cg2 implements ResultCallback {
    public final /* synthetic */ rg2 a;
    public final /* synthetic */ fg2 b;

    public cg2(fg2 fg2Var, rg2 rg2Var) {
        this.b = fg2Var;
        this.a = rg2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        rg2 rg2Var = this.a;
        ArrayList d = rg2Var.d((rg2Var.f.c ? 2 : 0) | 5);
        fg2 fg2Var = this.b;
        es7.f(fg2Var.a).d(new yb2(this, d, (byte) 9));
        fg2Var.Q1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
