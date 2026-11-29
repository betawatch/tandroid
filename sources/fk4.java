// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fk4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ gl3 a;

    public /* synthetic */ fk4(gl3 gl3Var) {
        this.a = gl3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        fd4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (xgc xgcVar : (List) obj) {
            if (xgcVar.c == 1) {
                arrayList.add(xgcVar);
            }
        }
        this.a.a(arrayList);
    }
}
