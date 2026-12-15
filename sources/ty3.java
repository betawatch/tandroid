// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ty3 implements au5 {
    public final /* synthetic */ uy3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ db7 c;
    public final /* synthetic */ vy3 d;

    public ty3(vy3 vy3Var, uy3 uy3Var, boolean z, db7 db7Var) {
        this.d = vy3Var;
        this.a = uy3Var;
        this.b = z;
        this.c = db7Var;
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
        db7 db7Var;
        if (this.b && (db7Var = this.c) != null && db7Var.H2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // au5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
    }
}
