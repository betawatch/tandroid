// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class paf {
    public static kr4 e(kr4[] kr4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        kr4 kr4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (kr4 kr4Var2 : kr4VarArr) {
            int abs = (Math.abs(kr4Var2.c - i2) << 1) + (kr4Var2.d == z ? 0 : 1);
            if (kr4Var == null || i3 > abs) {
                kr4Var = kr4Var2;
                i3 = abs;
            }
        }
        return kr4Var;
    }

    public abstract Typeface a(Context context, gr4 gr4Var, Resources resources, int i);

    public abstract Typeface b(Context context, kr4[] kr4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = qaf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (qaf.a(c, resources, i)) {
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
