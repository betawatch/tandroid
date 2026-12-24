// default package

import android.location.Location;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class lq6 implements oy2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sq6 b;

    public /* synthetic */ lq6(sq6 sq6Var, byte b) {
        this.a = b;
        this.b = sq6Var;
    }

    @Override // oy2
    public final void accept(Object obj) {
        byte b = this.a;
        sq6 sq6Var = this.b;
        switch (b) {
            case 0:
                sq6Var.m((Location) obj);
                break;
            default:
                Integer num = (Integer) obj;
                sq6Var.getClass();
                int intValue = num.intValue();
                boolean z = true;
                if (intValue == 0) {
                    Utilities.d.b(new gwc((byte) 25, sq6Var, z));
                    break;
                } else if (intValue == 1) {
                    Utilities.d.b(new mq6(sq6Var, num, (byte) 0));
                    break;
                } else if (intValue == 2) {
                    Utilities.d.b(new jq6(sq6Var, (byte) 3));
                    break;
                }
                break;
        }
    }
}
