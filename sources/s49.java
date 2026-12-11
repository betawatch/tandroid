// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class s49 implements hlc {
    public final /* synthetic */ byte a;
    public boolean b = false;
    public boolean c = false;
    public be4 d;
    public final gy7 e;

    public /* synthetic */ s49(gy7 gy7Var, byte b) {
        this.a = b;
        this.e = gy7Var;
    }

    @Override // hlc
    public final hlc b(String str) {
        byte b = this.a;
        gy7 gy7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new y54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((q49) gy7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new y54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((pld) gy7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new y54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fmd) gy7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new y54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fwd) gy7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new y54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jyd) gy7Var).c(this.d, str, this.c);
                return this;
        }
    }

    @Override // hlc
    public final hlc c(boolean z) {
        byte b = this.a;
        gy7 gy7Var = this.e;
        switch (b) {
            case 0:
                if (this.b) {
                    throw new y54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((q49) gy7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new y54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((pld) gy7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new y54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fmd) gy7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new y54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((fwd) gy7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new y54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jyd) gy7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
