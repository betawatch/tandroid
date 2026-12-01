// default package

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class kx3 extends d86 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kx3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // d86, uc9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((nx3) obj).j3 = true;
                break;
            case 1:
                ((x34) obj).g0 = true;
                break;
            case 4:
                ((h6a) obj).y1 = true;
                break;
        }
    }

    @Override // d86
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((nx3) obj).j3 = false;
                break;
            case 1:
                ((x34) obj).g0 = false;
                break;
            case 2:
                ((y14) obj).Q.g0 = false;
                break;
            case 3:
                ((v4a) obj).R.y1 = false;
                break;
            case 4:
                ((h6a) obj).y1 = false;
                break;
            default:
                ((v4a) obj).R.y1 = false;
                break;
        }
    }
}
