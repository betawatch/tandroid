// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class qmf implements anf {
    public final ArrayList a;

    public qmf(Context context, jmf jmfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        jmfVar.getClass();
        arrayList.add(new snf(context, jmfVar));
    }

    @Override // anf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((anf) obj).a(oyVar);
        }
    }
}
