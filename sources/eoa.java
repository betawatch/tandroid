// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class eoa implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eoa(zi7 zi7Var, ms5 ms5Var) {
        this.b = zi7Var;
        this.c = ms5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (goa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = p8f.a;
                obf.O3();
                int i2 = kbf.a;
                obf.O3();
                int i3 = p8f.a;
                return ((zi7) obj2).b.e((ms5) obj);
        }
    }

    public eoa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
