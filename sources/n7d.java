// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n7d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o61 b;

    public /* synthetic */ n7d(o61 o61Var, byte b) {
        this.a = b;
        this.b = o61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        o61 o61Var = this.b;
        switch (b) {
            case 0:
                cg4.d("wear-auth: /answer send failed: " + exc.getMessage());
                o61Var.setLoading(false);
                break;
            default:
                cg4.d("wear-auth: /token send failed: " + exc.getMessage());
                o61Var.setLoading(false);
                break;
        }
    }
}
