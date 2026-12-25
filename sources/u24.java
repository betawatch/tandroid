// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class u24 implements xz5 {
    public final /* synthetic */ v24 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ qh7 c;
    public final /* synthetic */ w24 d;

    public u24(w24 w24Var, v24 v24Var, boolean z, qh7 qh7Var) {
        this.d = w24Var;
        this.a = v24Var;
        this.b = z;
        this.c = qh7Var;
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
        qh7 qh7Var;
        if (this.b && (qh7Var = this.c) != null && qh7Var.P2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
    }
}
