// default package

import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class dv extends y3h {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dv(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // y3h, iy0
    public final void a() {
        switch (this.a) {
            case 3:
                ((lda) this.b).S1 = true;
                break;
        }
    }

    @Override // y3h, iy0
    public final boolean b() {
        boolean z;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                l lVar = (l) obj;
                fte fteVar = lVar.U0;
                if (fteVar == null || !fteVar.w()) {
                    return true;
                }
                lVar.U0.e(false);
                return false;
            case 1:
                z = ((b85) obj).m;
                break;
            case 2:
                z = ((r85) obj).d;
                break;
            default:
                return super.b();
        }
        return !z;
    }
}
