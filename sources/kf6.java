// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class kf6 implements yt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf6 b;

    public /* synthetic */ kf6(rf6 rf6Var, byte b) {
        this.a = b;
        this.b = rf6Var;
    }

    @Override // yt2
    public final void accept(Object obj) {
        byte b = this.a;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                rf6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                rf6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.c(new vec((byte) 25, rf6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.c(new lf6(rf6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.c(new if6(rf6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
