// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class bbf {
    public static or4 e(or4[] or4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        or4 or4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (or4 or4Var2 : or4VarArr) {
            int abs = (Math.abs(or4Var2.c - i2) << 1) + (or4Var2.d == z ? 0 : 1);
            if (or4Var == null || i3 > abs) {
                or4Var = or4Var2;
                i3 = abs;
            }
        }
        return or4Var;
    }

    public abstract Typeface a(Context context, kr4 kr4Var, Resources resources, int i);

    public abstract Typeface b(Context context, or4[] or4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = ebf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (ebf.a(c, resources, i)) {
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
