// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class b1i {
    public static zs4 e(zs4[] zs4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        zs4 zs4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (zs4 zs4Var2 : zs4VarArr) {
            int abs = (Math.abs(zs4Var2.c - i2) << 1) + (zs4Var2.d == z ? 0 : 1);
            if (zs4Var == null || i3 > abs) {
                zs4Var = zs4Var2;
                i3 = abs;
            }
        }
        return zs4Var;
    }

    public abstract Typeface a(Context context, vs4 vs4Var, Resources resources, int i);

    public abstract Typeface b(Context context, zs4[] zs4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = d1i.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (d1i.a(c, resources, i)) {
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
