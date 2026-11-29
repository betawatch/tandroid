// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class d75 implements e75 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ n3d b;

    public d75(boolean[] zArr, n3d n3dVar) {
        this.a = zArr;
        this.b = n3dVar;
    }

    @Override // e75
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // e75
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
        n3d n3dVar = this.b;
        n3dVar.b.b(4, null, n3dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        n3d n3dVar = this.b;
        r3d.x(n3dVar.a, n3dVar.b, n3dVar.c, widgetQueryType, n3dVar.d);
    }
}
