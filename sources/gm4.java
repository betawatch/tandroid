// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gm4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ gm4(FirebaseMessaging firebaseMessaging, byte b) {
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
                c9c c9cVar = (c9c) obj;
                if (!firebaseMessaging.f.y() || c9cVar.g.a() == null) {
                    return;
                }
                synchronized (c9cVar) {
                    z = c9cVar.f;
                }
                if (z) {
                    return;
                }
                c9cVar.e(0L);
                return;
            default:
                ul2 ul2Var = (ul2) obj;
                if (ul2Var != null) {
                    c3f.b(ul2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
