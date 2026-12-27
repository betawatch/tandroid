// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class he9 implements aie {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public cj4 d;
    public final u68 e;

    public /* synthetic */ he9(u68 u68Var, byte b) {
        this.a = b;
        this.e = u68Var;
    }

    @Override // aie
    public final aie b(String str) {
        byte b = this.a;
        u68 u68Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new ma4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fe9) u68Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new ma4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((akf) u68Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new ma4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qkf) u68Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new ma4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ouf) u68Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new ma4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((swf) u68Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // aie
    public final aie c(boolean z) {
        byte b = this.a;
        u68 u68Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new ma4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fe9) u68Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new ma4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((akf) u68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new ma4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qkf) u68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new ma4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ouf) u68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new ma4("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((swf) u68Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
