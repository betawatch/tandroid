// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s32 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ r32(s32 s32Var, String str, int i, byte b) {
        this.a = b;
        this.b = s32Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                s32 s32Var = this.b;
                String str = this.c;
                int i = this.d;
                s32Var.getClass();
                gl.d3(new r32(s32Var, str, i, (byte) 1));
                break;
            default:
                s32 s32Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                s32Var2.getClass();
                int i3 = dgc.t0;
                Utilities.g.c(new uz0(s32Var2, str2, new ArrayList(pw2.r(i3).Z.values()), new ArrayList(pw2.r(i3).f0), i3, i2));
                break;
        }
    }
}
