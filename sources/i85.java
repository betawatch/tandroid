// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class i85 implements j85 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ a6d b;

    public i85(boolean[] zArr, a6d a6dVar) {
        this.a = zArr;
        this.b = a6dVar;
    }

    @Override // j85
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // j85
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
        a6d a6dVar = this.b;
        a6dVar.b.b(4, null, a6dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        a6d a6dVar = this.b;
        e6d.x(a6dVar.a, a6dVar.b, a6dVar.c, widgetQueryType, a6dVar.d);
    }
}
