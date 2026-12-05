// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class jrf implements irf {
    public final ArrayList a;

    public jrf(Context context, crf crfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        crfVar.getClass();
        arrayList.add(new trf(context, crfVar));
    }

    @Override // irf
    public final void a(ey eyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((irf) obj).a(eyVar);
        }
    }
}
