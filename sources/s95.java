// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class s95 implements t95 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ v8d b;

    public s95(boolean[] zArr, v8d v8dVar) {
        this.a = zArr;
        this.b = v8dVar;
    }

    @Override // t95
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // t95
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
        v8d v8dVar = this.b;
        v8dVar.b.b(4, null, v8dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        v8d v8dVar = this.b;
        z8d.x(v8dVar.a, v8dVar.b, v8dVar.c, widgetQueryType, v8dVar.d);
    }
}
