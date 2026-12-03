// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
