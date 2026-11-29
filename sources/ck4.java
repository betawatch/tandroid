// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ck4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ ck4(FirebaseMessaging firebaseMessaging, byte b) {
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
                r3c r3cVar = (r3c) obj;
                if (!firebaseMessaging.f.z() || r3cVar.g.a() == null) {
                    return;
                }
                synchronized (r3cVar) {
                    z = r3cVar.f;
                }
                if (z) {
                    return;
                }
                r3cVar.e(0L);
                return;
            default:
                dl2 dl2Var = (dl2) obj;
                if (dl2Var != null) {
                    bxe.b(dl2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
