// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class td0 implements sd6, qh3 {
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
        ad0 ad0Var = new ad0((cyb) null);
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

    @Override // sd6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof td0) && this.c == ((td0) obj).c;
    }

    @Override // sd6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // sd6
    public final int getWidth() {
        return this.e.e;
    }
}
