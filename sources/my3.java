// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class my3 extends ra6 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ my3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // ra6, vf9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((py3) obj).k3 = true;
                break;
            case 1:
                ((y44) obj).g0 = true;
                break;
            case 4:
                ((e9a) obj).y1 = true;
                break;
        }
    }

    @Override // ra6
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((py3) obj).k3 = false;
                break;
            case 1:
                ((y44) obj).g0 = false;
                break;
            case 2:
                ((z24) obj).Q.g0 = false;
                break;
            case 3:
                ((s7a) obj).R.y1 = false;
                break;
            case 4:
                ((e9a) obj).y1 = false;
                break;
            default:
                ((s7a) obj).R.y1 = false;
                break;
        }
    }
}
