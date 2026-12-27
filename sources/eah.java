// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class eah {
    public static yw4 e(yw4[] yw4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        yw4 yw4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (yw4 yw4Var2 : yw4VarArr) {
            int abs = (Math.abs(yw4Var2.c - i2) << 1) + (yw4Var2.d == z ? 0 : 1);
            if (yw4Var == null || i3 > abs) {
                yw4Var = yw4Var2;
                i3 = abs;
            }
        }
        return yw4Var;
    }

    public abstract Typeface a(Context context, uw4 uw4Var, Resources resources, int i);

    public abstract Typeface b(Context context, yw4[] yw4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = fah.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (fah.a(c, resources, i)) {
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
