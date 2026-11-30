// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class h09 implements xgc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public ub4 d;
    public final du7 e;

    public /* synthetic */ h09(du7 du7Var, byte b) {
        this.a = b;
        this.e = du7Var;
    }

    @Override // xgc
    public final xgc b(String str) {
        byte b = this.a;
        du7 du7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new a44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((f09) du7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new a44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ghd) du7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new a44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((whd) du7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new a44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((vrd) du7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new a44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ztd) du7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // xgc
    public final xgc c(boolean z) {
        byte b = this.a;
        du7 du7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new a44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((f09) du7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new a44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ghd) du7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new a44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((whd) du7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new a44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((vrd) du7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new a44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ztd) du7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
