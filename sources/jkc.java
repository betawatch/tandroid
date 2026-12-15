// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class jkc extends y68 {
    public final bv5 c;

    public jkc(String str, li9 li9Var) {
        super(str, null, false, 1);
        this.c = bv5.q(li9Var);
    }

    @Override // y68, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        bv5 bv5Var = this.c;
        if (bv5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + bv5Var;
    }
}
