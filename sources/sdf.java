// default package

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public abstract class sdf {
    public static ArrayList a(s1c s1cVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, i));
        }
        return arrayList;
    }
}
