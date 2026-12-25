// default package

import android.content.Context;
import android.graphics.Matrix;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ni3 implements cz6 {
    @Override // cz6
    public final Matrix a() {
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, -1.0f);
        return matrix;
    }

    @Override // cz6
    public final /* synthetic */ float[] b(long j) {
        return pl4.a(this, j);
    }

    @Override // cz6
    public final int c() {
        return 9729;
    }

    @Override // k95
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // cz6
    public final e5b e(int i, int i2) {
        return new e5b(i, i2);
    }

    @Override // k95
    public final /* synthetic */ r95 f(Context context, boolean z) {
        return pl4.c(this, context, z);
    }

    @Override // u14
    public final long g(long j) {
        return j;
    }
}
