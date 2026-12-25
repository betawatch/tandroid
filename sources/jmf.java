// default package

import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class jmf {
    public static ArrayList a(g8c g8cVar, int... iArr) {
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i : iArr) {
            arrayList.add(new h8c((View) null, 0, (Class[]) null, (Paint) null, (Drawable[]) null, g8cVar, i));
        }
        return arrayList;
    }
}
