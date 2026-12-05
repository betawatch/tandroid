// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lb2 implements qr5 {
    public boolean a;
    public final /* synthetic */ y41 b;
    public final /* synthetic */ a51 c;

    public lb2(a51 a51Var, y41 y41Var) {
        this.c = a51Var;
        this.b = y41Var;
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
        u89 u89Var;
        cl0 cl0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof u89;
            y41 y41Var = this.b;
            if (z && (cl0Var = (u89Var = (u89) drawable).C0) != null && cl0Var.h()) {
                u89Var.B0 = new fz1(this, y41Var, (byte) 27);
            } else {
                this.c.d();
                y41Var.run();
            }
        }
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
