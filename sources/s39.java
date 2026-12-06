// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class s39 implements wkc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public yd4 d;
    public final ox7 e;

    public /* synthetic */ s39(ox7 ox7Var, byte b) {
        this.a = b;
        this.e = ox7Var;
    }

    @Override // wkc
    public final wkc b(String str) {
        byte b = this.a;
        ox7 ox7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new w54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((q39) ox7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new w54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((dld) ox7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new w54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tld) ox7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new w54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tvd) ox7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new w54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((xxd) ox7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // wkc
    public final wkc c(boolean z) {
        byte b = this.a;
        ox7 ox7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new w54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((q39) ox7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new w54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((dld) ox7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new w54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tld) ox7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new w54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tvd) ox7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new w54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((xxd) ox7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
