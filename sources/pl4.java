// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class pl4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ pl4(FirebaseMessaging firebaseMessaging, byte b) {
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
                n6c n6cVar = (n6c) obj;
                if (!firebaseMessaging.f.z() || n6cVar.g.a() == null) {
                    return;
                }
                synchronized (n6cVar) {
                    z = n6cVar.f;
                }
                if (z) {
                    return;
                }
                n6cVar.e(0L);
                return;
            default:
                ll2 ll2Var = (ll2) obj;
                if (ll2Var != null) {
                    k0f.b(ll2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
