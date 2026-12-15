// default package

import android.content.Context;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class uhf {
    public static ref a;
    public static SharedPreferences b;

    public static SharedPreferences a(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            sharedPreferences = b;
            if (sharedPreferences == null) {
                sharedPreferences = (SharedPreferences) hhf.a(new ln7(context, (byte) 4));
                b = sharedPreferences;
            }
        }
        return sharedPreferences;
    }

    public static synchronized zgf b(egf egfVar) {
        zgf zgfVar;
        synchronized (uhf.class) {
            ref refVar = a;
            if (refVar == null) {
                refVar = new ref((byte) 1);
                a = refVar;
            }
            zgfVar = (zgf) refVar.c(egfVar);
        }
        return zgfVar;
    }
}
