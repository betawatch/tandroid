// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class rqi extends vqi {
    @Override // vqi
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(dja.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(vd4.q(i, "Index > length: ", ", 47"));
    }

    @Override // vqi
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // vqi
    public final int h() {
        return 47;
    }
}
