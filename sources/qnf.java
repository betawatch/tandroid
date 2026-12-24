// default package

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class qnf {
    public static ArrayList a(o9c o9cVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new p9c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, o9cVar, i));
        }
        return arrayList;
    }
}
