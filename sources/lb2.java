// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class lb2 implements ir5 {
    public boolean a;
    public final /* synthetic */ x41 b;
    public final /* synthetic */ z41 c;

    public lb2(z41 z41Var, x41 x41Var) {
        this.c = z41Var;
        this.b = x41Var;
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
        l79 l79Var;
        bl0 bl0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof l79;
            x41 x41Var = this.b;
            if (z && (bl0Var = (l79Var = (l79) drawable).C0) != null && bl0Var.g()) {
                l79Var.B0 = new fz1(this, x41Var, (byte) 27);
            } else {
                this.c.d();
                x41Var.run();
            }
        }
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
