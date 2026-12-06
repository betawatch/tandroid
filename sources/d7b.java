// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class d7b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t7b b;

    public /* synthetic */ d7b(t7b t7bVar, byte b) {
        this.a = b;
        this.b = t7bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t7b t7bVar = this.b;
        switch (b) {
            case 0:
                t7bVar.J1 = true;
                t7bVar.z0(null);
                ul.f3(new d7b(t7bVar, (byte) 1), 240L);
                break;
            case 1:
                t7bVar.dismiss();
                break;
            default:
                i7b i7bVar = t7bVar.o1;
                i7bVar.G = false;
                i7bVar.invalidate();
                break;
        }
    }
}
