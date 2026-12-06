// default package

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class cm4 implements OnSuccessListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ FirebaseMessaging b;

    public /* synthetic */ cm4(FirebaseMessaging firebaseMessaging, byte b) {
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
                i8c i8cVar = (i8c) obj;
                if (!firebaseMessaging.f.z() || i8cVar.g.a() == null) {
                    return;
                }
                synchronized (i8cVar) {
                    z = i8cVar.f;
                }
                if (z) {
                    return;
                }
                i8cVar.e(0L);
                return;
            default:
                ql2 ql2Var = (ql2) obj;
                if (ql2Var != null) {
                    f2f.b(ql2Var.a);
                    firebaseMessaging.e();
                    return;
                }
                return;
        }
    }
}
