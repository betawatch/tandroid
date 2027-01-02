// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class de0 implements h86, mf3 {
    public final ImageReceiver a;
    public final md0 b;
    public long c;
    public boolean d;
    public final /* synthetic */ ee0 e;

    public de0(ee0 ee0Var, View view) {
        this.e = ee0Var;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.o0(ee0Var.e / 2);
        md0 md0Var = new md0((ave) null);
        this.b = md0Var;
        md0Var.s(pm.M(22.0f));
    }

    @Override // mf3
    public final void a() {
        if (this.d) {
            this.d = false;
            this.a.J();
        }
        this.c = 0L;
    }

    @Override // h86
    public final int b(boolean z) {
        if (z) {
            return 0;
        }
        return -this.e.f;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof de0) && this.c == ((de0) obj).c;
    }

    @Override // h86
    public final int getHeight() {
        return this.e.e;
    }

    @Override // h86
    public final int getWidth() {
        return this.e.e;
    }
}
