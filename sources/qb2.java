// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qb2 implements du5 {
    public boolean a;
    public final /* synthetic */ q51 b;
    public final /* synthetic */ s51 c;

    public qb2(s51 s51Var, q51 q51Var) {
        this.c = s51Var;
        this.b = q51Var;
    }

    @Override // du5
    public final void J(int i, Drawable drawable) {
        pa9 pa9Var;
        fm0 fm0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof pa9;
            q51 q51Var = this.b;
            if (z && (fm0Var = (pa9Var = (pa9) drawable).D0) != null && fm0Var.h()) {
                pa9Var.C0 = new az1(this, q51Var, (byte) 28);
            } else {
                this.c.d();
                q51Var.run();
            }
        }
    }

    @Override // du5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // du5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
