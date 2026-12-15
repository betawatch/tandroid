// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dz3 extends sb6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dz3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // sb6, dh9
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
                ((paa) obj).y1 = true;
                break;
        }
    }

    @Override // sb6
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
                ((c9a) obj).R.y1 = false;
                break;
            case 4:
                ((paa) obj).y1 = false;
                break;
            default:
                ((c9a) obj).R.y1 = false;
                break;
        }
    }
}
