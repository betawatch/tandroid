// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class cf0 implements zj6, dl3 {
    public final ImageReceiver a;
    public final je0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ df0 e;

    public cf0(df0 df0Var, View view) {
        this.e = df0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.p0(df0Var.e / 2);
        je0 je0Var = new je0((krd) null);
        this.b = je0Var;
        je0Var.s(an.M(22.0f));
    }

    @Override // dl3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.J();
        }
        this.c = 0L;
    }

    @Override // zj6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cf0) && this.c == ((cf0) obj).c;
    }

    @Override // zj6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // zj6
    public final int getWidth() {
        return this.e.e;
    }
}
