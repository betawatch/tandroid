// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ni3 extends veb {
    public final /* synthetic */ c57 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni3(Context context, long j, c57 c57Var) {
        super(context);
        this.M = c57Var;
        this.a = new RectF();
        this.f = 0.0f;
        uo uoVar = new uo(false, true, true);
        this.r = uoVar;
        uo uoVar2 = new uo(false, true, false);
        this.s = uoVar2;
        uoVar.setCallback(this);
        uoVar2.setCallback(this);
        this.n = Long.valueOf(j);
        sd0 sd0Var = new sd0((ule) null);
        sd0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.n0(this);
        if (j == Long.MAX_VALUE) {
            this.w = fj6.M0(2131752590, null);
            sd0Var.f(14);
            imageReceiver.S(null, sd0Var, null);
        } else {
            String G = gj3.G(imageReceiver, sd0Var, mk7.w1(t9f.w0).f2(j));
            this.w = G;
            this.w = oz3.m(G, null, false, null, 0);
        }
    }

    @Override // veb
    public final void b() {
        c57 c57Var = this.M;
        t81 t81Var = (t81) c57Var.c;
        t81Var.d0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((m81) c57Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        t81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
