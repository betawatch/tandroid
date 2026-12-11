// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sd0 implements rc6, eh3 {
    public final ImageReceiver a;
    public final zc0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ td0 e;

    public sd0(td0 td0Var, View view) {
        this.e = td0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.q0(td0Var.e / 2);
        zc0 zc0Var = new zc0((ewb) null);
        this.b = zc0Var;
        zc0Var.s(am.M(22.0f));
    }

    @Override // eh3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.K();
        }
        this.c = 0L;
    }

    @Override // rc6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof sd0) && this.c == ((sd0) obj).c;
    }

    @Override // rc6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // rc6
    public final int getWidth() {
        return this.e.e;
    }
}
