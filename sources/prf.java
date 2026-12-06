// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class prf implements orf {
    public final ArrayList a;

    public prf(Context context, irf irfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        irfVar.getClass();
        arrayList.add(new zrf(context, irfVar));
    }

    @Override // orf
    public final void a(jy jyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((orf) obj).a(jyVar);
        }
    }
}
