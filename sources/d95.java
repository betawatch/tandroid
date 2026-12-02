// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final class d95 implements e95 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ x6d b;

    public d95(boolean[] zArr, x6d x6dVar) {
        this.a = zArr;
        this.b = x6dVar;
    }

    @Override // e95
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // e95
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
