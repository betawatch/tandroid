// default package

import android.content.Context;
import android.graphics.Matrix;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class pi3 implements rz6 {
    @Override // rz6
    public final Matrix a() {
        Matrix matrix = new Matrix();
        matrix.setScale(1.0f, -1.0f);
        return matrix;
    }

    @Override // rz6
    public final /* synthetic */ float[] b(long j) {
        return rl4.a(this, j);
    }

    @Override // rz6
    public final int c() {
        return 9729;
    }

    @Override // m95
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // rz6
    public final d6b e(int i, int i2) {
        return new d6b(i, i2);
    }

    @Override // m95
    public final /* synthetic */ t95 f(Context context, boolean z) {
        return rl4.c(this, context, z);
    }

    @Override // w14
    public final long g(long j) {
        return j;
    }
}
