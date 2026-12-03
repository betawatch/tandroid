// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class bh3 extends wab {
    public final /* synthetic */ o17 J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bh3(Context context, long j, o17 o17Var) {
        super(context);
        this.J = o17Var;
        this.a = new RectF();
        this.f = 0.0f;
        un unVar = new un(false, true, true);
        this.r = unVar;
        un unVar2 = new un(false, true, false);
        this.s = unVar2;
        unVar.setCallback(this);
        unVar2.setCallback(this);
        this.n = Long.valueOf(j);
        pc0 pc0Var = new pc0((stb) null);
        pc0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.p0(this);
        if (j == Long.MAX_VALUE) {
            this.w = qf6.M0(2131752620, null);
            pc0Var.f(14);
            imageReceiver.U(null, pc0Var, null);
        } else {
            String G = vh3.G(imageReceiver, pc0Var, ah7.s1(ygc.t0).b2(j));
            this.w = G;
            this.w = tx3.m(G, null, false, null, 0);
        }
    }

    @Override // wab
    public final void b() {
        o17 o17Var = this.J;
        y71 y71Var = (y71) o17Var.c;
        y71Var.a0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((s71) o17Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        y71Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
