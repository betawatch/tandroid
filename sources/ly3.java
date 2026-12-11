// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ly3 extends k6f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ly3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // k6f
    public final void a() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((py3) obj).k3 = false;
                break;
            case 1:
                ((ms7) obj).g2();
                break;
            case 2:
                ((o79) obj).w = false;
                break;
            default:
                ((e9a) obj).y1 = false;
                break;
        }
    }

    @Override // k6f
    public final void b() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((py3) obj).k3 = true;
                break;
            case 3:
                ((e9a) obj).y1 = true;
                break;
        }
    }
}
