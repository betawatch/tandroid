// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class c29 implements ajc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public ld4 d;
    public final yv7 e;

    public /* synthetic */ c29(yv7 yv7Var, byte b) {
        this.a = b;
        this.e = yv7Var;
    }

    @Override // ajc
    public final ajc b(String str) {
        byte b = this.a;
        yv7 yv7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((a29) yv7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ijd) yv7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((yjd) yv7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ytd) yv7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((cwd) yv7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // ajc
    public final ajc c(boolean z) {
        byte b = this.a;
        yv7 yv7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((a29) yv7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ijd) yv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((yjd) yv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ytd) yv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((cwd) yv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
