// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qq8 b;

    public /* synthetic */ jq8(qq8 qq8Var, byte b) {
        this.a = b;
        this.b = qq8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qq8 qq8Var = this.b;
        switch (b) {
            case 0:
                k11.u(qq8Var.getContext(), "https://" + zg7.s1(qq8Var.P1).N2 + "/nft/" + qq8Var.u2.slug);
                break;
            case 1:
                try {
                    qq8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                qq8Var.f2.c(qq8Var.B2);
                break;
            default:
                qq8Var.F2[0].setVisibility(8);
                break;
        }
    }
}
