// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
