// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class fe6 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me6 b;

    public /* synthetic */ fe6(me6 me6Var, byte b) {
        this.a = b;
        this.b = me6Var;
    }

    @Override // yt2
    public final void accept(Object obj) {
        byte b = this.a;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                me6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                me6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.c(new odc((byte) 25, me6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.c(new ge6(me6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.c(new de6(me6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
