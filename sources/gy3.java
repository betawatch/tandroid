// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gy3 extends i96 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gy3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // i96, qe9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((jy3) obj).j3 = true;
                break;
            case 1:
                ((s44) obj).g0 = true;
                break;
            case 4:
                ((g8a) obj).y1 = true;
                break;
        }
    }

    @Override // i96
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((jy3) obj).j3 = false;
                break;
            case 1:
                ((s44) obj).g0 = false;
                break;
            case 2:
                ((t24) obj).Q.g0 = false;
                break;
            case 3:
                ((u6a) obj).R.y1 = false;
                break;
            case 4:
                ((g8a) obj).y1 = false;
                break;
            default:
                ((u6a) obj).R.y1 = false;
                break;
        }
    }
}
