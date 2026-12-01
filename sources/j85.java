// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class j85 implements k85 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ y5d b;

    public j85(boolean[] zArr, y5d y5dVar) {
        this.a = zArr;
        this.b = y5dVar;
    }

    @Override // k85
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // k85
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
        y5d y5dVar = this.b;
        y5dVar.b.b(4, null, y5dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        y5d y5dVar = this.b;
        d6d.x(y5dVar.a, y5dVar.b, y5dVar.c, widgetQueryType, y5dVar.d);
    }
}
