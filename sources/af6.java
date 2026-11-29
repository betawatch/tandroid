// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class af6 implements uu2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf6 b;

    public /* synthetic */ af6(hf6 hf6Var, byte b) {
        this.a = b;
        this.b = hf6Var;
    }

    @Override // uu2
    public final void accept(Object obj) {
        byte b = this.a;
        hf6 hf6Var = this.b;
        switch (b) {
            case 0:
                hf6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                hf6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.c(new zdc((byte) 25, hf6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.c(new bf6(hf6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.c(new ye6(hf6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
