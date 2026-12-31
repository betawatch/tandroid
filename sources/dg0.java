// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class dg0 extends et5 {
    public final /* synthetic */ byte e;

    @Override // et5
    public final an6 b() {
        switch (this.e) {
            case 0:
                int i = this.d + 1;
                this.d = i;
                mp6 mp6Var = this.a;
                mp6Var.g = i;
                if (mp6Var.d() != '[') {
                    return null;
                }
                this.d++;
                pre e = e("![");
                mp6 mp6Var2 = this.a;
                h01 h01Var = mp6Var2.i;
                h01 h01Var2 = new h01(e, i, h01Var, mp6Var2.h, true);
                if (h01Var != null) {
                    h01Var.c = true;
                }
                mp6Var2.i = h01Var2;
                return e;
            default:
                int i2 = this.d;
                this.d = i2 + 1;
                pre e2 = e("[");
                mp6 mp6Var3 = this.a;
                h01 h01Var3 = mp6Var3.i;
                h01 h01Var4 = new h01(e2, i2, h01Var3, mp6Var3.h, false);
                if (h01Var3 != null) {
                    h01Var3.c = true;
                }
                mp6Var3.i = h01Var4;
                return e2;
        }
    }

    @Override // et5
    public final char c() {
        switch (this.e) {
            case 0:
                return '!';
            default:
                return '[';
        }
    }
}
