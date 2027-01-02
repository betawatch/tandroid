// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uf3 extends n2b {
    public final /* synthetic */ xy6 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf3(Context context, long j, xy6 xy6Var) {
        super(context);
        this.M = xy6Var;
        this.a = new RectF();
        this.f = 0.0f;
        wo woVar = new wo(false, true, true);
        this.r = woVar;
        wo woVar2 = new wo(false, true, false);
        this.s = woVar2;
        woVar.setCallback(this);
        woVar2.setCallback(this);
        this.n = Long.valueOf(j);
        md0 md0Var = new md0((ave) null);
        md0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.n0(this);
        if (j == Long.MAX_VALUE) {
            this.w = md6.M0(2131752590, null);
            md0Var.f(14);
            imageReceiver.S(null, md0Var, null);
        } else {
            String G = pth.G(imageReceiver, md0Var, rd7.w1(yhf.w0).f2(j));
            this.w = G;
            this.w = lw3.m(G, null, false, null, 0);
        }
    }

    @Override // n2b
    public final void b() {
        xy6 xy6Var = this.M;
        b81 b81Var = (b81) xy6Var.c;
        b81Var.d0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((u71) xy6Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        b81Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
