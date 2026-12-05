// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o4d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b61 b;

    public /* synthetic */ o4d(b61 b61Var, byte b) {
        this.a = b;
        this.b = b61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        b61 b61Var = this.b;
        switch (b) {
            case 0:
                ef4.d("wear-auth: /answer send failed: " + exc.getMessage());
                b61Var.setLoading(false);
                break;
            default:
                ef4.d("wear-auth: /token send failed: " + exc.getMessage());
                b61Var.setLoading(false);
                break;
        }
    }
}
