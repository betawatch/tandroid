// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fm4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ cm3 a;

    public /* synthetic */ fm4(cm3 cm3Var) {
        this.a = cm3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        if4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (slc slcVar : (List) obj) {
            if (slcVar.c == 1) {
                arrayList.add(slcVar);
            }
        }
        this.a.a(arrayList);
    }
}
