// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class iai implements xai {
    public final ArrayList a;

    public iai(Context context, q9i q9iVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        q9iVar.getClass();
        arrayList.add(new cci(context, q9iVar));
    }

    @Override // xai
    public final void a(yy yyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((xai) obj).a(yyVar);
        }
    }
}
