// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class np6 extends vs4 {
    public final /* synthetic */ byte f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ np6(y4c y4cVar, byte b) {
        super(y4cVar);
        this.f = b;
    }

    @Override // vs4, y4c
    public final int e(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                y4c y4cVar = this.e;
                int e = y4cVar.e(i, i2, z);
                return e == -1 ? y4cVar.a(z) : e;
            default:
                return super.e(i, i2, z);
        }
    }

    @Override // vs4, y4c
    public final v4c f(int i, v4c v4cVar, boolean z) {
        switch (this.f) {
            case 1:
                super.f(i, v4cVar, z);
                v4cVar.f = true;
                return v4cVar;
            default:
                return super.f(i, v4cVar, z);
        }
    }

    @Override // vs4, y4c
    public final int k(int i, int i2, boolean z) {
        switch (this.f) {
            case 0:
                y4c y4cVar = this.e;
                int k = y4cVar.k(i, i2, z);
                return k == -1 ? y4cVar.c(z) : k;
            default:
                return super.k(i, i2, z);
        }
    }

    @Override // vs4, y4c
    public final x4c m(int i, x4c x4cVar, long j) {
        switch (this.f) {
            case 1:
                super.m(i, x4cVar, j);
                x4cVar.j = true;
                return x4cVar;
            default:
                return super.m(i, x4cVar, j);
        }
    }
}
