// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ac4 implements rc4, xr5 {
    public final /* synthetic */ mc4 a;

    public /* synthetic */ ac4(mc4 mc4Var) {
        this.a = mc4Var;
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        mc4 mc4Var = this.a;
        if (mc4Var.d0 >= 1.0f) {
            mc4Var.post(new zb4(mc4Var, (byte) 1));
        }
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }
}
