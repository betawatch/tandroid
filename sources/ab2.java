// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ab2 implements jp5 {
    public boolean a;
    public final /* synthetic */ z41 b;
    public final /* synthetic */ b51 c;

    public ab2(b51 b51Var, z41 z41Var) {
        this.c = b51Var;
        this.b = z41Var;
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
        q49 q49Var;
        el0 el0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof q49;
            z41 z41Var = this.b;
            if (z && (el0Var = (q49Var = (q49) drawable).C0) != null && el0Var.g()) {
                q49Var.B0 = new zy1(this, z41Var, (byte) 29);
            } else {
                this.c.d();
                z41Var.run();
            }
        }
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
