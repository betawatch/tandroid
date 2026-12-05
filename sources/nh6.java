// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class nh6 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uh6 b;

    public /* synthetic */ nh6(uh6 uh6Var, byte b) {
        this.a = b;
        this.b = uh6Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        uh6 uh6Var = this.b;
        switch (b) {
            case 0:
                uh6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                uh6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new mic((byte) 25, uh6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new oh6(uh6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new lh6(uh6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
