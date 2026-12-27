// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pmb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnb b;

    public /* synthetic */ pmb(cnb cnbVar, byte b) {
        this.a = b;
        this.b = cnbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cnb cnbVar = this.b;
        switch (b) {
            case 0:
                cnbVar.m1.f();
                break;
            case 1:
                cnbVar.m1.f();
                break;
            case 2:
                cnbVar.dismiss();
                c57.e0(cnbVar.a).j2(cnbVar.getContext(), cnbVar.L1, 1, cnbVar.E1, false, false);
                break;
            case 3:
                wp7.w1(cnbVar.a).O3("stickers", cnbVar.E1, 1, null);
                break;
            default:
                cnbVar.dismiss();
                c57.e0(cnbVar.a).j2(cnbVar.getContext(), cnbVar.L1, 1, cnbVar.E1, false, false);
                break;
        }
    }
}
