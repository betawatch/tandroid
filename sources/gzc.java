// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gzc implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d51 b;

    public /* synthetic */ gzc(d51 d51Var, byte b) {
        this.a = b;
        this.b = d51Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        d51 d51Var = this.b;
        switch (b) {
            case 0:
                yc4.d("wear-auth: /answer send failed: " + exc.getMessage());
                d51Var.setLoading(false);
                break;
            default:
                yc4.d("wear-auth: /token send failed: " + exc.getMessage());
                d51Var.setLoading(false);
                break;
        }
    }
}
