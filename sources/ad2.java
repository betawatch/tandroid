// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ad2 implements uy5 {
    public boolean a;
    public final /* synthetic */ z51 b;
    public final /* synthetic */ b61 c;

    public ad2(b61 b61Var, z51 z51Var) {
        this.c = b61Var;
        this.b = z51Var;
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
        bi9 bi9Var;
        em0 em0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof bi9;
            z51 z51Var = this.b;
            if (z && (em0Var = (bi9Var = (bi9) drawable).D0) != null && em0Var.h()) {
                bi9Var.C0 = new e02(this, z51Var, (byte) 27);
            } else {
                this.c.d();
                z51Var.run();
            }
        }
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
