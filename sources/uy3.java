// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class uy3 implements ku5 {
    public final /* synthetic */ vy3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ fc7 c;
    public final /* synthetic */ wy3 d;

    public uy3(wy3 wy3Var, vy3 vy3Var, boolean z, fc7 fc7Var) {
        this.d = wy3Var;
        this.a = vy3Var;
        this.b = z;
        this.c = fc7Var;
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
        fc7 fc7Var;
        if (this.b && (fc7Var = this.c) != null && fc7Var.L2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }
}
