// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class us7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vs7 b;
    public final /* synthetic */ String c;

    public /* synthetic */ us7(vs7 vs7Var, String str, byte b) {
        this.a = b;
        this.b = vs7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                vs7 vs7Var = this.b;
                String str = this.c;
                vs7Var.getClass();
                hl.d3(new us7(vs7Var, str, r1));
                break;
            default:
                vs7 vs7Var2 = this.b;
                String str2 = this.c;
                jz9 jz9Var = vs7Var2.h;
                int i = vs7Var2.n.s;
                jz9Var.g(str2, true, (i == 1 || i == 3) ? (byte) 0 : (byte) 1, true, false, 0L, false, 0, 0);
                Utilities.g.c(new qf7((Object) vs7Var2, (Object) str2, new ArrayList(vs7Var2.n.x), (byte) 17));
                break;
        }
    }
}
