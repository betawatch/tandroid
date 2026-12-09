// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oy3 extends ta6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oy3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // ta6, eg9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((ry3) obj).k3 = true;
                break;
            case 1:
                ((a54) obj).g0 = true;
                break;
            case 4:
                ((m9a) obj).y1 = true;
                break;
        }
    }

    @Override // ta6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((ry3) obj).k3 = false;
                break;
            case 1:
                ((a54) obj).g0 = false;
                break;
            case 2:
                ((b34) obj).Q.g0 = false;
                break;
            case 3:
                ((z7a) obj).R.y1 = false;
                break;
            case 4:
                ((m9a) obj).y1 = false;
                break;
            default:
                ((z7a) obj).R.y1 = false;
                break;
        }
    }
}
