// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ajd implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d81 b;

    public /* synthetic */ ajd(d81 d81Var, byte b) {
        this.a = b;
        this.b = d81Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        d81 d81Var = this.b;
        switch (b) {
            case 0:
                rk4.d("wear-auth: /answer send failed: " + exc.getMessage());
                d81Var.setLoading(false);
                break;
            default:
                rk4.d("wear-auth: /token send failed: " + exc.getMessage());
                d81Var.setLoading(false);
                break;
        }
    }
}
