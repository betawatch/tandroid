// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ak4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ ak4(FirebaseMessaging firebaseMessaging, byte b) {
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
                o4c o4cVar = (o4c) obj;
                if (!firebaseMessaging.f.z() || o4cVar.g.a() == null) {
                    return;
                }
                synchronized (o4cVar) {
                    z = o4cVar.f;
                }
                if (z) {
                    return;
                }
                o4cVar.e(0L);
                return;
            default:
                fk2 fk2Var = (fk2) obj;
                if (fk2Var != null) {
                    jye.b(fk2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
