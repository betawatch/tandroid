// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c32 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ b32(c32 c32Var, String str, int i, byte b) {
        this.a = b;
        this.b = c32Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                c32 c32Var = this.b;
                String str = this.c;
                int i = this.d;
                c32Var.getClass();
                hl.d3(new b32(c32Var, str, i, (byte) 1));
                break;
            default:
                c32 c32Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                c32Var2.getClass();
                int i3 = wec.t0;
                Utilities.g.c(new jz0(c32Var2, str2, new ArrayList(wv2.r(i3).Z.values()), new ArrayList(wv2.r(i3).f0), i3, i2));
                break;
        }
    }
}
