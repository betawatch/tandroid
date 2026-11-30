// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dw3 implements rp5 {
    public final /* synthetic */ ew3 a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ a77 c;
    public final /* synthetic */ fw3 d;

    public dw3(fw3 fw3Var, ew3 ew3Var, boolean z, a77 a77Var) {
        this.d = fw3Var;
        this.a = ew3Var;
        this.b = z;
        this.c = a77Var;
    }

    @Override // rp5
    public final void t(ImageReceiver imageReceiver) {
        a77 a77Var;
        if (this.b && (a77Var = this.c) != null && a77Var.F2() && imageReceiver.y() != null && imageReceiver.y().y == null) {
            try {
                this.d.H.performHapticFeedback(3, 1);
            } catch (Exception unused) {
            }
        }
    }

    @Override // rp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        ImageReceiver imageReceiver2 = this.a.r;
        if (imageReceiver2.y() != null) {
            imageReceiver2.y().I(0, false, true);
        }
    }

    @Override // rp5
    public final void G(int i, Drawable drawable) {
    }
}
