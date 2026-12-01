// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class o7f {
    public static gq4 e(gq4[] gq4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        gq4 gq4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (gq4 gq4Var2 : gq4VarArr) {
            int abs = (Math.abs(gq4Var2.c - i2) << 1) + (gq4Var2.d == z ? 0 : 1);
            if (gq4Var == null || i3 > abs) {
                gq4Var = gq4Var2;
                i3 = abs;
            }
        }
        return gq4Var;
    }

    public abstract Typeface a(Context context, cq4 cq4Var, Resources resources, int i);

    public abstract Typeface b(Context context, gq4[] gq4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = r7f.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (r7f.a(c, resources, i)) {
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
