// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ia4 implements va4, rp5 {
    public final /* synthetic */ ra4 a;

    public /* synthetic */ ia4(ra4 ra4Var) {
        this.a = ra4Var;
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        ra4 ra4Var = this.a;
        if (ra4Var.S >= 1.0f) {
            ra4Var.post(new ha4(ra4Var, (byte) 1));
        }
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
    }
}
