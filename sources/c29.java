// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((a29) yv7Var).i(this.d, str, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jjd) yv7Var).c(this.d, str, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((zjd) yv7Var).c(this.d, str, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ztd) yv7Var).c(this.d, str, this.c);
                return this;
            default:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((dwd) yv7Var).c(this.d, str, this.c);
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
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((a29) yv7Var).c(this.d, z ? 1 : 0, this.c);
                return this;
            case 1:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((jjd) yv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 2:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((zjd) yv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            case 3:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((ztd) yv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
            default:
                if (this.b) {
                    throw new r54("Cannot encode a second value in the ValueEncoderContext");
                }
                this.b = true;
                ((dwd) yv7Var).h(this.d, z ? 1 : 0, this.c);
                return this;
        }
    }
}
