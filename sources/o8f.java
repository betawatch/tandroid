// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class o8f {
    public static yq4 e(yq4[] yq4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        yq4 yq4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (yq4 yq4Var2 : yq4VarArr) {
            int abs = (Math.abs(yq4Var2.c - i2) << 1) + (yq4Var2.d == z ? 0 : 1);
            if (yq4Var == null || i3 > abs) {
                yq4Var = yq4Var2;
                i3 = abs;
            }
        }
        return yq4Var;
    }

    public abstract Typeface a(Context context, uq4 uq4Var, Resources resources, int i);

    public abstract Typeface b(Context context, yq4[] yq4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = r8f.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (r8f.a(c, resources, i)) {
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
