// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ lk3 a;

    public /* synthetic */ dk4(lk3 lk3Var) {
        this.a = lk3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ed4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (uhc uhcVar : (List) obj) {
            if (uhcVar.c == 1) {
                arrayList.add(uhcVar);
            }
        }
        this.a.a(arrayList);
    }
}
