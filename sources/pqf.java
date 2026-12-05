// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class pqf extends tqf {
    @Override // tqf
    public final byte h(int i) {
        if (((47 - (i + 1)) | i) >= 0) {
            return this.b[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(io9.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(tg4.o(i, "Index > length: ", ", 47"));
    }

    @Override // tqf
    public final byte i(int i) {
        return this.b[i];
    }

    @Override // tqf
    public final int j() {
        return 47;
    }
}
