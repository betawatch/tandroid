// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ig6 implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg6 b;

    public /* synthetic */ ig6(pg6 pg6Var, byte b) {
        this.a = b;
        this.b = pg6Var;
    }

    @Override // su2
    public final void accept(Object obj) {
        byte b = this.a;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                pg6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                pg6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.c(new agc((byte) 25, pg6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.c(new jg6(pg6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.c(new gg6(pg6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
