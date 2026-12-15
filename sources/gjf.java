// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class gjf implements qjf {
    public final ArrayList a;

    public gjf(Context context, zif zifVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        zifVar.getClass();
        arrayList.add(new ikf(context, zifVar));
    }

    @Override // qjf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qjf) obj).a(oyVar);
        }
    }
}
