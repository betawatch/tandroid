// default package

import android.os.Bundle;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.play.core.integrity.IntegrityTokenResponse;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gg6 implements OnSuccessListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ pj6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ qgd d;
    public final /* synthetic */ vgd e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ boolean h;

    public /* synthetic */ gg6(pj6 pj6Var, Bundle bundle, qgd qgdVar, String str, vgd vgdVar, boolean z) {
        this.b = pj6Var;
        this.f = bundle;
        this.d = qgdVar;
        this.c = str;
        this.e = vgdVar;
        this.h = z;
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        switch (this.a) {
            case 0:
                this.b.J1(this.f, this.d, this.c, this.e, this.h, (IntegrityTokenResponse) obj);
                break;
            default:
                this.b.K1(this.c, this.d, this.e, this.f, this.h, (js9) obj);
                break;
        }
    }

    public /* synthetic */ gg6(pj6 pj6Var, String str, qgd qgdVar, vgd vgdVar, Bundle bundle, boolean z) {
        this.b = pj6Var;
        this.c = str;
        this.d = qgdVar;
        this.e = vgdVar;
        this.f = bundle;
        this.h = z;
    }
}
