// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class jpf {
    public static cx4 e(cx4[] cx4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        cx4 cx4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (cx4 cx4Var2 : cx4VarArr) {
            int abs = (Math.abs(cx4Var2.c - i2) << 1) + (cx4Var2.d == z ? 0 : 1);
            if (cx4Var == null || i3 > abs) {
                cx4Var = cx4Var2;
                i3 = abs;
            }
        }
        return cx4Var;
    }

    public abstract Typeface a(Context context, yw4 yw4Var, Resources resources, int i);

    public abstract Typeface b(Context context, cx4[] cx4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = lpf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (lpf.a(c, resources, i)) {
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
