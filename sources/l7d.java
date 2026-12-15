// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l7d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o61 b;

    public /* synthetic */ l7d(o61 o61Var, byte b) {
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
