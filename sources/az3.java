// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class az3 extends nb6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ az3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // nb6, xg9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((dz3) obj).k3 = true;
                break;
            case 1:
                ((m54) obj).g0 = true;
                break;
            case 4:
                ((jaa) obj).y1 = true;
                break;
        }
    }

    @Override // nb6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((dz3) obj).k3 = false;
                break;
            case 1:
                ((m54) obj).g0 = false;
                break;
            case 2:
                ((n34) obj).Q.g0 = false;
                break;
            case 3:
                ((w8a) obj).R.y1 = false;
                break;
            case 4:
                ((jaa) obj).y1 = false;
                break;
            default:
                ((w8a) obj).R.y1 = false;
                break;
        }
    }
}
