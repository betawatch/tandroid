// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class eof {
    public static aw4 e(aw4[] aw4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        aw4 aw4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (aw4 aw4Var2 : aw4VarArr) {
            int abs = (Math.abs(aw4Var2.c - i2) << 1) + (aw4Var2.d == z ? 0 : 1);
            if (aw4Var == null || i3 > abs) {
                aw4Var = aw4Var2;
                i3 = abs;
            }
        }
        return aw4Var;
    }

    public abstract Typeface a(Context context, wv4 wv4Var, Resources resources, int i);

    public abstract Typeface b(Context context, aw4[] aw4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = fof.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (fof.a(c, resources, i)) {
                typeface = Typeface.createFromFile(c.getPath());
            }
        } catch (RuntimeException unused) {
        } catch (Throwable th) {
            c.delete();
            throw th;
        }
        c.delete();
        return typeface;
    }
}
