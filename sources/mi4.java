// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class mi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ vi4 c;

    public /* synthetic */ mi4(String str, vi4 vi4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = vi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vi4 vi4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                si4.h(str).b(vi4Var);
                break;
            default:
                xi4 h = si4.h(str);
                h.c();
                h.l = vi4Var;
                h.d();
                break;
        }
    }
}
