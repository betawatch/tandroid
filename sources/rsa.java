// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class rsa implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rsa(rm7 rm7Var, wv5 wv5Var) {
        this.b = rm7Var;
        this.c = wv5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (tsa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = fdf.a;
                egf.L3();
                int i2 = agf.a;
                egf.L3();
                int i3 = fdf.a;
                return ((rm7) obj2).b.h((wv5) obj);
        }
    }

    public rsa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
