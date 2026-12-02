// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class fcf implements xbf {
    public final ArrayList a;

    public fcf(Context context, tbf tbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        tbfVar.getClass();
        arrayList.add(new cdf(context, tbfVar));
    }

    @Override // xbf
    public final void a(qib qibVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xbf) obj).a(qibVar);
        }
    }
}
