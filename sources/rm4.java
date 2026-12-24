// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class rm4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ rm4(FirebaseMessaging firebaseMessaging, byte b) {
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
                odc odcVar = (odc) obj;
                if (!firebaseMessaging.f.z() || odcVar.g.a() == null) {
                    return;
                }
                synchronized (odcVar) {
                    z = odcVar.f;
                }
                if (z) {
                    return;
                }
                odcVar.e(0L);
                return;
            default:
                gm2 gm2Var = (gm2) obj;
                if (gm2Var != null) {
                    f8f.b(gm2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
