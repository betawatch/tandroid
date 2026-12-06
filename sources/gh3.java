// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class gh3 extends ucb {
    public final /* synthetic */ e27 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh3(Context context, long j, e27 e27Var) {
        super(context);
        this.J = e27Var;
        this.a = new RectF();
        this.f = 0.0f;
        zn znVar = new zn(false, true, true);
        this.r = znVar;
        zn znVar2 = new zn(false, true, false);
        this.s = znVar2;
        znVar.setCallback(this);
        znVar2.setCallback(this);
        this.n = Long.valueOf(j);
        uc0 uc0Var = new uc0((nvb) null);
        uc0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = fg6.M0(2131752621, null);
            uc0Var.f(14);
            imageReceiver.U(null, uc0Var, null);
        } else {
            String G = ai3.G(imageReceiver, uc0Var, qh7.s1(uic.t0).b2(j));
            this.w = G;
            this.w = yx3.m(G, null, false, null, 0);
        }
    }

    @Override // ucb
    public final void b() {
        e27 e27Var = this.J;
        d81 d81Var = (d81) e27Var.c;
        d81Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((x71) e27Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        d81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
