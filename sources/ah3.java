// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ah3 extends wab {
    public final /* synthetic */ n17 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah3(Context context, long j, n17 n17Var) {
        super(context);
        this.J = n17Var;
        this.a = new RectF();
        this.f = 0.0f;
        tn tnVar = new tn(false, true, true);
        this.r = tnVar;
        tn tnVar2 = new tn(false, true, false);
        this.s = tnVar2;
        tnVar.setCallback(this);
        tnVar2.setCallback(this);
        this.n = Long.valueOf(j);
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = pf6.M0(2131752620, null);
            oc0Var.f(14);
            imageReceiver.U(null, oc0Var, null);
        } else {
            String G = uh3.G(imageReceiver, oc0Var, zg7.s1(ygc.t0).b2(j));
            this.w = G;
            this.w = sx3.m(G, null, false, null, 0);
        }
    }

    @Override // wab
    public final void b() {
        n17 n17Var = this.J;
        x71 x71Var = (x71) n17Var.c;
        x71Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((r71) n17Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        x71Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
