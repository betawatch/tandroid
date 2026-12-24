// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class dz3 extends ec6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dz3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // ec6, yi9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((fz3) obj).j3 = true;
                break;
            case 1:
                ((n54) obj).g0 = true;
                break;
            case 4:
                ((jca) obj).y1 = true;
                break;
        }
    }

    @Override // ec6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((fz3) obj).j3 = false;
                break;
            case 1:
                ((n54) obj).g0 = false;
                break;
            case 2:
                ((p34) obj).Q.g0 = false;
                break;
            case 3:
                ((xaa) obj).R.y1 = false;
                break;
            case 4:
                ((jca) obj).y1 = false;
                break;
            default:
                ((xaa) obj).R.y1 = false;
                break;
        }
    }
}
