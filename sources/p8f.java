// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class p8f {
    public static zq4 e(zq4[] zq4VarArr, int i) {
        int i2 = (i & 1) == 0 ? 400 : 700;
        boolean z = (i & 2) != 0;
        zq4 zq4Var = null;
        int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        for (zq4 zq4Var2 : zq4VarArr) {
            int abs = (Math.abs(zq4Var2.c - i2) << 1) + (zq4Var2.d == z ? 0 : 1);
            if (zq4Var == null || i3 > abs) {
                zq4Var = zq4Var2;
                i3 = abs;
            }
        }
        return zq4Var;
    }

    public abstract Typeface a(Context context, vq4 vq4Var, Resources resources, int i);

    public abstract Typeface b(Context context, zq4[] zq4VarArr, int i);

    public Typeface c(Context context, List list, int i) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    public Typeface d(Context context, Resources resources, int i, String str, int i2) {
        File c = s8f.c(context);
        Typeface typeface = null;
        if (c == null) {
            return null;
        }
        try {
            if (s8f.a(c, resources, i)) {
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
