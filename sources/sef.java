// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class sef implements lef {
    public final ArrayList a;

    public sef(Context context, gef gefVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        gefVar.getClass();
        arrayList.add(new pff(context, gefVar));
    }

    @Override // lef
    public final void a(vec vecVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((lef) obj).a(vecVar);
        }
    }
}
