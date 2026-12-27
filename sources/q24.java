// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class q24 implements rz5 {
    public final /* synthetic */ r24 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ hh7 c;
    public final /* synthetic */ s24 d;

    public q24(s24 s24Var, r24 r24Var, boolean z, hh7 hh7Var) {
        this.d = s24Var;
        this.a = r24Var;
        this.b = z;
        this.c = hh7Var;
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
        hh7 hh7Var;
        if (this.b && (hh7Var = this.c) != null && hh7Var.P2() && imageReceiver.x() != null && imageReceiver.x().y == null) {
            try {
                this.d.K.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.x() != null) {
            imageReceiver2.x().J(0, false, true);
        }
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }
}
