// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ky3 extends n96 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ky3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // n96, af9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((ny3) obj).k3 = true;
                break;
            case 1:
                ((w44) obj).g0 = true;
                break;
            case 4:
                ((r8a) obj).y1 = true;
                break;
        }
    }

    @Override // n96
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((ny3) obj).k3 = false;
                break;
            case 1:
                ((w44) obj).g0 = false;
                break;
            case 2:
                ((x24) obj).Q.g0 = false;
                break;
            case 3:
                ((f7a) obj).R.y1 = false;
                break;
            case 4:
                ((r8a) obj).y1 = false;
                break;
            default:
                ((f7a) obj).R.y1 = false;
                break;
        }
    }
}
