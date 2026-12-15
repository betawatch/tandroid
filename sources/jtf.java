// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class jtf extends ntf {
    @Override // ntf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ps9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(io4.n(i, "Index > length: ", ", 47"));
    }

    @Override // ntf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // ntf
    public final int j() {
        return 47;
    }
}
