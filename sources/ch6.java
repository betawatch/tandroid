// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ch6 implements lv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jh6 b;

    public /* synthetic */ ch6(jh6 jh6Var, byte b) {
        this.a = b;
        this.b = jh6Var;
    }

    @Override // lv2
    public final void accept(Object obj) {
        byte b = this.a;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                jh6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                jh6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.c(new xgc((byte) 25, jh6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.c(new dh6(jh6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.c(new ah6(jh6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
