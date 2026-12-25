// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class tr4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ tr4(FirebaseMessaging firebaseMessaging, byte b) {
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
                ckc ckcVar = (ckc) obj;
                if (!firebaseMessaging.f.x() || ckcVar.g.a() == null) {
                    return;
                }
                synchronized (ckcVar) {
                    z = ckcVar.f;
                }
                if (z) {
                    return;
                }
                ckcVar.e(0L);
                return;
            default:
                ko2 ko2Var = (ko2) obj;
                if (ko2Var != null) {
                    xgf.b(ko2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
