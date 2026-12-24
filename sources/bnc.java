// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class bnc extends p88 {
    public final lv5 c;

    public bnc(String str, gk9 gk9Var) {
        super(str, null, false, 1);
        this.c = lv5.q(gk9Var);
    }

    @Override // p88, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        lv5 lv5Var = this.c;
        if (lv5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + lv5Var;
    }
}
