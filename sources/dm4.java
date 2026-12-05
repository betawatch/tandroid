// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dm4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ wl3 a;

    public /* synthetic */ dm4(wl3 wl3Var) {
        this.a = wl3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ef4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (llc llcVar : (List) obj) {
            if (llcVar.c == 1) {
                arrayList.add(llcVar);
            }
        }
        this.a.a(arrayList);
    }
}
