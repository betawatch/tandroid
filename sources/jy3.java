// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jy3 extends y5f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // y5f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ny3) obj).k3 = false;
                break;
            case 1:
                ((rr7) obj).b2();
                break;
            case 2:
                ((s69) obj).w = false;
                break;
            default:
                ((r8a) obj).y1 = false;
                break;
        }
    }

    @Override // y5f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ny3) obj).k3 = true;
                break;
            case 3:
                ((r8a) obj).y1 = true;
                break;
        }
    }
}
