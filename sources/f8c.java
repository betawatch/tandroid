// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class f8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y8c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ a77 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ int f;

    public /* synthetic */ f8c(y8c y8cVar, String str, a77 a77Var, long j, int i, byte b) {
        this.a = b;
        this.b = y8cVar;
        this.c = str;
        this.d = a77Var;
        this.e = j;
        this.f = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                y8c y8cVar = this.b;
                a77 a77Var = this.d;
                long j = this.e;
                int i = this.f;
                uve.b(str, new j8c(y8cVar, a77Var, j, i), new j8c(y8cVar, a77Var, j, i), false);
                break;
            default:
                if (str == null) {
                    str = "und";
                }
                a77 a77Var2 = this.d;
                a77Var2.k.originalLanguage = str;
                y8c y8cVar2 = this.b;
                y8cVar2.getMessagesStorage().Z1(this.e, a77Var2.k);
                y8cVar2.w.remove(Integer.valueOf(this.f));
                y8cVar2.e(a77Var2);
                break;
        }
    }
}
