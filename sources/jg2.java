// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class jg2 implements ResultCallback {
    public final /* synthetic */ yg2 a;
    public final /* synthetic */ mg2 b;

    public jg2(mg2 mg2Var, yg2 yg2Var) {
        this.b = mg2Var;
        this.a = yg2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        yg2 yg2Var = this.a;
        ArrayList d = yg2Var.d((yg2Var.f.c ? 2 : 0) | 5);
        mg2 mg2Var = this.b;
        ru7.f(mg2Var.a).d(new bc2(this, d, (byte) 10));
        mg2Var.Q1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
