// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class u59 implements anc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public pe4 d;
    public final dz7 e;

    public /* synthetic */ u59(dz7 dz7Var, byte b) {
        this.a = b;
        this.e = dz7Var;
    }

    @Override // anc
    public final anc b(String str) {
        byte b = this.a;
        dz7 dz7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new m64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((s59) dz7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new m64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ind) dz7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new m64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ynd) dz7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new m64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((xxd) dz7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new m64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((b0e) dz7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // anc
    public final anc c(boolean z) {
        byte b = this.a;
        dz7 dz7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new m64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((s59) dz7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new m64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ind) dz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new m64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ynd) dz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new m64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((xxd) dz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new m64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((b0e) dz7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
