// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class j39 implements pkc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public ud4 d;
    public final hx7 e;

    public /* synthetic */ j39(hx7 hx7Var, byte b) {
        this.a = b;
        this.e = hx7Var;
    }

    @Override // pkc
    public final pkc b(String str) {
        byte b = this.a;
        hx7 hx7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((h39) hx7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ykd) hx7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((old) hx7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ovd) hx7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((sxd) hx7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // pkc
    public final pkc c(boolean z) {
        byte b = this.a;
        hx7 hx7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((h39) hx7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ykd) hx7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((old) hx7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ovd) hx7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new s54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((sxd) hx7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
