// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class hkc extends w68 {
    public final zu5 c;

    public hkc(String str, ji9 ji9Var) {
        super(str, null, false, 1);
        this.c = zu5.q(ji9Var);
    }

    @Override // w68, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        zu5 zu5Var = this.c;
        if (zu5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + zu5Var;
    }
}
