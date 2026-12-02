// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
