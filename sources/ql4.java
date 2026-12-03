// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class ql4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ ql4(FirebaseMessaging firebaseMessaging, byte b) {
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
                o6c o6cVar = (o6c) obj;
                if (!firebaseMessaging.f.z() || o6cVar.g.a() == null) {
                    return;
                }
                synchronized (o6cVar) {
                    z = o6cVar.f;
                }
                if (z) {
                    return;
                }
                o6cVar.e(0L);
                return;
            default:
                ml2 ml2Var = (ml2) obj;
                if (ml2Var != null) {
                    k0f.b(ml2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
