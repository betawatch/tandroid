// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class lj4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ lj4(FirebaseMessaging firebaseMessaging, byte b) {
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
                g7f g7fVar = (g7f) obj;
                if (!firebaseMessaging.f.P() || g7fVar.g.a() == null) {
                    return;
                }
                synchronized (g7fVar) {
                    z = g7fVar.f;
                }
                if (z) {
                    return;
                }
                g7fVar.e(0L);
                return;
            default:
                hj2 hj2Var = (hj2) obj;
                if (hj2Var != null) {
                    h4i.b(hj2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
