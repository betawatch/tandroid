// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
