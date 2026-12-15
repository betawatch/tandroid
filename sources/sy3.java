// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class sy3 implements xt5 {
    public final /* synthetic */ ty3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ab7 c;
    public final /* synthetic */ uy3 d;

    public sy3(uy3 uy3Var, ty3 ty3Var, boolean z, ab7 ab7Var) {
        this.d = uy3Var;
        this.a = ty3Var;
        this.b = z;
        this.c = ab7Var;
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
        ab7 ab7Var;
        if (this.b && (ab7Var = this.c) != null && ab7Var.H2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
    }
}
