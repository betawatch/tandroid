// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j62 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ i62(j62 j62Var, String str, int i, byte b) {
        this.a = b;
        this.b = j62Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                j62 j62Var = this.b;
                String str = this.c;
                int i = this.d;
                j62Var.getClass();
                cn.g3(new i62(j62Var, str, i, (byte) 1));
                break;
            default:
                j62 j62Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                j62Var2.getClass();
                int i3 = hwc.w0;
                Utilities.g.b(new h21(j62Var2, str2, new ArrayList(j03.r(i3).c0.values()), new ArrayList(j03.r(i3).i0), i3, i2));
                break;
        }
    }
}
