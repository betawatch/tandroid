// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class l75 implements m75 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ v4d b;

    public l75(boolean[] zArr, v4d v4dVar) {
        this.a = zArr;
        this.b = v4dVar;
    }

    @Override // m75
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // m75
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
        v4d v4dVar = this.b;
        v4dVar.b.b(4, null, v4dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        v4d v4dVar = this.b;
        z4d.x(v4dVar.a, v4dVar.b, v4dVar.c, widgetQueryType, v4dVar.d);
    }
}
