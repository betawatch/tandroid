// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lh3 extends kdb {
    public final /* synthetic */ w27 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lh3(Context context, long j, w27 w27Var) {
        super(context);
        this.J = w27Var;
        this.a = new RectF();
        this.f = 0.0f;
        ho hoVar = new ho(false, true, true);
        this.r = hoVar;
        ho hoVar2 = new ho(false, true, false);
        this.s = hoVar2;
        hoVar.setCallback(this);
        hoVar2.setCallback(this);
        this.n = Long.valueOf(j);
        zc0 zc0Var = new zc0((ewb) null);
        zc0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = jh6.M0(2131752622, null);
            zc0Var.f(14);
            imageReceiver.U(null, zc0Var, null);
        } else {
            String G = fi3.G(imageReceiver, zc0Var, li7.s1(djc.t0).b2(j));
            this.w = G;
            this.w = ay3.m(G, null, false, null, 0);
        }
    }

    @Override // kdb
    public final void b() {
        w27 w27Var = this.J;
        i81 i81Var = (i81) w27Var.c;
        i81Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((c81) w27Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        i81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
