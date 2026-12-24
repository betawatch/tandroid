// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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
                int i = lif.a;
                klf.M3();
                int i2 = glf.a;
                klf.M3();
                int i3 = lif.a;
                return ((jo7) obj2).b.h((fx5) obj);
        }
    }

    public pva(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
