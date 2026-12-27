// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class cq6 implements fy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq6 b;

    public /* synthetic */ cq6(jq6 jq6Var, byte b) {
        this.a = b;
        this.b = jq6Var;
    }

    @Override // fy2
    public final void accept(Object obj) {
        byte b = this.a;
        jq6 jq6Var = this.b;
        switch (b) {
            case 0:
                jq6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                jq6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new zde((byte) 25, jq6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new dq6(jq6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new aq6(jq6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
