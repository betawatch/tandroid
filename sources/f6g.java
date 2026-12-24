// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class f6g extends j6g {
    @Override // j6g
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dg9.m(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(rl4.p(i, "Index > length: ", ", 47"));
    }

    @Override // j6g
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // j6g
    public final int h() {
        return 47;
    }
}
