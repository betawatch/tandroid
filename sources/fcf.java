// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class fcf implements xbf {
    public final ArrayList a;

    public fcf(Context context, tbf tbfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        tbfVar.getClass();
        arrayList.add(new cdf(context, tbfVar));
    }

    @Override // xbf
    public final void a(qib qibVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xbf) obj).a(qibVar);
        }
    }
}
