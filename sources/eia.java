// default package

import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class eia implements Callable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eia(nh7 nh7Var, tr5 tr5Var) {
        this.b = nh7Var;
        this.c = tr5Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                return (gia) ((ShortcutInfoCompatSaverImpl) obj).b.get((String) obj2);
            default:
                int i = lci.a;
                kfi.l();
                int i2 = gfi.a;
                kfi.l();
                int i3 = lci.a;
                return ((nh7) obj2).b.v((tr5) obj);
        }
    }

    public eia(ShortcutInfoCompatSaverImpl shortcutInfoCompatSaverImpl, String str) {
        this.c = shortcutInfoCompatSaverImpl;
        this.b = str;
    }
}
