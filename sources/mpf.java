// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class mpf implements cqf {
    public final ArrayList a;

    public mpf(Context context, uof uofVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        uofVar.getClass();
        arrayList.add(new grf(context, uofVar));
    }

    @Override // cqf
    public final void a(tz tzVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((cqf) obj).a(tzVar);
        }
    }
}
