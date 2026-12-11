// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jc2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ic2(jc2 jc2Var, String str, byte b) {
        this.a = b;
        this.b = jc2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jc2 jc2Var = this.b;
                String str = this.c;
                jc2Var.getClass();
                am.f3(new ic2(jc2Var, str, (byte) 1));
                break;
            default:
                jc2 jc2Var2 = this.b;
                String str2 = this.c;
                jc2Var2.f = null;
                Utilities.g.b(new wo1((Object) jc2Var2, str2, (Object) new ArrayList(jc2Var2.h.w), (byte) 16));
                break;
        }
    }
}
