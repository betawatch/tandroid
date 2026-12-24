// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qh5 implements rh5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ jod b;

    public qh5(boolean[] zArr, jod jodVar) {
        this.a = zArr;
        this.b = jodVar;
    }

    @Override // rh5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // rh5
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
        jod jodVar = this.b;
        jodVar.b.b(4, null, jodVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        jod jodVar = this.b;
        ood.x(jodVar.a, jodVar.b, jodVar.c, widgetQueryType, jodVar.d);
    }
}
