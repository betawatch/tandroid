// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class q8h {
    public static xw4 e(xw4[] xw4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        xw4 xw4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (xw4 xw4Var2 : xw4VarArr) {
            int abs = (Math.abs(xw4Var2.c - i2) << 1) + (xw4Var2.d == z ? 0 : 1);
            if (xw4Var == null || i3 > abs) {
                xw4Var = xw4Var2;
                i3 = abs;
            }
        }
        return xw4Var;
    }

    public abstract Typeface a(Context context, tw4 tw4Var, Resources resources, int i);

    public abstract Typeface b(Context context, xw4[] xw4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = s8h.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (s8h.a(c, resources, i)) {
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
