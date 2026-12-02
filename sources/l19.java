// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class l19 implements fic {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public pc4 d;
    public final iv7 e;

    public /* synthetic */ l19(iv7 iv7Var, byte b) {
        this.a = b;
        this.e = iv7Var;
    }

    @Override // fic
    public final fic b(String str) {
        byte b = this.a;
        iv7 iv7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new w44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((j19) iv7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new w44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((kid) iv7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new w44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ajd) iv7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new w44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((atd) iv7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new w44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((evd) iv7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // fic
    public final fic c(boolean z) {
        byte b = this.a;
        iv7 iv7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new w44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((j19) iv7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new w44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((kid) iv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new w44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ajd) iv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new w44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((atd) iv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new w44("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((evd) iv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
