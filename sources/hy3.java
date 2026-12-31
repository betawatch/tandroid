// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hy3 extends s7i {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hy3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // s7i
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ky3) obj).m3 = false;
                break;
            case 1:
                ((w34) obj).j0 = false;
                break;
            case 2:
                ((rq7) obj).m2();
                break;
            case 3:
                ((r49) obj).w = false;
                break;
            default:
                ((q5a) obj).B1 = false;
                break;
        }
    }

    @Override // s7i
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ky3) obj).m3 = true;
                break;
            case 1:
                ((w34) obj).j0 = true;
                break;
            case 4:
                ((q5a) obj).B1 = true;
                break;
        }
    }
}
