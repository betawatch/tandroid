// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class ac5 implements bc5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ ved b;

    public ac5(boolean[] zArr, ved vedVar) {
        this.a = zArr;
        this.b = vedVar;
    }

    @Override // bc5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // bc5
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
        ved vedVar = this.b;
        vedVar.b.b(4, null, vedVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        ved vedVar = this.b;
        zed.x(vedVar.a, vedVar.b, vedVar.c, widgetQueryType, vedVar.d);
    }
}
