// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class o4f {
    public static ep4 e(ep4[] ep4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        ep4 ep4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (ep4 ep4Var2 : ep4VarArr) {
            int abs = (Math.abs(ep4Var2.c - i2) << 1) + (ep4Var2.d == z ? 0 : 1);
            if (ep4Var == null || i3 > abs) {
                ep4Var = ep4Var2;
                i3 = abs;
            }
        }
        return ep4Var;
    }

    public abstract Typeface a(Context context, ap4 ap4Var, Resources resources, int i);

    public abstract Typeface b(Context context, ep4[] ep4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = r4f.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (r4f.a(c, resources, i)) {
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
