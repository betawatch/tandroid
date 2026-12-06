// default package

import android.widget.Toast;
import java.util.ArrayList;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gg2 implements ResultCallback {
    public final /* synthetic */ vg2 a;
    public final /* synthetic */ jg2 b;

    public gg2(jg2 jg2Var, vg2 vg2Var) {
        this.b = jg2Var;
        this.a = vg2Var;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onComplete(Object obj) {
        vg2 vg2Var = this.a;
        ArrayList d = vg2Var.d((vg2Var.f.c ? 2 : 0) | 5);
        jg2 jg2Var = this.b;
        yt7.f(jg2Var.a).d(new cc2(this, d, (byte) 9));
        jg2Var.Q1 = false;
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(TLRPC.TL_error tL_error) {
        Toast.makeText(this.b.getContext(), tL_error.text, 0).show();
    }

    @Override // org.telegram.tgnet.ResultCallback
    public final void onError(Throwable th) {
    }
}
