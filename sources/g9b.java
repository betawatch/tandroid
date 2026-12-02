// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u9b b;

    public /* synthetic */ g9b(u9b u9bVar, byte b) {
        this.a = b;
        this.b = u9bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u9b u9bVar = this.b;
        switch (b) {
            case 0:
                u9bVar.j1.f();
                break;
            case 1:
                u9bVar.j1.f();
                break;
            case 2:
                u9bVar.dismiss();
                nv6.d0(u9bVar.a).i2(u9bVar.getContext(), u9bVar.I1, 1, u9bVar.B1, false, false);
                break;
            case 3:
                fg7.s1(u9bVar.a).H3("stickers", u9bVar.B1, 1, null);
                break;
            default:
                u9bVar.dismiss();
                nv6.d0(u9bVar.a).i2(u9bVar.getContext(), u9bVar.I1, 1, u9bVar.B1, false, false);
                break;
        }
    }
}
