// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qb2 implements xr5 {
    public boolean a;
    public final /* synthetic */ d51 b;
    public final /* synthetic */ f51 c;

    public qb2(f51 f51Var, d51 d51Var) {
        this.c = f51Var;
        this.b = d51Var;
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
        d99 d99Var;
        il0 il0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof d99;
            d51 d51Var = this.b;
            if (z && (il0Var = (d99Var = (d99) drawable).C0) != null && il0Var.h()) {
                d99Var.B0 = new kz1(this, d51Var, (byte) 27);
            } else {
                this.c.d();
                d51Var.run();
            }
        }
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
