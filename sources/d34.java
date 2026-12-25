// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d34 extends di6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d34(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // di6, ro9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((f34) obj).m3 = true;
                break;
            case 1:
                ((n94) obj).j0 = true;
                break;
            case 4:
                ((xia) obj).B1 = true;
                break;
        }
    }

    @Override // di6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((f34) obj).m3 = false;
                break;
            case 1:
                ((n94) obj).j0 = false;
                break;
            case 2:
                ((p74) obj).Q.j0 = false;
                break;
            case 3:
                ((lha) obj).R.B1 = false;
                break;
            case 4:
                ((xia) obj).B1 = false;
                break;
            default:
                ((lha) obj).R.B1 = false;
                break;
        }
    }
}
