// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class da2 implements no5 {
    public boolean a;
    public final /* synthetic */ a41 b;
    public final /* synthetic */ c41 c;

    public da2(c41 c41Var, a41 a41Var) {
        this.c = c41Var;
        this.b = a41Var;
    }

    @Override // no5
    public final void z(int i, Drawable drawable) {
        j49 j49Var;
        ek0 ek0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof j49;
            a41 a41Var = this.b;
            if (z && (ek0Var = (j49Var = (j49) drawable).C0) != null && ek0Var.g()) {
                j49Var.B0 = new gy1(this, a41Var, (byte) 28);
            } else {
                this.c.d();
                a41Var.run();
            }
        }
    }

    @Override // no5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // no5
    public final void v(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
