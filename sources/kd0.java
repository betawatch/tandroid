// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kd0 implements x86, eg3 {
    public final ImageReceiver a;
    public final rc0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ ld0 e;

    public kd0(ld0 ld0Var, View view) {
        this.e = ld0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.q0(ld0Var.e / 2);
        rc0 rc0Var = new rc0((wqb) null);
        this.b = rc0Var;
        rc0Var.s(hm.L(22.0f));
    }

    @Override // eg3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.K();
        }
        this.c = 0L;
    }

    @Override // x86
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof kd0) && this.c == ((kd0) obj).c;
    }

    @Override // x86
    public final int getHeight() {
        return this.e.e;
    }

    @Override // x86
    public final int getWidth() {
        return this.e.e;
    }
}
