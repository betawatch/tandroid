// default package

import android.os.Bundle;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class li6 implements OnSuccessListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ tl6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ ngd d;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ boolean f;

    public /* synthetic */ li6(tl6 tl6Var, Bundle bundle, ngd ngdVar, String str, boolean z) {
        this.b = tl6Var;
        this.e = bundle;
        this.d = ngdVar;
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
                this.b.K1(this.c, this.d, this.e, this.f, (rw9) obj);
                break;
        }
    }

    public /* synthetic */ li6(tl6 tl6Var, String str, ngd ngdVar, Bundle bundle, boolean z) {
        this.b = tl6Var;
        this.c = str;
        this.d = ngdVar;
        this.e = bundle;
        this.f = z;
    }
}
