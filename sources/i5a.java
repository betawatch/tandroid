// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class i5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y5a b;
    public final /* synthetic */ u5a c;

    public /* synthetic */ i5a(y5a y5aVar, u5a u5aVar, Exception exc) {
        this.a = (byte) 2;
        this.b = y5aVar;
        this.c = u5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                y5a y5aVar = this.b;
                u5a u5aVar = this.c;
                ((lmd) y5aVar.e).c(u5aVar.a);
                return;
            case 1:
                y5a y5aVar2 = this.b;
                u5a u5aVar2 = this.c;
                ((lmd) y5aVar2.e).c(u5aVar2.a);
                return;
            default:
                y5a y5aVar3 = this.b;
                u5a u5aVar3 = this.c;
                v5a v5aVar = y5aVar3.e;
                long j = u5aVar3.a;
                lmd lmdVar = (lmd) v5aVar;
                synchronized (lmdVar) {
                    lmdVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ i5a(y5a y5aVar, u5a u5aVar, int i, byte b) {
        this.a = b;
        this.b = y5aVar;
        this.c = u5aVar;
    }
}
