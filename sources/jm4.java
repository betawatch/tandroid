// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jm4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ gm3 a;

    public /* synthetic */ jm4(gm3 gm3Var) {
        this.a = gm3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        mf4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (mmc mmcVar : (List) obj) {
            if (mmcVar.c == 1) {
                arrayList.add(mmcVar);
            }
        }
        this.a.a(arrayList);
    }
}
