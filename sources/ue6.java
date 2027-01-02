// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ue6 implements dt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df6 b;

    public /* synthetic */ ue6(df6 df6Var, byte b) {
        this.a = b;
        this.b = df6Var;
    }

    @Override // dt2
    public final void accept(Object obj) {
        byte b = this.a;
        df6 df6Var = this.b;
        switch (b) {
            case 0:
                Integer num = (Integer) obj;
                df6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new xhf(df6Var, z, (byte) 26));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new xe6(df6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new ve6(df6Var, (byte) 3));
                    break;
                }
                break;
            default:
                df6Var.m((Location) obj);
                break;
        }
    }
}
