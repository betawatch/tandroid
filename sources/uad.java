// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uad implements OnFailureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l61 b;

    public /* synthetic */ uad(l61 l61Var, byte b) {
        this.a = b;
        this.b = l61Var;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        byte b = this.a;
        l61 l61Var = this.b;
        switch (b) {
            case 0:
                zf4.d("wear-auth: /answer send failed: " + exc.getMessage());
                l61Var.setLoading(false);
                break;
            default:
                zf4.d("wear-auth: /token send failed: " + exc.getMessage());
                l61Var.setLoading(false);
                break;
        }
    }
}
