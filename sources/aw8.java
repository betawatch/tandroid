// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qw8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ aw8(qw8 qw8Var, int i, byte b) {
        this.a = b;
        this.b = qw8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qw8 qw8Var = this.b;
        switch (b) {
            case 0:
                qw8Var.f.scrollBy(0, i);
                break;
            default:
                wa waVar = qw8Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
