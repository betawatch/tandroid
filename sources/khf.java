// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class khf implements uhf {
    public final ArrayList a;

    public khf(Context context, dhf dhfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        dhfVar.getClass();
        arrayList.add(new mif(context, dhfVar));
    }

    @Override // uhf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((uhf) obj).a(oyVar);
        }
    }
}
