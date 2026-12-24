// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ zh3 a;

    public /* synthetic */ um4(zh3 zh3Var) {
        this.a = zh3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        zf4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (lrc lrcVar : (List) obj) {
            if (lrcVar.c == 1) {
                arrayList.add(lrcVar);
            }
        }
        this.a.a(arrayList);
    }
}
