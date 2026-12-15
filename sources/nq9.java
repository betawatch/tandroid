// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ nq9(zo9 zo9Var, int i, byte b) {
        this.a = b;
        this.b = zo9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zo9 zo9Var = this.b;
        switch (b) {
            case 0:
                zo9Var.P();
                zo9Var.setSelection(Math.max(0, Math.min(i, zo9Var.length())));
                break;
            case 1:
                zo9Var.P();
                zo9Var.setSelection(Math.max(0, Math.min(i, zo9Var.length())));
                break;
            case 2:
                zo9Var.P();
                zo9Var.setSelection(Math.max(0, Math.min(i, zo9Var.length())));
                break;
            case 3:
                zo9Var.P();
                zo9Var.setSelection(Math.min(i, zo9Var.length()));
                break;
            default:
                zo9Var.P();
                zo9Var.setSelection(Math.max(0, Math.min(i, zo9Var.length())));
                break;
        }
    }
}
