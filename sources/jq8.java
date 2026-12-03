// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
                l11.u(qq8Var.getContext(), "https://" + ah7.s1(qq8Var.P1).P2 + "/nft/" + qq8Var.u2.slug);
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
