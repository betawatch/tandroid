// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class uw3 extends x7i {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uw3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // x7i
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xw3) obj).m3 = false;
                break;
            case 1:
                ((d24) obj).j0 = false;
                break;
            case 2:
                ((eo7) obj).m2();
                break;
            case 3:
                ((f19) obj).w = false;
                break;
            default:
                ((d1a) obj).B1 = false;
                break;
        }
    }

    @Override // x7i
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((xw3) obj).m3 = true;
                break;
            case 1:
                ((d24) obj).j0 = true;
                break;
            case 4:
                ((d1a) obj).B1 = true;
                break;
        }
    }
}
