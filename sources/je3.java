// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class je3 implements f95 {
    public final ke3 a;
    public final kq2 b;

    public je3(ke3 ke3Var, kq2 kq2Var) {
        this.a = ke3Var;
        this.b = kq2Var;
    }

    @Override // f95
    public final boolean d(int i, int i2) {
        return false;
    }

    @Override // f95
    public final m95 f(Context context, boolean z) {
        return new le3(context, this.a, this.b);
    }

    @Override // q14
    public final long g(long j) {
        return j;
    }
}
