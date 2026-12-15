// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class an4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ bi3 a;

    public /* synthetic */ an4(bi3 bi3Var) {
        this.a = bi3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        cg4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (ioc iocVar : (List) obj) {
            if (iocVar.c == 1) {
                arrayList.add(iocVar);
            }
        }
        this.a.a(arrayList);
    }
}
