// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class hg6 implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ og6 b;

    public /* synthetic */ hg6(og6 og6Var, byte b) {
        this.a = b;
        this.b = og6Var;
    }

    @Override // su2
    public final void accept(Object obj) {
        byte b = this.a;
        og6 og6Var = this.b;
        switch (b) {
            case 0:
                og6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                og6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.c(new cgc((byte) 25, og6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.c(new ig6(og6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.c(new fg6(og6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
