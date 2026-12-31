// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class il4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ ol3 a;

    public /* synthetic */ il4(ol3 ol3Var) {
        this.a = ol3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        qe4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (glf glfVar : (List) obj) {
            if (glfVar.c == 1) {
                arrayList.add(glfVar);
            }
        }
        this.a.a(arrayList);
    }
}
