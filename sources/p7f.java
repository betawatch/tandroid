// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class p7f {
    public static fq4 e(fq4[] fq4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        fq4 fq4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (fq4 fq4Var2 : fq4VarArr) {
            int abs = (Math.abs(fq4Var2.c - i2) << 1) + (fq4Var2.d == z ? 0 : 1);
            if (fq4Var == null || i3 > abs) {
                fq4Var = fq4Var2;
                i3 = abs;
            }
        }
        return fq4Var;
    }

    public abstract Typeface a(Context context, bq4 bq4Var, Resources resources, int i);

    public abstract Typeface b(Context context, fq4[] fq4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = s7f.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (s7f.a(c, resources, i)) {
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
