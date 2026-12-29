// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class md4 implements de4, fu5 {
    public final /* synthetic */ yd4 a;

    public /* synthetic */ md4(yd4 yd4Var) {
        this.a = yd4Var;
    }

    @Override // fu5
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        yd4 yd4Var = this.a;
        if (yd4Var.h0 >= 1.0f) {
            yd4Var.post(new ld4(yd4Var, (byte) 1));
        }
    }

    @Override // fu5
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override // fu5
    public final void J(int i, Drawable drawable) {
    }
}
