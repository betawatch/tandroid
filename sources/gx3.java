// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class gx3 extends x66 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gx3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // x66, ta9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((jx3) obj).j3 = true;
                break;
            case 1:
                ((t34) obj).g0 = true;
                break;
            case 4:
                ((g4a) obj).y1 = true;
                break;
        }
    }

    @Override // x66
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((jx3) obj).j3 = false;
                break;
            case 1:
                ((t34) obj).g0 = false;
                break;
            case 2:
                ((u14) obj).Q.g0 = false;
                break;
            case 3:
                ((u2a) obj).R.y1 = false;
                break;
            case 4:
                ((g4a) obj).y1 = false;
                break;
            default:
                ((u2a) obj).R.y1 = false;
                break;
        }
    }
}
