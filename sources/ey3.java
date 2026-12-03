// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ey3 extends w86 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // w86, kd9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((hy3) obj).j3 = true;
                break;
            case 1:
                ((r44) obj).g0 = true;
                break;
            case 4:
                ((x6a) obj).y1 = true;
                break;
        }
    }

    @Override // w86
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((hy3) obj).j3 = false;
                break;
            case 1:
                ((r44) obj).g0 = false;
                break;
            case 2:
                ((s24) obj).Q.g0 = false;
                break;
            case 3:
                ((l5a) obj).R.y1 = false;
                break;
            case 4:
                ((x6a) obj).y1 = false;
                break;
            default:
                ((l5a) obj).R.y1 = false;
                break;
        }
    }
}
