// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class bsf implements trf {
    public final ArrayList a;

    public bsf(Context context, orf orfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        orfVar.getClass();
        arrayList.add(new xsf(context, orfVar));
    }

    @Override // trf
    public final void a(t7b t7bVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((trf) obj).a(t7bVar);
        }
    }
}
