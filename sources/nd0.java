// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nd0 implements nb6, ah3 {
    public final ImageReceiver a;
    public final uc0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ od0 e;

    public nd0(od0 od0Var, View view) {
        this.e = od0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.q0(od0Var.e / 2);
        uc0 uc0Var = new uc0((nvb) null);
        this.b = uc0Var;
        uc0Var.s(ul.M(22.0f));
    }

    @Override // ah3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.K();
        }
        this.c = 0L;
    }

    @Override // nb6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof nd0) && this.c == ((nd0) obj).c;
    }

    @Override // nb6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // nb6
    public final int getWidth() {
        return this.e.e;
    }
}
