// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a34 extends zh6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a34(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // zh6, lp9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((c34) obj).m3 = true;
                break;
            case 1:
                ((j94) obj).j0 = true;
                break;
            case 4:
                ((pja) obj).B1 = true;
                break;
        }
    }

    @Override // zh6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((c34) obj).m3 = false;
                break;
            case 1:
                ((j94) obj).j0 = false;
                break;
            case 2:
                ((l74) obj).Q.j0 = false;
                break;
            case 3:
                ((eia) obj).R.B1 = false;
                break;
            case 4:
                ((pja) obj).B1 = false;
                break;
            default:
                ((eia) obj).R.B1 = false;
                break;
        }
    }
}
