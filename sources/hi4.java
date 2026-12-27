// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class hi4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ qi4 c;

    public /* synthetic */ hi4(String str, qi4 qi4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = qi4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qi4 qi4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ni4.h(str).b(qi4Var);
                break;
            default:
                si4 h = ni4.h(str);
                h.c();
                h.l = qi4Var;
                h.d();
                break;
        }
    }
}
