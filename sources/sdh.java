// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sdh implements ceh {
    public final ArrayList a;

    public sdh(Context context, ldh ldhVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        ldhVar.getClass();
        arrayList.add(new veh(context, ldhVar));
    }

    @Override // ceh
    public final void a(rz rzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ceh) obj).a(rzVar);
        }
    }
}
