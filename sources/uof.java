// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class uof implements tof {
    public final ArrayList a;

    public uof(Context context, nof nofVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        nofVar.getClass();
        arrayList.add(new epf(context, nofVar));
    }

    @Override // tof
    public final void a(px pxVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tof) obj).a(pxVar);
        }
    }
}
