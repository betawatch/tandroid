// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class iq6 implements my2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pq6 b;

    public /* synthetic */ iq6(pq6 pq6Var, byte b) {
        this.a = b;
        this.b = pq6Var;
    }

    @Override // my2
    public final void accept(Object obj) {
        byte b = this.a;
        pq6 pq6Var = this.b;
        switch (b) {
            case 0:
                pq6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                pq6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new xuc((byte) 25, pq6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new jq6(pq6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new gq6(pq6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
