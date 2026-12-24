// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ef0 implements fk6, kl3 {
    public final ImageReceiver a;
    public final le0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ ff0 e;

    public ef0(ff0 ff0Var, View view) {
        this.e = ff0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.p0(ff0Var.e / 2);
        le0 le0Var = new le0((h8c) null);
        this.b = le0Var;
        le0Var.s(cn.M(22.0f));
    }

    @Override // kl3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.J();
        }
        this.c = 0L;
    }

    @Override // fk6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ef0) && this.c == ((ef0) obj).c;
    }

    @Override // fk6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // fk6
    public final int getWidth() {
        return this.e.e;
    }
}
