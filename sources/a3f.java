// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class a3f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x3f b;
    public final /* synthetic */ String c;
    public final /* synthetic */ dc7 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ a3f(x3f x3fVar, String str, dc7 dc7Var, long j, int i, byte b) {
        this.a = b;
        this.b = x3fVar;
        this.c = str;
        this.d = dc7Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                x3f x3fVar = this.b;
                dc7 dc7Var = this.d;
                long j = this.e;
                int i = this.f;
                e66.b(str, new g3f(x3fVar, dc7Var, j, i), new g3f(x3fVar, dc7Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                dc7 dc7Var2 = this.d;
                dc7Var2.k.originalLanguage = str;
                x3f x3fVar2 = this.b;
                x3fVar2.getMessagesStorage().e2(this.e, dc7Var2.k);
                x3fVar2.y.remove(Integer.valueOf(this.f));
                x3fVar2.h(dc7Var2);
                break;
        }
    }
}
