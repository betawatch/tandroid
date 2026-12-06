// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class sh6 implements pv2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh6 b;

    public /* synthetic */ sh6(zh6 zh6Var, byte b) {
        this.a = b;
        this.b = zh6Var;
    }

    @Override // pv2
    public final void accept(Object obj) {
        byte b = this.a;
        zh6 zh6Var = this.b;
        switch (b) {
            case 0:
                zh6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                zh6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new tic((byte) 25, zh6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new th6(zh6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new qh6(zh6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
