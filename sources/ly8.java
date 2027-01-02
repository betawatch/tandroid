// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ly8 implements hkf {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public ob4 d;
    public final wt7 e;

    public /* synthetic */ ly8(wt7 wt7Var, byte b) {
        this.a = b;
        this.e = wt7Var;
    }

    @Override // hkf
    public final hkf b(String str) {
        byte b = this.a;
        wt7 wt7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new h34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jy8) wt7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new h34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((klg) wt7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new h34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((cmg) wt7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new h34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((xvg) wt7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new h34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ayg) wt7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // hkf
    public final hkf c(boolean z) {
        byte b = this.a;
        wt7 wt7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new h34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jy8) wt7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new h34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((klg) wt7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new h34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((cmg) wt7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new h34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((xvg) wt7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new h34("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ayg) wt7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
