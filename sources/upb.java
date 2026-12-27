// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class upb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kqb b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ upb(kqb kqbVar, int i, int i2, byte b) {
        this.a = b;
        this.b = kqbVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        kqb kqbVar = this.b;
        switch (b) {
            case 0:
                kqbVar.f(i2 + 1, i + 1);
                break;
            default:
                if (!kqbVar.i && i2 == kqbVar.h) {
                    if (kqbVar.m == i) {
                        kqbVar.m = -1;
                    }
                    kqbVar.A = false;
                    kqbVar.o();
                    break;
                }
                break;
        }
    }
}
