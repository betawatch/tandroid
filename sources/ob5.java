// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ob5 implements pb5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ abd b;

    public ob5(boolean[] zArr, abd abdVar) {
        this.a = zArr;
        this.b = abdVar;
    }

    @Override // pb5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // pb5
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
        abd abdVar = this.b;
        abdVar.b.b(4, null, abdVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        abd abdVar = this.b;
        ebd.x(abdVar.a, abdVar.b, abdVar.c, widgetQueryType, abdVar.d);
    }
}
