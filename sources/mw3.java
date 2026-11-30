// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mw3 extends g76 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // g76, qb9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((pw3) obj).j3 = true;
                break;
            case 1:
                ((a34) obj).g0 = true;
                break;
            case 4:
                ((f5a) obj).y1 = true;
                break;
        }
    }

    @Override // g76
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((pw3) obj).j3 = false;
                break;
            case 1:
                ((a34) obj).g0 = false;
                break;
            case 2:
                ((b14) obj).Q.g0 = false;
                break;
            case 3:
                ((t3a) obj).R.y1 = false;
                break;
            case 4:
                ((f5a) obj).y1 = false;
                break;
            default:
                ((t3a) obj).R.y1 = false;
                break;
        }
    }
}
