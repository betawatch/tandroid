// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class ira implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ira(fl7 fl7Var, lu5 lu5Var) {
        this.b = fl7Var;
        this.c = lu5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (kra) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = gcf.a;
                fff.O3();
                int i2 = bff.a;
                fff.O3();
                int i3 = gcf.a;
                return ((fl7) obj2).b.h((lu5) obj);
        }
    }

    public ira(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
