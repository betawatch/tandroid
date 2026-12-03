// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fy3 extends y86 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fy3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // y86, ld9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((iy3) obj).j3 = true;
                break;
            case 1:
                ((s44) obj).g0 = true;
                break;
            case 4:
                ((y6a) obj).y1 = true;
                break;
        }
    }

    @Override // y86
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((iy3) obj).j3 = false;
                break;
            case 1:
                ((s44) obj).g0 = false;
                break;
            case 2:
                ((t24) obj).Q.g0 = false;
                break;
            case 3:
                ((m5a) obj).R.y1 = false;
                break;
            case 4:
                ((y6a) obj).y1 = false;
                break;
            default:
                ((m5a) obj).R.y1 = false;
                break;
        }
    }
}
