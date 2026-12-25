// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class suf implements cvf {
    public final ArrayList a;

    public suf(Context context, luf lufVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        lufVar.getClass();
        arrayList.add(new vvf(context, lufVar));
    }

    @Override // cvf
    public final void a(tz tzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cvf) obj).a(tzVar);
        }
    }
}
