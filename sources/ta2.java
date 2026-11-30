// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua2 b;
    public final /* synthetic */ String c;

    public /* synthetic */ ta2(ua2 ua2Var, String str, byte b) {
        this.a = b;
        this.b = ua2Var;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ua2 ua2Var = this.b;
                String str = this.c;
                ua2Var.getClass();
                hl.d3(new ta2(ua2Var, str, (byte) 1));
                break;
            default:
                ua2 ua2Var2 = this.b;
                String str2 = this.c;
                ua2Var2.f = null;
                Utilities.g.c(new qn1(ua2Var2, str2, new ArrayList(ua2Var2.h.w), (byte) 18));
                break;
        }
    }
}
