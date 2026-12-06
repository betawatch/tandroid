// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class e8a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uz b;

    public /* synthetic */ e8a(uz uzVar, byte b) {
        this.a = b;
        this.b = uzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uz uzVar = this.b;
        switch (b) {
            case 0:
                ul.G3(((i7a) uzVar.g2).h);
                break;
            default:
                uzVar.requestFocus();
                break;
        }
    }
}
