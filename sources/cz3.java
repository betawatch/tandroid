// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cz3 extends pb6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cz3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // pb6, ah9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((fz3) obj).k3 = true;
                break;
            case 1:
                ((o54) obj).g0 = true;
                break;
            case 4:
                ((maa) obj).y1 = true;
                break;
        }
    }

    @Override // pb6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((fz3) obj).k3 = false;
                break;
            case 1:
                ((o54) obj).g0 = false;
                break;
            case 2:
                ((p34) obj).Q.g0 = false;
                break;
            case 3:
                ((z8a) obj).R.y1 = false;
                break;
            case 4:
                ((maa) obj).y1 = false;
                break;
            default:
                ((z8a) obj).R.y1 = false;
                break;
        }
    }
}
