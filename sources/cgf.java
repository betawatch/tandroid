// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class cgf implements sgf {
    public final ArrayList a;

    public cgf(Context context, kff kffVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        kffVar.getClass();
        arrayList.add(new whf(context, kffVar));
    }

    @Override // sgf
    public final void a(oy oyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((sgf) obj).a(oyVar);
        }
    }
}
