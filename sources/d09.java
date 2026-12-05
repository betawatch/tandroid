// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d09 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s09 b;
    public final /* synthetic */ int c;

    public /* synthetic */ d09(s09 s09Var, int i, byte b) {
        this.a = b;
        this.b = s09Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        s09 s09Var = this.b;
        switch (b) {
            case 0:
                s09Var.f.scrollBy(0, i);
                break;
            default:
                wa waVar = s09Var.f;
                if (waVar != null) {
                    waVar.setSpanCount(i);
                    break;
                }
                break;
        }
    }
}
