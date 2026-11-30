// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class tj4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ tj4(FirebaseMessaging firebaseMessaging, byte b) {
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
                h3c h3cVar = (h3c) obj;
                if (!firebaseMessaging.f.x() || h3cVar.g.a() == null) {
                    return;
                }
                synchronized (h3cVar) {
                    z = h3cVar.f;
                }
                if (z) {
                    return;
                }
                h3cVar.e(0L);
                return;
            default:
                ek2 ek2Var = (ek2) obj;
                if (ek2Var != null) {
                    owe.b(ek2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
