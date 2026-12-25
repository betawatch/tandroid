// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class dof implements tof {
    public final ArrayList a;

    public dof(Context context, lnf lnfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        lnfVar.getClass();
        arrayList.add(new xpf(context, lnfVar));
    }

    @Override // tof
    public final void a(tz tzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((tof) obj).a(tzVar);
        }
    }
}
