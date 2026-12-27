// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pr4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ eq3 a;

    public /* synthetic */ pr4(eq3 eq3Var) {
        this.a = eq3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        mk4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (zie zieVar : (List) obj) {
            if (zieVar.c == 1) {
                arrayList.add(zieVar);
            }
        }
        this.a.a(arrayList);
    }
}
