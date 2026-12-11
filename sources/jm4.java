// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ fm3 a;

    public /* synthetic */ jm4(fm3 fm3Var) {
        this.a = fm3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        lf4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (dmc dmcVar : (List) obj) {
            if (dmcVar.c == 1) {
                arrayList.add(dmcVar);
            }
        }
        this.a.a(arrayList);
    }
}
