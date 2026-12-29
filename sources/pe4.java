// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class pe4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ String b;
    public final /* synthetic */ ye4 c;

    public /* synthetic */ pe4(String str, ye4 ye4Var, byte b) {
        this.a = b;
        this.b = str;
        this.c = ye4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ye4 ye4Var = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                ve4.h(str).b(ye4Var);
                break;
            default:
                bf4 h = ve4.h(str);
                h.c();
                h.l = ye4Var;
                h.d();
                break;
        }
    }
}
