// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class lb4 implements cc4, xq5 {
    public final /* synthetic */ xb4 a;

    public /* synthetic */ lb4(xb4 xb4Var) {
        this.a = xb4Var;
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        xb4 xb4Var = this.a;
        if (xb4Var.h0 >= 1.0f) {
            xb4Var.post(new kb4(xb4Var, (byte) 1));
        }
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }
}
