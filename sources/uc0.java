// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class uc0 implements da6, bg3 {
    public final ImageReceiver a;
    public final bc0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ vc0 e;

    public uc0(vc0 vc0Var, View view) {
        this.e = vc0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.q0(vc0Var.e / 2);
        bc0 bc0Var = new bc0((ysb) null);
        this.b = bc0Var;
        bc0Var.s(gl.M(22.0f));
    }

    @Override // bg3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.K();
        }
        this.c = 0L;
    }

    @Override // da6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof uc0) && this.c == ((uc0) obj).c;
    }

    @Override // da6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // da6
    public final int getWidth() {
        return this.e.e;
    }
}
