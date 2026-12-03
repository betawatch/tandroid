// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class b29 implements zic {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public kd4 d;
    public final xv7 e;

    public /* synthetic */ b29(xv7 xv7Var, byte b) {
        this.a = b;
        this.e = xv7Var;
    }

    @Override // zic
    public final zic b(String str) {
        byte b = this.a;
        xv7 xv7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((z19) xv7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ijd) xv7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((yjd) xv7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ytd) xv7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((cwd) xv7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // zic
    public final zic c(boolean z) {
        byte b = this.a;
        xv7 xv7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((z19) xv7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ijd) xv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((yjd) xv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ytd) xv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((cwd) xv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
