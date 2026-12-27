// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class lph extends pph {
    @Override // pph
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ayb.i(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(kl4.p(i, "Index > length: ", ", 47"));
    }

    @Override // pph
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // pph
    public final int h() {
        return 47;
    }
}
