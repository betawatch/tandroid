// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class q5d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l61 b;

    public /* synthetic */ q5d(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                mf4.d("wear-auth: /answer send failed: " + exc.getMessage());
                l61Var.setLoading(false);
                break;
            default:
                mf4.d("wear-auth: /token send failed: " + exc.getMessage());
                l61Var.setLoading(false);
                break;
        }
    }
}
