// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ en3 a;

    public /* synthetic */ un4(en3 en3Var) {
        this.a = en3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        tg4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (j9f j9fVar : (List) obj) {
            if (j9fVar.c == 1) {
                arrayList.add(j9fVar);
            }
        }
        this.a.a(arrayList);
    }
}
