// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class e34 extends bmf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // bmf
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h34) obj).m3 = false;
                break;
            case 1:
                ((c18) obj).m2();
                break;
            case 2:
                ((kh9) obj).w = false;
                break;
            default:
                ((xja) obj).B1 = false;
                break;
        }
    }

    @Override // bmf
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((h34) obj).m3 = true;
                break;
            case 3:
                ((xja) obj).B1 = true;
                break;
        }
    }
}
