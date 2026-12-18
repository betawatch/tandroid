// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class oq4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ oq4(FirebaseMessaging firebaseMessaging, byte b) {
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
                ijc ijcVar = (ijc) obj;
                if (!firebaseMessaging.f.x() || ijcVar.g.a() == null) {
                    return;
                }
                synchronized (ijcVar) {
                    z = ijcVar.f;
                }
                if (z) {
                    return;
                }
                ijcVar.e(0L);
                return;
            default:
                jn2 jn2Var = (jn2) obj;
                if (jn2Var != null) {
                    sff.b(jn2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
