// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class jh4 implements ai4, xz5 {
    public final /* synthetic */ vh4 a;

    public /* synthetic */ jh4(vh4 vh4Var) {
        this.a = vh4Var;
    }

    @Override // xz5
    public final void s(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        vh4 vh4Var = this.a;
        if (vh4Var.h0 >= 1.0f) {
            vh4Var.post(new ih4(vh4Var, (byte) 1));
        }
    }

    @Override // xz5
    public final void r(ImageReceiver imageReceiver) {
    }

    @Override // xz5
    public final void A(int i, Drawable drawable) {
    }
}
