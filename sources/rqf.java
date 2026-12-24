// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class rqf {
    public static ex4 e(ex4[] ex4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        ex4 ex4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (ex4 ex4Var2 : ex4VarArr) {
            int abs = (Math.abs(ex4Var2.c - i2) << 1) + (ex4Var2.d == z ? 0 : 1);
            if (ex4Var == null || i3 > abs) {
                ex4Var = ex4Var2;
                i3 = abs;
            }
        }
        return ex4Var;
    }

    public abstract Typeface a(Context context, ax4 ax4Var, Resources resources, int i);

    public abstract Typeface b(Context context, ex4[] ex4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = sqf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (sqf.a(c, resources, i)) {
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
