// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ xl3 a;

    public /* synthetic */ tl4(xl3 xl3Var) {
        this.a = xl3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ve4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (wjc wjcVar : (List) obj) {
            if (wjcVar.c == 1) {
                arrayList.add(wjcVar);
            }
        }
        this.a.a(arrayList);
    }
}
