// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class jbf {
    public static qr4 e(qr4[] qr4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        qr4 qr4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (qr4 qr4Var2 : qr4VarArr) {
            int abs = (Math.abs(qr4Var2.c - i2) << 1) + (qr4Var2.d == z ? 0 : 1);
            if (qr4Var == null || i3 > abs) {
                qr4Var = qr4Var2;
                i3 = abs;
            }
        }
        return qr4Var;
    }

    public abstract Typeface a(Context context, mr4 mr4Var, Resources resources, int i);

    public abstract Typeface b(Context context, qr4[] qr4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = mbf.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (mbf.a(c, resources, i)) {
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
