// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c34 extends tkf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c34(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tkf
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((f34) obj).m3 = false;
                break;
            case 1:
                ((o08) obj).m2();
                break;
            case 2:
                ((lg9) obj).w = false;
                break;
            default:
                ((xia) obj).B1 = false;
                break;
        }
    }

    @Override // tkf
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((f34) obj).m3 = true;
                break;
            case 3:
                ((xia) obj).B1 = true;
                break;
        }
    }
}
