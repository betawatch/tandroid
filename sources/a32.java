// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a32 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ a32(b32 b32Var, String str, int i, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                b32 b32Var = this.b;
                String str = this.c;
                int i = this.d;
                b32Var.getClass();
                pm.h3(new a32(b32Var, str, i, (byte) 1));
                break;
            default:
                b32 b32Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                b32Var2.getClass();
                int i3 = zhf.w0;
                Utilities.g.b(new p01(b32Var2, str2, new ArrayList(uv2.r(i3).c0.values()), new ArrayList(uv2.r(i3).i0), i3, i2));
                break;
        }
    }
}
