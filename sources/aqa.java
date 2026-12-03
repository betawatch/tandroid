// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class aqa implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ aqa(tk7 tk7Var, cu5 cu5Var) {
        this.b = tk7Var;
        this.c = cu5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (dqa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = raf.a;
                qdf.O3();
                int i2 = mdf.a;
                qdf.O3();
                int i3 = raf.a;
                return ((tk7) obj2).b.h((cu5) obj);
        }
    }

    public aqa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
