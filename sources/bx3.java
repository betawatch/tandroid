// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class bx3 implements nq5 {
    public final /* synthetic */ cx3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ dx3 d;

    public bx3(dx3 dx3Var, cx3 cx3Var, boolean z, z77 z77Var) {
        this.d = dx3Var;
        this.a = cx3Var;
        this.b = z;
        this.c = z77Var;
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
        z77 z77Var;
        if (this.b && (z77Var = this.c) != null && z77Var.F2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().I(0, false, true);
        }
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }
}
