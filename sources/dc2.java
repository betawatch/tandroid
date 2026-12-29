// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class dc2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u42 b;
    public final /* synthetic */ String c;

    public /* synthetic */ dc2(u42 u42Var, String str, byte b) {
        this.a = b;
        this.b = u42Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                u42 u42Var = this.b;
                String str = this.c;
                u42Var.getClass();
                nm.h3(new dc2(u42Var, str, (byte) 1));
                break;
            default:
                u42 u42Var2 = this.b;
                String str2 = this.c;
                u42Var2.h = null;
                Utilities.g.b(new ip1((Object) u42Var2, str2, (Object) new ArrayList(((ec2) u42Var2.n).w), (byte) 16));
                break;
        }
    }
}
