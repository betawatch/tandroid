// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class pva implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ pva(jo7 jo7Var, fx5 fx5Var) {
        this.b = jo7Var;
        this.c = fx5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (rva) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = mif.a;
                llf.M3();
                int i2 = hlf.a;
                llf.M3();
                int i3 = mif.a;
                return ((jo7) obj2).b.h((fx5) obj);
        }
    }

    public pva(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
