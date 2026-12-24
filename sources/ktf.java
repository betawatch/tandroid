// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ktf implements ctf {
    public final ArrayList a;

    public ktf(Context context, xsf xsfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        xsfVar.getClass();
        arrayList.add(new guf(context, xsfVar));
    }

    @Override // ctf
    public final void a(s8b s8bVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ctf) obj).a(s8bVar);
        }
    }
}
