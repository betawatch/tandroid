// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class oze implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i0f b;
    public final /* synthetic */ String c;
    public final /* synthetic */ xa7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ oze(i0f i0fVar, String str, xa7 xa7Var, long j, int i, byte b) {
        this.a = b;
        this.b = i0fVar;
        this.c = str;
        this.d = xa7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                i0f i0fVar = this.b;
                xa7 xa7Var = this.d;
                long j = this.e;
                int i = this.f;
                eqh.b(str, new sze(i0fVar, xa7Var, j, i), new sze(i0fVar, xa7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                xa7 xa7Var2 = this.d;
                xa7Var2.k.originalLanguage = str;
                i0f i0fVar2 = this.b;
                i0fVar2.getMessagesStorage().d2(this.e, xa7Var2.k);
                i0fVar2.y.remove(Integer.valueOf(this.f));
                i0fVar2.f(xa7Var2);
                break;
        }
    }
}
