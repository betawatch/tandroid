// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class td0 implements qd6, qh3 {
    public final ImageReceiver a;
    public final ad0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ ud0 e;

    public td0(ud0 ud0Var, View view) {
        this.e = ud0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.q0(ud0Var.e / 2);
        ad0 ad0Var = new ad0((ayb) null);
        this.b = ad0Var;
        ad0Var.s(bm.M(22.0f));
    }

    @Override // qh3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.K();
        }
        this.c = 0L;
    }

    @Override // qd6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof td0) && this.c == ((td0) obj).c;
    }

    @Override // qd6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // qd6
    public final int getWidth() {
        return this.e.e;
    }
}
