// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jw3 extends c66 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jw3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // c66, ja9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((mw3) obj).j3 = true;
                break;
            case 1:
                ((x24) obj).g0 = true;
                break;
            case 4:
                ((y3a) obj).y1 = true;
                break;
        }
    }

    @Override // c66
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((mw3) obj).j3 = false;
                break;
            case 1:
                ((x24) obj).g0 = false;
                break;
            case 2:
                ((y04) obj).Q.g0 = false;
                break;
            case 3:
                ((m2a) obj).R.y1 = false;
                break;
            case 4:
                ((y3a) obj).y1 = false;
                break;
            default:
                ((m2a) obj).R.y1 = false;
                break;
        }
    }
}
