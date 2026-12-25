// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ld9 implements mxc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public hj4 d;
    public final l68 e;

    public /* synthetic */ ld9(l68 l68Var, byte b) {
        this.a = b;
        this.e = l68Var;
    }

    @Override // mxc
    public final mxc b(String str) {
        byte b = this.a;
        l68 l68Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new qa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jd9) l68Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new qa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((kzd) l68Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new qa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((a0e) l68Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new qa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((y9e) l68Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new qa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((cce) l68Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // mxc
    public final mxc c(boolean z) {
        byte b = this.a;
        l68 l68Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new qa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jd9) l68Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new qa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((kzd) l68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new qa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((a0e) l68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new qa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((y9e) l68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new qa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((cce) l68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
