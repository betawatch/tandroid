// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
