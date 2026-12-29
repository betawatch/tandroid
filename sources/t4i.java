// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class t4i {
    public static at4 e(at4[] at4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        at4 at4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (at4 at4Var2 : at4VarArr) {
            int abs = (Math.abs(at4Var2.c - i2) << 1) + (at4Var2.d == z ? 0 : 1);
            if (at4Var == null || i3 > abs) {
                at4Var = at4Var2;
                i3 = abs;
            }
        }
        return at4Var;
    }

    public abstract Typeface a(Context context, ws4 ws4Var, Resources resources, int i);

    public abstract Typeface b(Context context, at4[] at4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = u4i.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (u4i.a(c, resources, i)) {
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
