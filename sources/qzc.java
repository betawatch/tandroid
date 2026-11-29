// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qzc implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c61 b;

    public /* synthetic */ qzc(c61 c61Var, byte b) {
        this.a = b;
        this.b = c61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        c61 c61Var = this.b;
        switch (b) {
            case 0:
                fd4.d("wear-auth: /answer send failed: " + exc.getMessage());
                c61Var.setLoading(false);
                break;
            default:
                fd4.d("wear-auth: /token send failed: " + exc.getMessage());
                c61Var.setLoading(false);
                break;
        }
    }
}
