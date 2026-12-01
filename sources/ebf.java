// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ebf implements waf {
    public final ArrayList a;

    public ebf(Context context, saf safVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        safVar.getClass();
        arrayList.add(new bcf(context, safVar));
    }

    @Override // waf
    public final void a(pob pobVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((waf) obj).a(pobVar);
        }
    }
}
