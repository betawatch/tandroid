// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rq4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ gp3 a;

    public /* synthetic */ rq4(gp3 gp3Var) {
        this.a = gp3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        pj4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (hxc hxcVar : (List) obj) {
            if (hxcVar.c == 1) {
                arrayList.add(hxcVar);
            }
        }
        this.a.a(arrayList);
    }
}
