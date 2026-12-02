// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ey3 extends x86 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ey3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // x86, ld9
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
                ((y6a) obj).y1 = true;
                break;
        }
    }

    @Override // x86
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
