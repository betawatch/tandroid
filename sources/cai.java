// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class cai implements rai {
    public final ArrayList a;

    public cai(Context context, k9i k9iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        k9iVar.getClass();
        arrayList.add(new vbi(context, k9iVar));
    }

    @Override // rai
    public final void a(xy xyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rai) obj).a(xyVar);
        }
    }
}
