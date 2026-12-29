// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fg2 implements ResultCallback {
    public final /* synthetic */ tg2 a;
    public final /* synthetic */ ig2 b;

    public fg2(ig2 ig2Var, tg2 tg2Var) {
        this.b = ig2Var;
        this.a = tg2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        tg2 tg2Var = this.a;
        ArrayList d = tg2Var.d((tg2Var.f.c ? 2 : 0) | 5);
        ig2 ig2Var = this.b;
        ex7.f(ig2Var.a).d(new ac2(this, d, (byte) 10));
        ig2Var.T1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
