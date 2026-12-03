// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
