// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class kc0 implements c86, ef3 {
    public final ImageReceiver a;
    public final rb0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ lc0 e;

    public kc0(lc0 lc0Var, View view) {
        this.e = lc0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.q0(lc0Var.e / 2);
        rb0 rb0Var = new rb0((kqb) null);
        this.b = rb0Var;
        rb0Var.s(gl.M(22.0f));
    }

    @Override // ef3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.K();
        }
        this.c = 0L;
    }

    @Override // c86
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof kc0) && this.c == ((kc0) obj).c;
    }

    @Override // c86
    public final int getHeight() {
        return this.e.e;
    }

    @Override // c86
    public final int getWidth() {
        return this.e.e;
    }
}
