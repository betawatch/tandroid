// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg4 implements yg4, uy5 {
    public final /* synthetic */ tg4 a;

    public /* synthetic */ hg4(tg4 tg4Var) {
        this.a = tg4Var;
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        tg4 tg4Var = this.a;
        if (tg4Var.g0 >= 1.0f) {
            tg4Var.post(new gg4(tg4Var, (byte) 1));
        }
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }
}
