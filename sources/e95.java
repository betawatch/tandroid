// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class e95 implements f95 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ x6d b;

    public e95(boolean[] zArr, x6d x6dVar) {
        this.a = zArr;
        this.b = x6dVar;
    }

    @Override // f95
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // f95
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
        x6d x6dVar = this.b;
        x6dVar.b.b(4, null, x6dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        x6d x6dVar = this.b;
        c7d.x(x6dVar.a, x6dVar.b, x6dVar.c, widgetQueryType, x6dVar.d);
    }
}
