// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class lr4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ lr4(FirebaseMessaging firebaseMessaging, byte b) {
        this.a = b;
        this.b = firebaseMessaging;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        boolean z;
        byte b = this.a;
        FirebaseMessaging firebaseMessaging = this.b;
        switch (b) {
            case 0:
                d3e d3eVar = (d3e) obj;
                if (!firebaseMessaging.f.y() || d3eVar.g.a() == null) {
                    return;
                }
                synchronized (d3eVar) {
                    z = d3eVar.f;
                }
                if (z) {
                    return;
                }
                d3eVar.e(0L);
                return;
            default:
                do2 do2Var = (do2) obj;
                if (do2Var != null) {
                    b0h.b(do2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
