// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pic extends c68 {
    public final cu5 c;

    public pic(String str, mh9 mh9Var) {
        super(str, null, false, 1);
        this.c = cu5.q(mh9Var);
    }

    @Override // c68, java.lang.Throwable
    public final String getMessage() {
        String message = super.getMessage();
        cu5 cu5Var = this.c;
        if (cu5Var.isEmpty()) {
            return message;
        }
        return message + "\nsniff failures: " + cu5Var;
    }
}
