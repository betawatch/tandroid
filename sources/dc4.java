// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc4 implements tc4, at5 {
    public final /* synthetic */ oc4 a;

    public /* synthetic */ dc4(oc4 oc4Var) {
        this.a = oc4Var;
    }

    @Override // at5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        oc4 oc4Var = this.a;
        if (oc4Var.d0 >= 1.0f) {
            oc4Var.post(new cc4(oc4Var, (byte) 1));
        }
    }

    @Override // at5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // at5
    public final void y0(int i, Drawable drawable) {
    }
}
