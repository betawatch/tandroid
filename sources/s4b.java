// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class s4b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j5b b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;

    public /* synthetic */ s4b(j5b j5bVar, int i, int i2, byte b) {
        this.a = b;
        this.b = j5bVar;
        this.c = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        int i2 = this.c;
        j5b j5bVar = this.b;
        switch (b) {
            case 0:
                j5bVar.g(i2 + 1, i + 1);
                break;
            default:
                if (!j5bVar.i && i2 == j5bVar.h) {
                    if (j5bVar.m == i) {
                        j5bVar.m = -1;
                    }
                    j5bVar.A = false;
                    j5bVar.p();
                    break;
                }
                break;
        }
    }
}
