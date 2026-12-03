// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sl4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ wl3 a;

    public /* synthetic */ sl4(wl3 wl3Var) {
        this.a = wl3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ue4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (vjc vjcVar : (List) obj) {
            if (vjcVar.c == 1) {
                arrayList.add(vjcVar);
            }
        }
        this.a.a(arrayList);
    }
}
