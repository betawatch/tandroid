// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class of3 extends y8b {
    public final /* synthetic */ vz6 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of3(Context context, long j, vz6 vz6Var) {
        super(context);
        this.J = vz6Var;
        this.a = new RectF();
        this.f = 0.0f;
        hn hnVar = new hn(false, true, true);
        this.r = hnVar;
        hn hnVar2 = new hn(false, true, false);
        this.s = hnVar2;
        hnVar.setCallback(this);
        hnVar2.setCallback(this);
        this.n = Long.valueOf(j);
        rb0 rb0Var = new rb0((trb) null);
        rb0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = xd6.M0(2131752620, null);
            rb0Var.f(14);
            imageReceiver.U(null, rb0Var, null);
        } else {
            String G = ig3.G(imageReceiver, rb0Var, ef7.s1(wec.t0).b2(j));
            this.w = G;
            this.w = bw3.m(G, null, false, null, 0);
        }
    }

    @Override // y8b
    public final void b() {
        vz6 vz6Var = this.J;
        a71 a71Var = (a71) vz6Var.c;
        a71Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((u61) vz6Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        a71Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
