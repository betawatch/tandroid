// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                ll2 ll2Var = (ll2) obj;
                if (ll2Var != null) {
                    l0f.b(ll2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
