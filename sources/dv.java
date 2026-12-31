// default package

import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class dv extends e4h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // e4h, ny0
    public final void a() {
        switch (this.a) {
            case 3:
                ((bia) this.b).S1 = true;
                break;
        }
    }

    @Override // e4h, ny0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                l lVar = (l) obj;
                ate ateVar = lVar.U0;
                if (ateVar == null || !ateVar.w()) {
                    return true;
                }
                lVar.U0.e(false);
                return false;
            case 1:
                z = ((x95) obj).m;
                break;
            case 2:
                z = ((na5) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
