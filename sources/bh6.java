// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class bh6 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ih6 b;

    public /* synthetic */ bh6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                ih6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                ih6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.c(new wgc((byte) 25, ih6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.c(new ch6(ih6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.c(new zg6(ih6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
