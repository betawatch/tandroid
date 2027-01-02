// default package

import android.view.Surface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class oq9 implements hr9 {
    public final /* synthetic */ vq9 a;

    public oq9(vq9 vq9Var) {
        this.a = vq9Var;
    }

    @Override // hr9
    public final void a(int i, int i2) {
        pm.h3(new tu(this, i / i2, (byte) 5));
    }

    @Override // hr9
    public final boolean b() {
        return true;
    }

    @Override // hr9
    public final Surface getSurface() {
        return this.a.u0;
    }
}
