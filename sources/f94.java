// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class f94 implements gf6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o94 b;

    public /* synthetic */ f94(o94 o94Var, byte b) {
        this.a = b;
        this.b = o94Var;
    }

    @Override // gf6
    public final void invoke(Object obj) {
        byte b = this.a;
        o94 o94Var = this.b;
        oq8 oq8Var = (oq8) obj;
        switch (b) {
            case 2:
                oq8Var.K(o94Var.P);
                break;
            default:
                oq8Var.C(o94Var.R);
                break;
        }
    }
}
