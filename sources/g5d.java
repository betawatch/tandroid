// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class g5d implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l61 b;

    public /* synthetic */ g5d(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                lf4.d("wear-auth: /answer send failed: " + exc.getMessage());
                l61Var.setLoading(false);
                break;
            default:
                lf4.d("wear-auth: /token send failed: " + exc.getMessage());
                l61Var.setLoading(false);
                break;
        }
    }
}
