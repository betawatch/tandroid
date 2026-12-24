// default package

import com.google.android.gms.tasks.OnFailureListener;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
