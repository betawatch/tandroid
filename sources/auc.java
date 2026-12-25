// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class auc extends be8 {
    public final x06 c;

    public auc(String str, zp9 zp9Var) {
        super(str, null, false, 1);
        this.c = x06.q(zp9Var);
    }

    @Override // be8, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        x06 x06Var = this.c;
        if (x06Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + x06Var;
    }
}
