// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class k19 implements cic {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public qc4 d;
    public final hv7 e;

    public /* synthetic */ k19(hv7 hv7Var, byte b) {
        this.a = b;
        this.e = hv7Var;
    }

    @Override // cic
    public final cic b(String str) {
        byte b = this.a;
        hv7 hv7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new x44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((i19) hv7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new x44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jid) hv7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new x44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((zid) hv7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new x44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((zsd) hv7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new x44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((dvd) hv7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // cic
    public final cic c(boolean z) {
        byte b = this.a;
        hv7 hv7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new x44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((i19) hv7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new x44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jid) hv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new x44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((zid) hv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new x44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((zsd) hv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new x44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((dvd) hv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
