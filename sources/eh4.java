// default package

import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh4 implements vh4, tz5 {
    public final /* synthetic */ qh4 a;

    public /* synthetic */ eh4(qh4 qh4Var) {
        this.a = qh4Var;
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if (!z || z2) {
            return;
        }
        qh4 qh4Var = this.a;
        if (qh4Var.h0 >= 1.0f) {
            qh4Var.post(new dh4(qh4Var, (byte) 1));
        }
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }
}
