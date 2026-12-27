// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class hd9 implements oge {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public bj4 d;
    public final g68 e;

    public /* synthetic */ hd9(g68 g68Var, byte b) {
        this.a = b;
        this.e = g68Var;
    }

    @Override // oge
    public final oge b(String str) {
        byte b = this.a;
        g68 g68Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new la4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fd9) g68Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new la4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((lif) g68Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new la4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((bjf) g68Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new la4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((zsf) g68Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new la4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((dvf) g68Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // oge
    public final oge c(boolean z) {
        byte b = this.a;
        g68 g68Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new la4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fd9) g68Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new la4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((lif) g68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new la4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((bjf) g68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new la4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((zsf) g68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new la4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((dvf) g68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
