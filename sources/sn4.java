// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class sn4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ sn4(FirebaseMessaging firebaseMessaging, byte b) {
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
                uye uyeVar = (uye) obj;
                if (!firebaseMessaging.f.A() || uyeVar.g.a() == null) {
                    return;
                }
                synchronized (uyeVar) {
                    z = uyeVar.f;
                }
                if (z) {
                    return;
                }
                uyeVar.e(0L);
                return;
            default:
                ql2 ql2Var = (ql2) obj;
                if (ql2Var != null) {
                    xvh.b(ql2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
