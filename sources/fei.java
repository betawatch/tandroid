// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class fei implements xdi {
    public final ArrayList a;

    public fei(Context context, sdi sdiVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        sdiVar.getClass();
        arrayList.add(new bfi(context, sdiVar));
    }

    @Override // xdi
    public final void a(mqg mqgVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xdi) obj).a(mqgVar);
        }
    }
}
