// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class sg2 implements ResultCallback {
    public final /* synthetic */ hh2 a;
    public final /* synthetic */ vg2 b;

    public sg2(vg2 vg2Var, hh2 hh2Var) {
        this.b = vg2Var;
        this.a = hh2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        hh2 hh2Var = this.a;
        ArrayList d = hh2Var.d((hh2Var.f.c ? 2 : 0) | 5);
        vg2 vg2Var = this.b;
        xw7.f(vg2Var.a).d(new jc2(this, d, (byte) 8));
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
