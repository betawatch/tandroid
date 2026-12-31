// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class fl4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ fl4(FirebaseMessaging firebaseMessaging, byte b) {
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
                e7f e7fVar = (e7f) obj;
                if (!firebaseMessaging.f.D() || e7fVar.g.a() == null) {
                    return;
                }
                synchronized (e7fVar) {
                    z = e7fVar.f;
                }
                if (z) {
                    return;
                }
                e7fVar.e(0L);
                return;
            default:
                dk2 dk2Var = (dk2) obj;
                if (dk2Var != null) {
                    a4i.b(dk2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
