// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eb4 implements rb4, oq5 {
    public final /* synthetic */ nb4 a;

    public /* synthetic */ eb4(nb4 nb4Var) {
        this.a = nb4Var;
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        nb4 nb4Var = this.a;
        if (nb4Var.S >= 1.0f) {
            nb4Var.post(new db4(nb4Var, (byte) 1));
        }
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
    }
}
