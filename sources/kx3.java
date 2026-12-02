// default package

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class kx3 extends c86 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kx3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // c86, vc9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((nx3) obj).j3 = true;
                break;
            case 1:
                ((w34) obj).g0 = true;
                break;
            case 4:
                ((i6a) obj).y1 = true;
                break;
        }
    }

    @Override // c86
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((nx3) obj).j3 = false;
                break;
            case 1:
                ((w34) obj).g0 = false;
                break;
            case 2:
                ((x14) obj).Q.g0 = false;
                break;
            case 3:
                ((w4a) obj).R.y1 = false;
                break;
            case 4:
                ((i6a) obj).y1 = false;
                break;
            default:
                ((w4a) obj).R.y1 = false;
                break;
        }
    }
}
