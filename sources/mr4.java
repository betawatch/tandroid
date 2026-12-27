// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class mr4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ mr4(FirebaseMessaging firebaseMessaging, byte b) {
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
                q4e q4eVar = (q4e) obj;
                if (!firebaseMessaging.f.y() || q4eVar.g.a() == null) {
                    return;
                }
                synchronized (q4eVar) {
                    z = q4eVar.f;
                }
                if (z) {
                    return;
                }
                q4eVar.e(0L);
                return;
            default:
                eo2 eo2Var = (eo2) obj;
                if (eo2Var != null) {
                    m1h.b(eo2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
