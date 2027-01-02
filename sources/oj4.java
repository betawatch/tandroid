// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class oj4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ ik3 a;

    public /* synthetic */ oj4(ik3 ik3Var) {
        this.a = ik3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        xc4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (flf flfVar : (List) obj) {
            if (flfVar.c == 1) {
                arrayList.add(flfVar);
            }
        }
        this.a.a(arrayList);
    }
}
