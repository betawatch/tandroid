// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class i65 implements j65 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ d3d b;

    public i65(boolean[] zArr, d3d d3dVar) {
        this.a = zArr;
        this.b = d3dVar;
    }

    @Override // j65
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // j65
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
        d3d d3dVar = this.b;
        d3dVar.b.b(4, null, d3dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        d3d d3dVar = this.b;
        h3d.x(d3dVar.a, d3dVar.b, d3dVar.c, widgetQueryType, d3dVar.d);
    }
}
