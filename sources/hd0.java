// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class hd0 implements xa6, ug3 {
    public final ImageReceiver a;
    public final oc0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ id0 e;

    public hd0(id0 id0Var, View view) {
        this.e = id0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.q0(id0Var.e / 2);
        oc0 oc0Var = new oc0((stb) null);
        this.b = oc0Var;
        oc0Var.s(ol.M(22.0f));
    }

    @Override // ug3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.K();
        }
        this.c = 0L;
    }

    @Override // xa6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof hd0) && this.c == ((hd0) obj).c;
    }

    @Override // xa6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // xa6
    public final int getWidth() {
        return this.e.e;
    }
}
