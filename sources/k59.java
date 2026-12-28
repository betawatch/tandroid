// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class k59 implements n8f {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public kf4 d;
    public final nz7 e;

    public /* synthetic */ k59(nz7 nz7Var, byte b) {
        this.a = b;
        this.e = nz7Var;
    }

    @Override // n8f
    public final n8f b(String str) {
        byte b = this.a;
        nz7 nz7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new w64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((i59) nz7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new w64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hag) nz7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new w64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((xag) nz7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new w64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((vkg) nz7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new w64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((zmg) nz7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // n8f
    public final n8f c(boolean z) {
        byte b = this.a;
        nz7 nz7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new w64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((i59) nz7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new w64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((hag) nz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new w64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((xag) nz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new w64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((vkg) nz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new w64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((zmg) nz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
