// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ke9 implements uyc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public jj4 d;
    public final z68 e;

    public /* synthetic */ ke9(z68 z68Var, byte b) {
        this.a = b;
        this.e = z68Var;
    }

    @Override // uyc
    public final uyc b(String str) {
        byte b = this.a;
        z68 z68Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new sa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ie9) z68Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new sa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((t0e) z68Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new sa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((j1e) z68Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new sa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((gbe) z68Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new sa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((lde) z68Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // uyc
    public final uyc c(boolean z) {
        byte b = this.a;
        z68 z68Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new sa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ie9) z68Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new sa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((t0e) z68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new sa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((j1e) z68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new sa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((gbe) z68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new sa4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((lde) z68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
