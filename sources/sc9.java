// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sc9 implements iwc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public fi4 d;
    public final k58 e;

    public /* synthetic */ sc9(k58 k58Var, byte b) {
        this.a = b;
        this.e = k58Var;
    }

    @Override // iwc
    public final iwc b(String str) {
        byte b = this.a;
        k58 k58Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new l94("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qc9) k58Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new l94("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fyd) k58Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new l94("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((vyd) k58Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new l94("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((r8e) k58Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new l94("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((vae) k58Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // iwc
    public final iwc c(boolean z) {
        byte b = this.a;
        k58 k58Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new l94("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((qc9) k58Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new l94("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fyd) k58Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new l94("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((vyd) k58Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new l94("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((r8e) k58Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new l94("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((vae) k58Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
