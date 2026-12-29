// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class je0 implements yd6, hi3 {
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
        sd0 sd0Var = new sd0((ule) null);
        this.b = sd0Var;
        sd0Var.s(nm.M(22.0f));
    }

    @Override // hi3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.J();
        }
        this.c = 0L;
    }

    @Override // yd6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof je0) && this.c == ((je0) obj).c;
    }

    @Override // yd6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // yd6
    public final int getWidth() {
        return this.e.e;
    }
}
