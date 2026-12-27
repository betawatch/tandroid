// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class cf0 implements xj6, cl3 {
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
        je0 je0Var = new je0((bqd) null);
        this.b = je0Var;
        je0Var.s(an.M(22.0f));
    }

    @Override // cl3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.J();
        }
        this.c = 0L;
    }

    @Override // xj6
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cf0) && this.c == ((cf0) obj).c;
    }

    @Override // xj6
    public final int getHeight() {
        return this.e.e;
    }

    @Override // xj6
    public final int getWidth() {
        return this.e.e;
    }
}
