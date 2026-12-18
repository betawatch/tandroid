// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class o14 implements uy5 {
    public final /* synthetic */ p14 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ ug7 c;
    public final /* synthetic */ q14 d;

    public o14(q14 q14Var, p14 p14Var, boolean z, ug7 ug7Var) {
        this.d = q14Var;
        this.a = p14Var;
        this.b = z;
        this.c = ug7Var;
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
        ug7 ug7Var;
        if (this.b && (ug7Var = this.c) != null && ug7Var.K2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }
}
