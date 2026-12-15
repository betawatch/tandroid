// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class sj6 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zj6 b;

    public /* synthetic */ sj6(zj6 zj6Var, byte b) {
        this.a = b;
        this.b = zj6Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        zj6 zj6Var = this.b;
        switch (b) {
            case 0:
                zj6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                zj6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new vkc((byte) 25, zj6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new tj6(zj6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new qj6(zj6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
