// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ux3 implements hr5 {
    public final /* synthetic */ vx3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ s87 c;
    public final /* synthetic */ wx3 d;

    public ux3(wx3 wx3Var, vx3 vx3Var, boolean z, s87 s87Var) {
        this.d = wx3Var;
        this.a = vx3Var;
        this.b = z;
        this.c = s87Var;
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
        s87 s87Var;
        if (this.b && (s87Var = this.c) != null && s87Var.F2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }
}
