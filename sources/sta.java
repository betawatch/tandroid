// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sta implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sta(bn7 bn7Var, qw5 qw5Var) {
        this.b = bn7Var;
        this.c = qw5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (uta) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = pef.a;
                ohf.M3();
                int i2 = khf.a;
                ohf.M3();
                int i3 = pef.a;
                return ((bn7) obj2).b.h((qw5) obj);
        }
    }

    public sta(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
