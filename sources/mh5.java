// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class mh5 implements nh5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ bnd b;

    public mh5(boolean[] zArr, bnd bndVar) {
        this.a = zArr;
        this.b = bndVar;
    }

    @Override // nh5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // nh5
    public final void b() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.b();
    }

    public final void c() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        bnd bndVar = this.b;
        bndVar.b.b(4, null, bndVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        bnd bndVar = this.b;
        gnd.x(bndVar.a, bndVar.b, bndVar.c, widgetQueryType, bndVar.d);
    }
}
