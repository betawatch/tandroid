// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hz8 implements bgc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public vb4 d;
    public final ft7 e;

    public /* synthetic */ hz8(ft7 ft7Var, byte b) {
        this.a = b;
        this.e = ft7Var;
    }

    @Override // bgc
    public final bgc b(String str) {
        byte b = this.a;
        ft7 ft7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new t44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fz8) ft7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new t44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((agd) ft7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new t44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qgd) ft7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new t44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((pqd) ft7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new t44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tsd) ft7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // bgc
    public final bgc c(boolean z) {
        byte b = this.a;
        ft7 ft7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new t44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fz8) ft7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new t44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((agd) ft7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new t44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qgd) ft7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new t44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((pqd) ft7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new t44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tsd) ft7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
