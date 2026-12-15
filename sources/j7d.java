// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j7d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o61 b;

    public /* synthetic */ j7d(o61 o61Var, byte b) {
        this.a = b;
        this.b = o61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        o61 o61Var = this.b;
        switch (b) {
            case 0:
                bg4.d("wear-auth: /answer send failed: " + exc.getMessage());
                o61Var.setLoading(false);
                break;
            default:
                bg4.d("wear-auth: /token send failed: " + exc.getMessage());
                o61Var.setLoading(false);
                break;
        }
    }
}
