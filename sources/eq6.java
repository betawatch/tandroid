// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class eq6 implements gy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lq6 b;

    public /* synthetic */ eq6(lq6 lq6Var, byte b) {
        this.a = b;
        this.b = lq6Var;
    }

    @Override // gy2
    public final void accept(Object obj) {
        byte b = this.a;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                lq6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                lq6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new lfe((byte) 25, lq6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new fq6(lq6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new cq6(lq6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
