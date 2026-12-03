// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pi3 implements ij7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sl3 b;

    public /* synthetic */ pi3(sl3 sl3Var, byte b) {
        this.a = b;
        this.b = sl3Var;
    }

    @Override // ij7
    public final void a(int i) {
        byte b = this.a;
        sl3 sl3Var = this.b;
        switch (b) {
            case 0:
                sl3Var.W1 = i != 0;
                ah7.f1().edit().putBoolean("askAboutContacts", sl3Var.W1).apply();
                sl3Var.C2(false);
                break;
            default:
                sl3Var.W1 = i != 0;
                ah7.f1().edit().putBoolean("askAboutContacts", sl3Var.W1).commit();
                sl3Var.C2(false);
                break;
        }
    }
}
