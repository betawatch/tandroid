// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class td2 implements tz5 {
    public boolean a;
    public final /* synthetic */ t61 b;
    public final /* synthetic */ v61 c;

    public td2(v61 v61Var, t61 t61Var) {
        this.c = v61Var;
        this.b = t61Var;
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
        qj9 qj9Var;
        bn0 bn0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof qj9;
            t61 t61Var = this.b;
            if (z && (bn0Var = (qj9Var = (qj9) drawable).D0) != null && bn0Var.h()) {
                qj9Var.C0 = new v02(this, t61Var, (byte) 28);
            } else {
                this.c.d();
                t61Var.run();
            }
        }
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
