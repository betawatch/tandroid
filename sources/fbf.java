// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class fbf implements xaf {
    public final ArrayList a;

    public fbf(Context context, taf tafVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        tafVar.getClass();
        arrayList.add(new ccf(context, tafVar));
    }

    @Override // xaf
    public final void a(qob qobVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xaf) obj).a(qobVar);
        }
    }
}
