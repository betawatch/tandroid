// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rcf implements hdf {
    public final ArrayList a;

    public rcf(Context context, zbf zbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        zbfVar.getClass();
        arrayList.add(new lef(context, zbfVar));
    }

    @Override // hdf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hdf) obj).a(oyVar);
        }
    }
}
