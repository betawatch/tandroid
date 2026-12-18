// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class cp6 implements lx2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jp6 b;

    public /* synthetic */ cp6(jp6 jp6Var, byte b) {
        this.a = b;
        this.b = jp6Var;
    }

    @Override // lx2
    public final void accept(Object obj) {
        byte b = this.a;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                jp6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                jp6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new ytc((byte) 25, jp6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new dp6(jp6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new ap6(jp6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
