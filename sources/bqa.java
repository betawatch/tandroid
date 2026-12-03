// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class bqa implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ bqa(uk7 uk7Var, du5 du5Var) {
        this.b = uk7Var;
        this.c = du5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (eqa) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = saf.a;
                rdf.O3();
                int i2 = ndf.a;
                rdf.O3();
                int i3 = saf.a;
                return ((uk7) obj2).b.h((du5) obj);
        }
    }

    public bqa(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
