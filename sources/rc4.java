// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc4 implements hd4, ku5 {
    public final /* synthetic */ cd4 a;

    public /* synthetic */ rc4(cd4 cd4Var) {
        this.a = cd4Var;
    }

    @Override // ku5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        cd4 cd4Var = this.a;
        if (cd4Var.e0 >= 1.0f) {
            cd4Var.post(new qc4(cd4Var, (byte) 1));
        }
    }

    @Override // ku5
    public final void o(ImageReceiver imageReceiver) {
    }

    @Override // ku5
    public final void G(int i, Drawable drawable) {
    }
}
