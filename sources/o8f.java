// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public abstract class o8f {
    public static ar4 e(ar4[] ar4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        ar4 ar4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (ar4 ar4Var2 : ar4VarArr) {
            int abs = (Math.abs(ar4Var2.c - i2) << 1) + (ar4Var2.d == z ? 0 : 1);
            if (ar4Var == null || i3 > abs) {
                ar4Var = ar4Var2;
                i3 = abs;
            }
        }
        return ar4Var;
    }

    public abstract Typeface a(Context context, wq4 wq4Var, Resources resources, int i);

    public abstract Typeface b(Context context, ar4[] ar4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = r8f.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (r8f.a(c, resources, i)) {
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
