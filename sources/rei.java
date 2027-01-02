// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class rei {
    public static so4 e(so4[] so4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        so4 so4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (so4 so4Var2 : so4VarArr) {
            int abs = (Math.abs(so4Var2.c - i2) << 1) + (so4Var2.d == z ? 0 : 1);
            if (so4Var == null || i3 > abs) {
                so4Var = so4Var2;
                i3 = abs;
            }
        }
        return so4Var;
    }

    public abstract Typeface a(Context context, oo4 oo4Var, Resources resources, int i);

    public abstract Typeface b(Context context, so4[] so4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = sei.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (sei.a(c, resources, i)) {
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
