// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class jaf {
    public static ir4 e(ir4[] ir4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        ir4 ir4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (ir4 ir4Var2 : ir4VarArr) {
            int abs = (Math.abs(ir4Var2.c - i2) << 1) + (ir4Var2.d == z ? 0 : 1);
            if (ir4Var == null || i3 > abs) {
                ir4Var = ir4Var2;
                i3 = abs;
            }
        }
        return ir4Var;
    }

    public abstract Typeface a(Context context, er4 er4Var, Resources resources, int i);

    public abstract Typeface b(Context context, ir4[] ir4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = kaf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (kaf.a(c, resources, i)) {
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
