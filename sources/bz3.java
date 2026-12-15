// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class bz3 extends s8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bz3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // s8f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fz3) obj).k3 = false;
                break;
            case 1:
                ((mt7) obj).f2();
                break;
            case 2:
                ((t89) obj).w = false;
                break;
            default:
                ((maa) obj).y1 = false;
                break;
        }
    }

    @Override // s8f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((fz3) obj).k3 = true;
                break;
            case 3:
                ((maa) obj).y1 = true;
                break;
        }
    }
}
