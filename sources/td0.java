// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class td0 implements ee6, nh3 {
    public final ImageReceiver a;
    public final ad0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ ud0 e;

    public td0(ud0 ud0Var, View view) {
        this.e = ud0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.o0(ud0Var.e / 2);
        ad0 ad0Var = new ad0((k0c) null);
        this.b = ad0Var;
        ad0Var.s(bm.M(22.0f));
    }

    @Override // nh3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.J();
        }
        this.c = 0L;
    }

    @Override // ee6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof td0) && this.c == ((td0) obj).c;
    }

    @Override // ee6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // ee6
    public final int getWidth() {
        return this.e.e;
    }
}
