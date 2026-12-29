// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class qz3 implements fu5 {
    public final /* synthetic */ rz3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ dc7 c;
    public final /* synthetic */ sz3 d;

    public qz3(sz3 sz3Var, rz3 rz3Var, boolean z, dc7 dc7Var) {
        this.d = sz3Var;
        this.a = rz3Var;
        this.b = z;
        this.c = dc7Var;
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
        dc7 dc7Var;
        if (this.b && (dc7Var = this.c) != null && dc7Var.R2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }
}
