// default package

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f34 extends fi6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f34(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // fi6, rp9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((h34) obj).m3 = true;
                break;
            case 1:
                ((p94) obj).j0 = true;
                break;
            case 4:
                ((xja) obj).B1 = true;
                break;
        }
    }

    @Override // fi6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((h34) obj).m3 = false;
                break;
            case 1:
                ((p94) obj).j0 = false;
                break;
            case 2:
                ((r74) obj).Q.j0 = false;
                break;
            case 3:
                ((lia) obj).R.B1 = false;
                break;
            case 4:
                ((xja) obj).B1 = false;
                break;
            default:
                ((lia) obj).R.B1 = false;
                break;
        }
    }
}
