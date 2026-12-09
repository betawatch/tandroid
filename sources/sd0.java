// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sd0 implements sc6, fh3 {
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
        zc0 zc0Var = new zc0((iwb) null);
        this.b = zc0Var;
        zc0Var.s(bm.M(22.0f));
    }

    @Override // fh3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.K();
        }
        this.c = 0L;
    }

    @Override // sc6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof sd0) && this.c == ((sd0) obj).c;
    }

    @Override // sc6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // sc6
    public final int getWidth() {
        return this.e.e;
    }
}
