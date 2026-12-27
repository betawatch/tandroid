// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ni2 implements ResultCallback {
    public final /* synthetic */ ej2 a;
    public final /* synthetic */ si2 b;

    public ni2(si2 si2Var, ej2 ej2Var) {
        this.b = si2Var;
        this.a = ej2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        ArrayList d = this.a.d(7);
        si2 si2Var = this.b;
        q28.f(si2Var.a).d(new be2(this, d, (byte) 9));
        si2Var.T1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
