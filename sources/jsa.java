// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class jsa implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jsa(em7 em7Var, vv5 vv5Var) {
        this.b = em7Var;
        this.c = vv5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (lsa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = xcf.a;
                wff.M3();
                int i2 = sff.a;
                wff.M3();
                int i3 = xcf.a;
                return ((em7) obj2).b.h((vv5) obj);
        }
    }

    public jsa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
