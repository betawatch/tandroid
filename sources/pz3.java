// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pz3 implements du5 {
    public final /* synthetic */ qz3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ xa7 c;
    public final /* synthetic */ rz3 d;

    public pz3(rz3 rz3Var, qz3 qz3Var, boolean z, xa7 xa7Var) {
        this.d = rz3Var;
        this.a = qz3Var;
        this.b = z;
        this.c = xa7Var;
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
        xa7 xa7Var;
        if (this.b && (xa7Var = this.c) != null && xa7Var.Q2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
    }
}
