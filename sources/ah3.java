// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ah3 extends vab {
    public final /* synthetic */ m17 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah3(Context context, long j, m17 m17Var) {
        super(context);
        this.J = m17Var;
        this.a = new RectF();
        this.f = 0.0f;
        tn tnVar = new tn(false, true, true);
        this.r = tnVar;
        tn tnVar2 = new tn(false, true, false);
        this.s = tnVar2;
        tnVar.setCallback(this);
        tnVar2.setCallback(this);
        this.n = Long.valueOf(j);
        oc0 oc0Var = new oc0((rtb) null);
        oc0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = of6.M0(2131752620, null);
            oc0Var.f(14);
            imageReceiver.U(null, oc0Var, null);
        } else {
            String G = uh3.G(imageReceiver, oc0Var, yg7.s1(xgc.t0).b2(j));
            this.w = G;
            this.w = sx3.m(G, null, false, null, 0);
        }
    }

    @Override // vab
    public final void b() {
        m17 m17Var = this.J;
        x71 x71Var = (x71) m17Var.c;
        x71Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((r71) m17Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        x71Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
