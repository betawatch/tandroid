// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class je0 implements ud6, gi3 {
    public final ImageReceiver a;
    public final sd0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ ke0 e;

    public je0(ke0 ke0Var, View view) {
        this.e = ke0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.o0(ke0Var.e / 2);
        sd0 sd0Var = new sd0((wie) null);
        this.b = sd0Var;
        sd0Var.s(nm.M(22.0f));
    }

    @Override // gi3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.J();
        }
        this.c = 0L;
    }

    @Override // ud6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof je0) && this.c == ((je0) obj).c;
    }

    @Override // ud6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // ud6
    public final int getWidth() {
        return this.e.e;
    }
}
