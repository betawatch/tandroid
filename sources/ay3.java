// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ay3 implements xr5 {
    public final /* synthetic */ by3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ k97 c;
    public final /* synthetic */ cy3 d;

    public ay3(cy3 cy3Var, by3 by3Var, boolean z, k97 k97Var) {
        this.d = cy3Var;
        this.a = by3Var;
        this.b = z;
        this.c = k97Var;
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
        k97 k97Var;
        if (this.b && (k97Var = this.c) != null && k97Var.G2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }
}
