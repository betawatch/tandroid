// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class il3 extends mnb {
    public final /* synthetic */ ea7 M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il3(Context context, long j, ea7 ea7Var) {
        super(context);
        this.M = ea7Var;
        this.a = new RectF();
        this.f = 0.0f;
        hp hpVar = new hp(false, true, true);
        this.r = hpVar;
        hp hpVar2 = new hp(false, true, false);
        this.s = hpVar2;
        hpVar.setCallback(this);
        hpVar2.setCallback(this);
        this.n = Long.valueOf(j);
        je0 je0Var = new je0((bqd) null);
        je0Var.p = 1.5f;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.h = imageReceiver;
        imageReceiver.o0(this);
        if (j == Long.MAX_VALUE) {
            this.w = oo6.M0(2131752590, null);
            je0Var.f(14);
            imageReceiver.T(null, je0Var, null);
        } else {
            String G = cm3.G(imageReceiver, je0Var, wp7.w1(aee.w0).f2(j));
            this.w = G;
            this.w = o24.m(G, null, false, null, 0);
        }
    }

    @Override // mnb
    public final void b() {
        ea7 ea7Var = this.M;
        w91 w91Var = (w91) ea7Var.c;
        w91Var.d0.dismiss();
        Bundle bundle = new Bundle();
        long j = ((p91) ea7Var.b).a;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        w91Var.presentFragment(new ProfileActivity(bundle, null));
    }
}
