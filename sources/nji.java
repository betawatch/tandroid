// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nji extends rji {
    @Override // rji
    public final byte c(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(mob.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(sh4.p(i, "Index > length: ", ", 47"));
    }

    @Override // rji
    public final byte g(int i) {
        return this.b[i];
    }

    @Override // rji
    public final int h() {
        return 47;
    }
}
