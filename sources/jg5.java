// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class jg5 implements kg5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ vld b;

    public jg5(boolean[] zArr, vld vldVar) {
        this.a = zArr;
        this.b = vldVar;
    }

    @Override // kg5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // kg5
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
        vld vldVar = this.b;
        vldVar.b.b(4, null, vldVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        vld vldVar = this.b;
        amd.x(vldVar.a, vldVar.b, vldVar.c, widgetQueryType, vldVar.d);
    }
}
