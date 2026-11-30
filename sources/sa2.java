// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ sa2(ta2 ta2Var, String str, byte b) {
        this.a = b;
        this.b = ta2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ta2 ta2Var = this.b;
                String str = this.c;
                ta2Var.getClass();
                gl.d3(new sa2(ta2Var, str, (byte) 1));
                break;
            default:
                ta2 ta2Var2 = this.b;
                String str2 = this.c;
                ta2Var2.f = null;
                Utilities.g.c(new qn1(ta2Var2, str2, new ArrayList(ta2Var2.h.w), (byte) 18));
                break;
        }
    }
}
