// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b5a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r5a b;
    public final /* synthetic */ n5a c;

    public /* synthetic */ b5a(r5a r5aVar, n5a n5aVar, Exception exc) {
        this.a = (byte) 2;
        this.b = r5aVar;
        this.c = n5aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                r5a r5aVar = this.b;
                n5a n5aVar = this.c;
                ((o2c) r5aVar.e).c(n5aVar.a);
                return;
            case 1:
                r5a r5aVar2 = this.b;
                n5a n5aVar2 = this.c;
                ((o2c) r5aVar2.e).c(n5aVar2.a);
                return;
            default:
                r5a r5aVar3 = this.b;
                n5a n5aVar3 = this.c;
                o5a o5aVar = r5aVar3.e;
                long j = n5aVar3.a;
                o2c o2cVar = (o2c) o5aVar;
                synchronized (o2cVar) {
                    o2cVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ b5a(r5a r5aVar, n5a n5aVar, int i, byte b) {
        this.a = b;
        this.b = r5aVar;
        this.c = n5aVar;
    }
}
