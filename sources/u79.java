// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class u79 implements mqc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public pe4 d;
    public final n08 e;

    public /* synthetic */ u79(n08 n08Var, byte b) {
        this.a = b;
        this.e = n08Var;
    }

    @Override // mqc
    public final mqc b(String str) {
        byte b = this.a;
        n08 n08Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new n64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((s79) n08Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new n64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((drd) n08Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new n64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((trd) n08Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new n64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((v1e) n08Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new n64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((z3e) n08Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // mqc
    public final mqc c(boolean z) {
        byte b = this.a;
        n08 n08Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new n64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((s79) n08Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new n64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((drd) n08Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new n64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((trd) n08Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new n64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((v1e) n08Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new n64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((z3e) n08Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
