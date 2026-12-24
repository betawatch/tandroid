// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class sv extends lie {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ sv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // lie, d01
    public final void a() {
        switch (this.a) {
            case 3:
                ((jxa) this.b).S1 = true;
                break;
        }
    }

    @Override // lie, d01
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                m6c m6cVar = oVar.U0;
                if (m6cVar == null || !m6cVar.w()) {
                    return true;
                }
                oVar.U0.e(false);
                return false;
            case 1:
                z = ((bh5) obj).m;
                break;
            case 2:
                z = ((sh5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
