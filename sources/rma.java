// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class rma implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jpa b;
    public final /* synthetic */ int c;

    public /* synthetic */ rma(jpa jpaVar, int i, byte b) {
        this.a = b;
        this.b = jpaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        jpa jpaVar = this.b;
        switch (b) {
            case 0:
                jpaVar.h.scrollBy(0, i);
                break;
            case 1:
                jpaVar.h.scrollBy(0, i);
                break;
            default:
                jpaVar.h.scrollBy(0, i);
                break;
        }
    }
}
