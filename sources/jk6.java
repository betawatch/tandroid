// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class jk6 implements dw2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qk6 b;

    public /* synthetic */ jk6(qk6 qk6Var, byte b) {
        this.a = b;
        this.b = qk6Var;
    }

    @Override // dw2
    public final void accept(Object obj) {
        byte b = this.a;
        qk6 qk6Var = this.b;
        switch (b) {
            case 0:
                qk6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                qk6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new ync((byte) 25, qk6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new kk6(qk6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new hk6(qk6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
