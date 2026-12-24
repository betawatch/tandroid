// default package

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class rdf {
    public static ArrayList a(s1c s1cVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new t1c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, s1cVar, i));
        }
        return arrayList;
    }
}
