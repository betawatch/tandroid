// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q6a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f7a b;
    public final /* synthetic */ b7a c;

    public /* synthetic */ q6a(f7a f7aVar, b7a b7aVar, Exception exc) {
        this.a = (byte) 2;
        this.b = f7aVar;
        this.c = b7aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                f7a f7aVar = this.b;
                b7a b7aVar = this.c;
                ((p4c) f7aVar.e).c(b7aVar.a);
                return;
            case 1:
                f7a f7aVar2 = this.b;
                b7a b7aVar2 = this.c;
                ((p4c) f7aVar2.e).c(b7aVar2.a);
                return;
            default:
                f7a f7aVar3 = this.b;
                b7a b7aVar3 = this.c;
                c7a c7aVar = f7aVar3.e;
                long j = b7aVar3.a;
                p4c p4cVar = (p4c) c7aVar;
                synchronized (p4cVar) {
                    p4cVar.c(j);
                }
                return;
        }
    }

    public /* synthetic */ q6a(f7a f7aVar, b7a b7aVar, int i, byte b) {
        this.a = b;
        this.b = f7aVar;
        this.c = b7aVar;
    }
}
