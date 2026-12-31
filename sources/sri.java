// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class sri implements rri {
    public final ArrayList a;

    public sri(Context context, lri lriVar) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        lriVar.getClass();
        arrayList.add(new csi(context, lriVar));
    }

    @Override // rri
    public final void a(yy yyVar) {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((rri) obj).a(yyVar);
        }
    }
}
