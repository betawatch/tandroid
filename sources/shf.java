// default package

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class shf {
    public static pef a;
    public static SharedPreferences b;

    public static SharedPreferences a(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = (SharedPreferences) fhf.a(new jn7(context, (byte) 4));
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized xgf b(cgf cgfVar) {
        xgf xgfVar;
        synchronized (shf.class) {
            pef pefVar = a;
            if (pefVar == null) {
                pefVar = new pef((byte) 1);
                a = pefVar;
            }
            xgfVar = (xgf) pefVar.c(cgfVar);
        }
        return xgfVar;
    }
}
