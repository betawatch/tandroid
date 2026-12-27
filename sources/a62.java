// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a62 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b62 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ a62(b62 b62Var, String str, int i, byte b) {
        this.a = b;
        this.b = b62Var;
        this.c = str;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                b62 b62Var = this.b;
                String str = this.c;
                int i = this.d;
                b62Var.getClass();
                an.h3(new a62(b62Var, str, i, (byte) 1));
                break;
            default:
                b62 b62Var2 = this.b;
                String str2 = this.c;
                int i2 = this.d;
                b62Var2.getClass();
                int i3 = aee.w0;
                Utilities.g.b(new a21(b62Var2, str2, new ArrayList(a03.r(i3).c0.values()), new ArrayList(a03.r(i3).i0), i3, i2));
                break;
        }
    }
}
