// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jrb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ tqb(jrb jrbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = jrbVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        jrb jrbVar = this.b;
        switch (b) {
            case 0:
                jrbVar.f(i2 + 1, i + 1);
                break;
            default:
                if (!jrbVar.i && i2 == jrbVar.h) {
                    if (jrbVar.m == i) {
                        jrbVar.m = -1;
                    }
                    jrbVar.A = false;
                    jrbVar.o();
                    break;
                }
                break;
        }
    }
}
