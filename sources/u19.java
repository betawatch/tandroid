// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class u19 implements ikf {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public hd4 d;
    public final mw7 e;

    public /* synthetic */ u19(mw7 mw7Var, byte b) {
        this.a = b;
        this.e = mw7Var;
    }

    @Override // ikf
    public final ikf b(String str) {
        byte b = this.a;
        mw7 mw7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new z44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((s19) mw7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new z44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qlg) mw7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new z44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hmg) mw7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new z44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ewg) mw7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new z44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hyg) mw7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // ikf
    public final ikf c(boolean z) {
        byte b = this.a;
        mw7 mw7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new z44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((s19) mw7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new z44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qlg) mw7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new z44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hmg) mw7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new z44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ewg) mw7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new z44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hyg) mw7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
