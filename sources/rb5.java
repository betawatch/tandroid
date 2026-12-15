// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class rb5 implements sb5 {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ lbd b;

    public rb5(boolean[] zArr, lbd lbdVar) {
        this.a = zArr;
        this.b = lbdVar;
    }

    @Override // sb5
    public final void a() {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        this.b.a();
    }

    @Override // sb5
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
        lbd lbdVar = this.b;
        lbdVar.b.b(4, null, lbdVar.c);
    }

    public final void d(TLRPC.WidgetQueryType widgetQueryType) {
        boolean[] zArr = this.a;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        lbd lbdVar = this.b;
        pbd.x(lbdVar.a, lbdVar.b, lbdVar.c, widgetQueryType, lbdVar.d);
    }
}
