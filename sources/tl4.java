// default package

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tl4 implements OnSuccessListener, OnFailureListener {
    public final /* synthetic */ wl3 a;

    public /* synthetic */ tl4(wl3 wl3Var) {
        this.a = wl3Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        ve4.g(exc, true);
        this.a.a(Collections.EMPTY_LIST);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        ArrayList arrayList = new ArrayList();
        for (wjc wjcVar : (List) obj) {
            if (wjcVar.c == 1) {
                arrayList.add(wjcVar);
            }
        }
        this.a.a(arrayList);
    }
}
