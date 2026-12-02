// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class h8f implements y8f {
    public final ArrayList a;

    public h8f(Context context, p7f p7fVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        p7fVar.getClass();
        arrayList.add(new caf(context, p7fVar));
    }

    @Override // y8f
    public final void a(dy dyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((y8f) obj).a(dyVar);
        }
    }
}
