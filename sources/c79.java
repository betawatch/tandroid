// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class c79 implements ecf {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public lf4 d;
    public final t08 e;

    public /* synthetic */ c79(t08 t08Var, byte b) {
        this.a = b;
        this.e = t08Var;
    }

    @Override // ecf
    public final ecf b(String str) {
        byte b = this.a;
        t08 t08Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new x64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((a79) t08Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new x64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((beg) t08Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new x64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((reg) t08Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new x64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((pog) t08Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new x64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tqg) t08Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // ecf
    public final ecf c(boolean z) {
        byte b = this.a;
        t08 t08Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new x64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((a79) t08Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new x64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((beg) t08Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new x64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((reg) t08Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new x64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((pog) t08Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new x64("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((tqg) t08Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
