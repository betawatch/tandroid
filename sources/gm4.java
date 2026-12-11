// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                v8c v8cVar = (v8c) obj;
                if (!firebaseMessaging.f.z() || v8cVar.g.a() == null) {
                    return;
                }
                synchronized (v8cVar) {
                    z = v8cVar.f;
                }
                if (z) {
                    return;
                }
                v8cVar.e(0L);
                return;
            default:
                ul2 ul2Var = (ul2) obj;
                if (ul2Var != null) {
                    t2f.b(ul2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
