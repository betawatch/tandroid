// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ub5 implements vb5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ nbd b;

    public ub5(boolean[] zArr, nbd nbdVar) {
        this.a = zArr;
        this.b = nbdVar;
    }

    @Override // vb5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // vb5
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
        nbd nbdVar = this.b;
        nbdVar.b.b(4, null, nbdVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        nbd nbdVar = this.b;
        rbd.x(nbdVar.a, nbdVar.b, nbdVar.c, widgetQueryType, nbdVar.d);
    }
}
