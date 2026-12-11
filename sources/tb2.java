// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tb2 implements at5 {
    public boolean a;
    public final /* synthetic */ i51 b;
    public final /* synthetic */ k51 c;

    public tb2(k51 k51Var, i51 i51Var) {
        this.c = k51Var;
        this.b = i51Var;
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
        z99 z99Var;
        ol0 ol0Var;
        if (this.a) {
            return;
        }
        if ((i == 0 || i == 3) && drawable != null) {
            this.a = true;
            boolean z = drawable instanceof z99;
            i51 i51Var = this.b;
            if (z && (ol0Var = (z99Var = (z99) drawable).C0) != null && ol0Var.h()) {
                z99Var.B0 = new gz1(this, i51Var, (byte) 28);
            } else {
                this.c.d();
                i51Var.run();
            }
        }
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
    }
}
