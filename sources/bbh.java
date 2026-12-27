// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class bbh implements tah {
    public final ArrayList a;

    public bbh(Context context, oah oahVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        oahVar.getClass();
        arrayList.add(new xbh(context, oahVar));
    }

    @Override // tah
    public final void a(m7b m7bVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tah) obj).a(m7bVar);
        }
    }
}
