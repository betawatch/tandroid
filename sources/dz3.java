// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dz3 extends qb6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dz3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // qb6, bh9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((gz3) obj).k3 = true;
                break;
            case 1:
                ((p54) obj).g0 = true;
                break;
            case 4:
                ((naa) obj).y1 = true;
                break;
        }
    }

    @Override // qb6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((gz3) obj).k3 = false;
                break;
            case 1:
                ((p54) obj).g0 = false;
                break;
            case 2:
                ((q34) obj).Q.g0 = false;
                break;
            case 3:
                ((a9a) obj).R.y1 = false;
                break;
            case 4:
                ((naa) obj).y1 = false;
                break;
            default:
                ((a9a) obj).R.y1 = false;
                break;
        }
    }
}
