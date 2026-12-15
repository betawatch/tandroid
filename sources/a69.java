// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class a69 implements mnc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public se4 d;
    public final jz7 e;

    public /* synthetic */ a69(jz7 jz7Var, byte b) {
        this.a = b;
        this.e = jz7Var;
    }

    @Override // mnc
    public final mnc b(String str) {
        byte b = this.a;
        jz7 jz7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((y59) jz7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((vnd) jz7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((lod) jz7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((lyd) jz7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((p0e) jz7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // mnc
    public final mnc c(boolean z) {
        byte b = this.a;
        jz7 jz7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((y59) jz7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((vnd) jz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((lod) jz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((lyd) jz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new p64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((p0e) jz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
