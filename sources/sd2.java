// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sd2 implements rz5 {
    public boolean a;
    public final /* synthetic */ s61 b;
    public final /* synthetic */ u61 c;

    public sd2(u61 u61Var, s61 s61Var) {
        this.c = u61Var;
        this.b = s61Var;
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
        qi9 qi9Var;
        bn0 bn0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof qi9;
            s61 s61Var = this.b;
            if (z && (bn0Var = (qi9Var = (qi9) drawable).D0) != null && bn0Var.h()) {
                qi9Var.C0 = new u02(this, s61Var, (byte) 28);
            } else {
                this.c.d();
                s61Var.run();
            }
        }
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
