// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class nia implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yia b;

    public /* synthetic */ nia(yia yiaVar, byte b) {
        this.a = b;
        this.b = yiaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yia yiaVar = this.b;
        switch (b) {
            case 0:
                yiaVar.c0();
                break;
            case 1:
                q11.u(yiaVar.getParentActivity(), fg6.M0(2131752112, null));
                break;
            default:
                yiaVar.c.h3.O(true);
                break;
        }
    }
}
