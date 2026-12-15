// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class gdf {
    public static ds4 e(ds4[] ds4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        ds4 ds4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (ds4 ds4Var2 : ds4VarArr) {
            int abs = (Math.abs(ds4Var2.c - i2) << 1) + (ds4Var2.d == z ? 0 : 1);
            if (ds4Var == null || i3 > abs) {
                ds4Var = ds4Var2;
                i3 = abs;
            }
        }
        return ds4Var;
    }

    public abstract Typeface a(Context context, zr4 zr4Var, Resources resources, int i);

    public abstract Typeface b(Context context, ds4[] ds4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = hdf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (hdf.a(c, resources, i)) {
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
