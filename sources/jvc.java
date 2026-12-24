// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class jvc extends bf8 {
    public final b16 c;

    public jvc(String str, zq9 zq9Var) {
        super(str, null, false, 1);
        this.c = b16.q(zq9Var);
    }

    @Override // bf8, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        b16 b16Var = this.c;
        if (b16Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + b16Var;
    }
}
