// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class gxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hxa b;
    public final /* synthetic */ int c;

    public /* synthetic */ gxa(hxa hxaVar, int i, byte b) {
        this.a = b;
        this.b = hxaVar;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        int i = this.c;
        hxa hxaVar = this.b;
        switch (b) {
            case 0:
                hxaVar.post(new gxa(hxaVar, i, b2));
                break;
            default:
                if (i == hxaVar.h) {
                    hxaVar.f = false;
                    hxaVar.d = true;
                    hxaVar.b();
                    break;
                }
                break;
        }
    }
}
