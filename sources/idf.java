// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class idf {
    public static es4 e(es4[] es4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        es4 es4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (es4 es4Var2 : es4VarArr) {
            int abs = (Math.abs(es4Var2.c - i2) << 1) + (es4Var2.d == z ? 0 : 1);
            if (es4Var == null || i3 > abs) {
                es4Var = es4Var2;
                i3 = abs;
            }
        }
        return es4Var;
    }

    public abstract Typeface a(Context context, as4 as4Var, Resources resources, int i);

    public abstract Typeface b(Context context, es4[] es4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = jdf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (jdf.a(c, resources, i)) {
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
