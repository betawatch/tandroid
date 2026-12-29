// default package

import android.os.Bundle;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class cm6 implements OnSuccessListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ kp6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ l8d d;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ cm6(kp6 kp6Var, Bundle bundle, l8d l8dVar, String str, boolean z) {
        this.b = kp6Var;
        this.e = bundle;
        this.d = l8dVar;
        this.c = str;
        this.f = z;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        switch (this.a) {
            case 0:
                this.b.J1(this.e, this.d, this.c, this.f, (IntegrityTokenResponse) obj);
                break;
            default:
                this.b.K1(this.c, this.d, this.e, this.f, (p2a) obj);
                break;
        }
    }

    public /* synthetic */ cm6(kp6 kp6Var, String str, l8d l8dVar, Bundle bundle, boolean z) {
        this.b = kp6Var;
        this.c = str;
        this.d = l8dVar;
        this.e = bundle;
        this.f = z;
    }
}
