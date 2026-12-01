// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bx3 implements oq5 {
    public final /* synthetic */ cx3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ a87 c;
    public final /* synthetic */ dx3 d;

    public bx3(dx3 dx3Var, cx3 cx3Var, boolean z, a87 a87Var) {
        this.d = dx3Var;
        this.a = cx3Var;
        this.b = z;
        this.c = a87Var;
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
        a87 a87Var;
        if (this.b && (a87Var = this.c) != null && a87Var.F2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().I(0, false, true);
        }
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
    }
}
