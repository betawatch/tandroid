// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class r24 implements tz5 {
    public final /* synthetic */ s24 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ vh7 c;
    public final /* synthetic */ t24 d;

    public r24(t24 t24Var, s24 s24Var, boolean z, vh7 vh7Var) {
        this.d = t24Var;
        this.a = s24Var;
        this.b = z;
        this.c = vh7Var;
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
        vh7 vh7Var;
        if (this.b && (vh7Var = this.c) != null && vh7Var.P2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }
}
