// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iy3 extends n86 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iy3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override // n86, nc9
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((ky3) obj).m3 = true;
                break;
            case 1:
                ((w34) obj).j0 = true;
                break;
            case 4:
                ((q5a) obj).B1 = true;
                break;
        }
    }

    @Override // n86
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((ky3) obj).m3 = false;
                break;
            case 1:
                ((w34) obj).j0 = false;
                break;
            case 2:
                ((t14) obj).R.j0 = false;
                break;
            case 3:
                ((e4a) obj).R.B1 = false;
                break;
            case 4:
                ((q5a) obj).B1 = false;
                break;
            default:
                ((e4a) obj).R.B1 = false;
                break;
        }
    }
}
