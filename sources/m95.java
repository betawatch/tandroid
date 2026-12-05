// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class m95 implements n95 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ p8d b;

    public m95(boolean[] zArr, p8d p8dVar) {
        this.a = zArr;
        this.b = p8dVar;
    }

    @Override // n95
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // n95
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
        p8d p8dVar = this.b;
        p8dVar.b.b(4, null, p8dVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        p8d p8dVar = this.b;
        t8d.x(p8dVar.a, p8dVar.b, p8dVar.c, widgetQueryType, p8dVar.d);
    }
}
