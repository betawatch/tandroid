// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class qb5 implements rb5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ jbd b;

    public qb5(boolean[] zArr, jbd jbdVar) {
        this.a = zArr;
        this.b = jbdVar;
    }

    @Override // rb5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // rb5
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
        jbd jbdVar = this.b;
        jbdVar.b.b(4, null, jbdVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        jbd jbdVar = this.b;
        nbd.x(jbdVar.a, jbdVar.b, jbdVar.c, widgetQueryType, jbdVar.d);
    }
}
