// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class uj6 implements fw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk6 b;

    public /* synthetic */ uj6(bk6 bk6Var, byte b) {
        this.a = b;
        this.b = bk6Var;
    }

    @Override // fw2
    public final void accept(Object obj) {
        byte b = this.a;
        bk6 bk6Var = this.b;
        switch (b) {
            case 0:
                bk6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                bk6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new clc((byte) 25, bk6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new vj6(bk6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new sj6(bk6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
