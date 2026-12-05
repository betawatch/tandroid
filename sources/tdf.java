// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class tdf implements mdf {
    public final ArrayList a;

    public tdf(Context context, hdf hdfVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        hdfVar.getClass();
        arrayList.add(new qef(context, hdfVar));
    }

    @Override // mdf
    public final void a(dkb dkbVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((mdf) obj).a(dkbVar);
        }
    }
}
