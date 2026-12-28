// default package

import android.os.Bundle;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hl6 implements OnSuccessListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ po6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ r5d d;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ hl6(po6 po6Var, Bundle bundle, r5d r5dVar, String str, boolean z) {
        this.b = po6Var;
        this.e = bundle;
        this.d = r5dVar;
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
                this.b.K1(this.c, this.d, this.e, this.f, (w0a) obj);
                break;
        }
    }

    public /* synthetic */ hl6(po6 po6Var, String str, r5d r5dVar, Bundle bundle, boolean z) {
        this.b = po6Var;
        this.c = str;
        this.d = r5dVar;
        this.e = bundle;
        this.f = z;
    }
}
