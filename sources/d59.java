// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class d59 implements qlc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public ce4 d;
    public final ty7 e;

    public /* synthetic */ d59(ty7 ty7Var, byte b) {
        this.a = b;
        this.e = ty7Var;
    }

    @Override // qlc
    public final qlc b(String str) {
        byte b = this.a;
        ty7 ty7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new a64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((b59) ty7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new a64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((wld) ty7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new a64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((mmd) ty7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new a64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((mwd) ty7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new a64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qyd) ty7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // qlc
    public final qlc c(boolean z) {
        byte b = this.a;
        ty7 ty7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new a64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((b59) ty7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new a64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((wld) ty7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new a64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((mmd) ty7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new a64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((mwd) ty7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new a64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qyd) ty7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
