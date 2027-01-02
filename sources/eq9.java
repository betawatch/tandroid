// default package

import android.view.Surface;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class eq9 implements hr9 {
    public final fq9 a;
    public final hr9 b;

    public eq9(fq9 fq9Var, hr9 hr9Var) {
        this.a = fq9Var;
        this.b = hr9Var;
    }

    @Override // hr9
    public final void a(int i, int i2) {
        if (this.a.Z != i || this.a.a0 != i2) {
            this.a.Z = i;
            this.a.a0 = i2;
            pm.h3(new vf9(this, (byte) 15));
        }
        this.b.a(i, i2);
    }

    @Override // hr9
    public final boolean b() {
        return this.b.b();
    }

    @Override // hr9
    public final Surface getSurface() {
        return this.b.getSurface();
    }
}
