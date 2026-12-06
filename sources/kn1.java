// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o1a b;

    public /* synthetic */ kn1(o1a o1aVar, byte b) {
        this.a = b;
        this.b = o1aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        o1a o1aVar = this.b;
        switch (b) {
            case 0:
                if (!o1aVar.N) {
                    o1aVar.N = true;
                    o1aVar.a(new kn1(o1aVar, (byte) 2), false);
                    o1aVar.s.invalidate();
                    break;
                }
                break;
            case 1:
                o1aVar.dismiss();
                break;
            case 2:
                o1aVar.getClass();
                ul.e3(new kn1(o1aVar, (byte) 4));
                break;
            case 3:
                ul.e3(new kn1(o1aVar, (byte) 5));
                break;
            case 4:
                o1aVar.c();
                break;
            default:
                o1aVar.b();
                break;
        }
    }
}
