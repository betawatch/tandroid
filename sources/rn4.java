// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rn4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ rn4(FirebaseMessaging firebaseMessaging, byte b) {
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
                qve qveVar = (qve) obj;
                if (!firebaseMessaging.f.A() || qveVar.g.a() == null) {
                    return;
                }
                synchronized (qveVar) {
                    z = qveVar.f;
                }
                if (z) {
                    return;
                }
                qveVar.e(0L);
                return;
            default:
                pl2 pl2Var = (pl2) obj;
                if (pl2Var != null) {
                    fsh.b(pl2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
