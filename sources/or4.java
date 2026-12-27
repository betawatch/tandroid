// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ dq3 a;

    public /* synthetic */ or4(dq3 dq3Var) {
        this.a = dq3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        lk4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (khe kheVar : (List) obj) {
            if (kheVar.c == 1) {
                arrayList.add(kheVar);
            }
        }
        this.a.a(arrayList);
    }
}
