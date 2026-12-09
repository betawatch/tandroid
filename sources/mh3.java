// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class mh3 extends pdb {
    public final /* synthetic */ i37 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mh3(Context context, long j, i37 i37Var) {
        super(context);
        this.J = i37Var;
        this.a = new RectF();
        this.f = 0.0f;
        ho hoVar = new ho(false, true, true);
        this.r = hoVar;
        ho hoVar2 = new ho(false, true, false);
        this.s = hoVar2;
        hoVar.setCallback(this);
        hoVar2.setCallback(this);
        this.n = Long.valueOf(j);
        zc0 zc0Var = new zc0((iwb) null);
        zc0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = kh6.M0(2131752621, null);
            zc0Var.f(14);
            imageReceiver.U(null, zc0Var, null);
        } else {
            String G = gi3.G(imageReceiver, zc0Var, xi7.s1(njc.t0).b2(j));
            this.w = G;
            this.w = dy3.m(G, null, false, null, 0);
        }
    }

    @Override // pdb
    public final void b() {
        i37 i37Var = this.J;
        i81 i81Var = (i81) i37Var.c;
        i81Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((c81) i37Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        i81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
