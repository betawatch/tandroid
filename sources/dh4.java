// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dh4 implements uh4, rz5 {
    public final /* synthetic */ ph4 a;

    public /* synthetic */ dh4(ph4 ph4Var) {
        this.a = ph4Var;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        ph4 ph4Var = this.a;
        if (ph4Var.h0 >= 1.0f) {
            ph4Var.post(new ch4(ph4Var, (byte) 1));
        }
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }
}
