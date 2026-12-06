// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lu extends g2e {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lu(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // g2e, ly0
    public final void a() {
        switch (this.a) {
            case 3:
                ((qla) this.b).P1 = true;
                break;
        }
    }

    @Override // g2e, ly0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o oVar = (o) obj;
                ttb ttbVar = oVar.R0;
                if (ttbVar == null || !ttbVar.w()) {
                    return true;
                }
                oVar.R0.e(false);
                return false;
            case 1:
                z = ((d95) obj).m;
                break;
            case 2:
                z = ((u95) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
