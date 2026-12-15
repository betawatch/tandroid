// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class cz3 extends u8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // u8f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gz3) obj).k3 = false;
                break;
            case 1:
                ((nt7) obj).f2();
                break;
            case 2:
                ((u89) obj).w = false;
                break;
            default:
                ((naa) obj).y1 = false;
                break;
        }
    }

    @Override // u8f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((gz3) obj).k3 = true;
                break;
            case 3:
                ((naa) obj).y1 = true;
                break;
        }
    }
}
