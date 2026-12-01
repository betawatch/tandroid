// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
