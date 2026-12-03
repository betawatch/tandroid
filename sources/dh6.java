// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class dh6 implements mv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh6 b;

    public /* synthetic */ dh6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override // mv2
    public final void accept(Object obj) {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                kh6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                kh6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new xgc((byte) 25, kh6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new eh6(kh6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new bh6(kh6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
