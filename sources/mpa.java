// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class mpa implements Callable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mpa(ak7 ak7Var, it5 it5Var) {
        this.b = ak7Var;
        this.c = it5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (opa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = s9f.a;
                rcf.O3();
                int i2 = ncf.a;
                rcf.O3();
                int i3 = s9f.a;
                return ((ak7) obj2).b.e((it5) obj);
        }
    }

    public mpa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
