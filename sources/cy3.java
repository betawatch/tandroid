// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class cy3 implements at5 {
    public final /* synthetic */ dy3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ca7 c;
    public final /* synthetic */ ey3 d;

    public cy3(ey3 ey3Var, dy3 dy3Var, boolean z, ca7 ca7Var) {
        this.d = ey3Var;
        this.a = dy3Var;
        this.b = z;
        this.c = ca7Var;
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
        ca7 ca7Var;
        if (this.b && (ca7Var = this.c) != null && ca7Var.G2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().J(0, false, true);
        }
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }
}
