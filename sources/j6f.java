// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class j6f {
    public static jp4 e(jp4[] jp4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        jp4 jp4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (jp4 jp4Var2 : jp4VarArr) {
            int abs = (Math.abs(jp4Var2.c - i2) << 1) + (jp4Var2.d == z ? 0 : 1);
            if (jp4Var == null || i3 > abs) {
                jp4Var = jp4Var2;
                i3 = abs;
            }
        }
        return jp4Var;
    }

    public abstract Typeface a(Context context, fp4 fp4Var, Resources resources, int i);

    public abstract Typeface b(Context context, jp4[] jp4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = m6f.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (m6f.a(c, resources, i)) {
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
