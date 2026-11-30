// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kc0 implements f96, hf3 {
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
        rb0 rb0Var = new rb0((trb) null);
        this.b = rb0Var;
        rb0Var.s(hl.M(22.0f));
    }

    @Override // hf3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.K();
        }
        this.c = 0L;
    }

    @Override // f96
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof kc0) && this.c == ((kc0) obj).c;
    }

    @Override // f96
    public final int getHeight() {
        return this.e.e;
    }

    @Override // f96
    public final int getWidth() {
        return this.e.e;
    }
}
