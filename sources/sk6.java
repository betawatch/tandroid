// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class sk6 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk6 b;

    public /* synthetic */ sk6(zk6 zk6Var, byte b) {
        this.a = b;
        this.b = zk6Var;
    }

    @Override // pv2
    public final void accept(Object obj) {
        byte b = this.a;
        zk6 zk6Var = this.b;
        switch (b) {
            case 0:
                zk6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                zk6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new s9f(zk6Var, z, (byte) 26));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new tk6(zk6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new qk6(zk6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
